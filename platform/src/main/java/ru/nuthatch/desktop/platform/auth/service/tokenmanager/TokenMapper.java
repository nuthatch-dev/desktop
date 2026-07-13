package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.Base64;
import java.util.HashSet;
import java.util.Set;

@Component
public class TokenMapper {

    private final ObjectMapper mapper = new ObjectMapper();

    public TokenInfo fromJson(JsonNode json) {
        long now = System.currentTimeMillis() / 1000;

        String accessToken = json.get("access_token").asText();

        Set<String> roles = extractRoles(accessToken);

        return new TokenInfo(
                accessToken,
                json.has("refresh_token") ? json.get("refresh_token").asText() : null,
                now + json.get("expires_in").asLong(),
                json.has("refresh_expires_in")
                        ? now + json.get("refresh_expires_in").asLong()
                        : Long.MAX_VALUE,
                roles,
                // TODO: заложил возможно permissions из jwt, не реализовано, пока пустой Set
                new HashSet<>()
        );
    }

    public TokenInfo parseToken(String jsonStr) {
        try {
            JsonNode json = mapper.readTree(jsonStr);

            return fromJson(json);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private Set<String> extractRoles(String jwt) {
        try {
            String[] parts = jwt.split("\\.");
            String payload = new String(Base64.getUrlDecoder().decode(parts[1]));

            JsonNode json = mapper.readTree(payload);

            Set<String> roles = new HashSet<>();

            // Realm roles
            if (json.has("realm_access")) {
                JsonNode realmAccess = json.get("realm_access");
                if (realmAccess.has("roles")) {
                    realmAccess.get("roles").forEach(r -> roles.add(r.asText()));
                }
            }

            // Client roles
            if (json.has("resource_access")) {
                JsonNode resourceAccess = json.get("resource_access");

                resourceAccess.properties().forEach(entry -> {
                    if (entry.getValue().has("roles")) {
                        entry.getValue().get("roles").forEach(r -> roles.add(r.asText()));
                    }
                });
            }

            return roles;

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse JWT roles", e);
        }
    }
}
