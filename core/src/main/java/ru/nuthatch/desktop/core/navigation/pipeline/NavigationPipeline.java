package ru.nuthatch.desktop.core.navigation.pipeline;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NavigationPipeline {

    private final List<NavigationGuard> guards;
    private final List<NavigationInterceptor> interceptors;

    public NavigationPipeline(List<NavigationGuard> guards,
                              List<NavigationInterceptor> interceptors) {
        this.guards = guards;
        this.interceptors = interceptors;
    }

    public boolean executeBefore(NavigationContext context) {

        Object key = context.getRequest().key();

        // Guards
        for (NavigationGuard guard : guards) {
            if (!guard.supports(key)) continue;

            if (!guard.canActivate(context)) {
                context.cancel();
                return false;
            }
        }

        // Interceptors BEFORE
        for (NavigationInterceptor interceptor : interceptors) {
            if (!interceptor.supports(key)) continue;

            interceptor.before(context);

            if (context.isCancelled()) {
                return false;
            }
        }

        return true;
    }

    public void executeAfter(NavigationContext context) {
        Object key = context.getRequest().key();

        for (NavigationInterceptor interceptor : interceptors) {
            if (!interceptor.supports(key)) continue;

            interceptor.after(context);
        }
    }
}
