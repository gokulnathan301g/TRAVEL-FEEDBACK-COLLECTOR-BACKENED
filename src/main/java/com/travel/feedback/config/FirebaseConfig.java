package com.travel.feedback.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;

@Configuration
public class FirebaseConfig {

    @Bean
    public FirebaseApp firebaseApp() {
        System.out.println("FirebaseConfig.firebaseApp() called");
        try {
            InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("serviceAccountKey.json");

            if (serviceAccount == null) {
                System.err.println("serviceAccountKey.json not found in resources!");
                throw new RuntimeException("serviceAccountKey.json not found");
            }

            System.out.println("serviceAccountKey.json found, building FirebaseOptions...");
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                System.out.println("Initializing Firebase app...");
                FirebaseApp app = FirebaseApp.initializeApp(options);
                System.out.println("Firebase application has been initialized");
                return app;
            } else {
                System.out.println("Firebase app already initialized");
                return FirebaseApp.getInstance();
            }
        } catch (Exception e) {
            System.err.println("Error initializing Firebase: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Firebase", e);
        }
    }
}
