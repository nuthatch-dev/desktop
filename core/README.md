# Nuthatch Desktop Core

## 📦 Overview

`nuthatch-desktop-core` — это UI framework для JavaFX-приложений, построенный поверх Spring.

Основные цели:

* модульная архитектура
* декларативная навигация (Router)
* lifecycle управление
* поддержка layout и dialog систем
* разделение UI / состояния (ViewModel)

---

## 🧠 Архитектурные принципы

### 1. Разделение ответственности

| Слой       | Ответственность          |
| ---------- | ------------------------ |
| Router     | навигация                |
| Pipeline   | guards / interceptors    |
| Layout     | размещение UI            |
| Dialog     | overlay / модальные окна |
| Controller | UI                       |
| ViewModel  | состояние и логика       |
| Context    | входные данные           |

---

### 2. Однонаправленный поток

```text
navigate() → Router → Pipeline → ViewFactory → Controller/ViewModel → Outlet
```

---

## 🧭 Навигация (Router)

### Основные компоненты:

* `Router<K, C>` — управление навигацией
* `RouteDefinition<C, VM>` — описание экрана
* `RouteRegistry` — регистрация маршрутов
* `NavigationPipeline` — цепочка обработки

---

### Пример регистрации маршрута

```java
registry.register("projects",
    new RouteDefinition<>(
        "/fxml/project.fxml",
        ProjectController.class,
        ProjectViewModel.class,
        ProjectContext::new,
        true,
        "root"
    )
);
```

---

### Вызов навигации

```java
router.navigate("projects", null);
```

---

## 🔁 Navigation Pipeline

Pipeline состоит из:

* `NavigationGuard` — может отменить переход
* `NavigationInterceptor` — обработка до/после

---

### Поток выполнения

```text
navigate()
  → guards
  → interceptors.before
  → navigation
  → interceptors.after
```

---

## 🧩 Layout System

Позволяет работать с несколькими областями UI.

### Концепция

```text
Root
 ├── content
 └── dialog (overlay)
```

---

### Основные компоненты

* `LayoutManager`
* `ScreenLayout`
* `RouterOutlet`

---

### DefaultLayout

```java
layoutManager.setLayout(
    new DefaultLayout(contentOutlet, dialogOutlet)
);
```

---

### Выбор outlet через RouteDefinition

```java
"root"
"dialog"
"sidebar"
```

---

## 💬 Dialog System

Диалоги реализованы как overlay поверх layout.

---

### Основные компоненты

* `DialogService`
* `DialogManager`
* `DialogOutlet`
* `DialogRef<R>`

---

### Открытие диалога

```java
CompletableFuture<Result> result =
    dialogService.open("dialog-key", context);
```

---

### Получение результата

```java
result.thenAccept(value -> {
    if (value != null) {
        // обработка
    }
});
```

---

### Внутри контроллера

```java
dialogRef.close(result);
dialogRef.cancel();
```

---

## 🔄 Lifecycle

Каждый экран поддерживает lifecycle:

```text
onInit → onShow → onHide → onDestroy
```

---

### Интерфейс

```java
LifecycleAware
```

---

### Где вызывается

| Событие   | Где         |
| --------- | ----------- |
| onInit    | ViewFactory |
| onShow    | Outlet      |
| onHide    | Outlet      |
| onDestroy | Router      |

---

## 🧠 ViewModel

ViewModel отвечает за состояние UI и бизнес-логику.

---

### Интерфейс

```java
public interface ViewModel {}
```

---

### Связь с Controller

```java
public interface ScreenAware<C, VM> {
    void setContext(C context);
    void setViewModel(VM vm);
}
```

---

### Пример ViewModel

```java
@Component
@Scope("prototype")
public class ProjectViewModel implements ViewModel {

    private String message;

    public void init(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
```

---

### Controller

```java
public class ProjectController
        implements ScreenAware<ProjectContext, ProjectViewModel> {

    private ProjectViewModel vm;

    @Override
    public void setViewModel(ProjectViewModel vm) {
        this.vm = vm;
    }

    @Override
    public void setContext(ProjectContext context) {
        vm.init(context.getMessage());
    }

    @Override
    public void onShow() {
        label.setText(vm.getMessage());
    }
}
```

---

## 🧱 ViewFactory

Отвечает за:

* загрузку FXML
* создание Controller
* создание ViewModel
* связывание всех компонентов

---

### Поток

```text
FXML → Controller → Context → ViewModel → Lifecycle.init
```

---

## 📦 Структура проекта

```bash
core/
├── config/
├── context/
├── event/
├── exception/
├── initializer/
├── layout/
├── module/
├── navigation/
│   ├── core/
│   ├── pipeline/
│   └── route/
├── outlet/
├── dialog/
└── ui/
    ├── fxml/
    ├── styles/
    └── viewmodel/
```

---

## 🚀 Жизненный цикл приложения

```text
FxApplication
    ↓
Spring Context
    ↓
Layout init
    ↓
Router init
    ↓
AppInitializer.onReady()
    ↓
navigate()
```

---

## ⚠️ Ограничения и принципы

### ❌ Нельзя

* использовать `Stage` в контроллерах
* хранить состояние в Controller
* вызывать навигацию из ViewModel напрямую

---

### ✅ Нужно

* использовать ViewModel для состояния
* использовать Context для входных данных
* использовать DialogRef для результата

---

## 🔮 Дальнейшее развитие

* ViewModel validation
* async state (loading/error)
* scoped contexts
* nested navigation
* animation system

---

## 🧭 Итог

`nuthatch-desktop-core` — это:

* декларативный UI framework
* с разделением ответственности
* с поддержкой масштабирования

---

## ✍️ Авторская идея

Архитектура вдохновлена:

* web frameworks (Angular / React)
* MVVM
* reactive UI подходами

---

**Статус:** 🚧 Active development
