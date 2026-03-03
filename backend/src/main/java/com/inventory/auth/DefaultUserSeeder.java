package com.inventory.auth;

import at.favre.lib.crypto.bcrypt.BCrypt;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class DefaultUserSeeder {

    @ConfigProperty(name = "auth.default.username", defaultValue = "inventory")
    String defaultUsername;

    @ConfigProperty(name = "auth.default.password", defaultValue = "inventory")
    String defaultPassword;

    @Transactional
    void onStart(@Observes StartupEvent event, UserRepository userRepository) {
        if (userRepository.countUsers() > 0) {
            return;
        }
        User user = new User();
        user.setUsername(defaultUsername);
        user.setPasswordHash(BCrypt.withDefaults().hashToString(10, defaultPassword.toCharArray()));
        user.setRole("ADMIN");
        userRepository.persist(user);
    }
}
