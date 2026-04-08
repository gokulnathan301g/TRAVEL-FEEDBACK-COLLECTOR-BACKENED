package com.travel.feedback.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import com.travel.feedback.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Repository
public class UserRepository {
    private static final String COLLECTION_NAME = "users";

    public User save(User user) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        if(user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection(COLLECTION_NAME).document(user.getId()).set(user);
        collectionsApiFuture.get();
        return user;
    }

    public Optional<User> findByEmail(String email) {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        try {
            CollectionReference users = dbFirestore.collection(COLLECTION_NAME);
            Query query = users.whereEqualTo("email", email);
            ApiFuture<QuerySnapshot> querySnapshot = query.get();

            for (DocumentSnapshot document : querySnapshot.get().getDocuments()) {
                if (document.exists()) {
                    return Optional.ofNullable(document.toObject(User.class));
                }
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public long count() {
         Firestore dbFirestore = FirestoreClient.getFirestore();
         try {
             ApiFuture<QuerySnapshot> future = dbFirestore.collection(COLLECTION_NAME).get();
             return future.get().size();
         } catch(Exception e) {
             return 0;
         }
    }
}
