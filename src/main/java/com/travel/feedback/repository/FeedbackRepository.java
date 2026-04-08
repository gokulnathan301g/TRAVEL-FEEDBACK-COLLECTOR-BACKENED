package com.travel.feedback.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import com.travel.feedback.entity.Feedback;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Repository
public class FeedbackRepository {
    private static final String COLLECTION_NAME = "feedback";

    public Feedback save(Feedback feedback) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        if(feedback.getId() == null || feedback.getId().isEmpty()) {
            feedback.setId(UUID.randomUUID().toString());
        }
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection(COLLECTION_NAME).document(feedback.getId()).set(feedback);
        collectionsApiFuture.get();
        return feedback;
    }

    public List<Feedback> findAll() {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        List<Feedback> feedbackList = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = dbFirestore.collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (QueryDocumentSnapshot document : documents) {
                feedbackList.add(document.toObject(Feedback.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return feedbackList;
    }

    public Optional<Feedback> findById(String id) {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        try {
            DocumentSnapshot doc = dbFirestore.collection(COLLECTION_NAME).document(id).get().get();
            if(doc.exists()){
                return Optional.ofNullable(doc.toObject(Feedback.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public List<Feedback> searchFeedback(String busNumber, String busName, String fromPlace, String toPlace) {
        List<Feedback> all = findAll();

        // In-memory filtering (since Firestore query limitations make case-insensitive substring searching difficult)
        return all.stream().filter(f ->
            (busNumber == null || busNumber.isEmpty() || f.getBusNumber().toLowerCase().contains(busNumber.toLowerCase())) &&
            (busName == null || busName.isEmpty() || f.getBusName().toLowerCase().contains(busName.toLowerCase())) &&
            (fromPlace == null || fromPlace.isEmpty() || f.getFromPlace().toLowerCase().contains(fromPlace.toLowerCase())) &&
            (toPlace == null || toPlace.isEmpty() || f.getToPlace().toLowerCase().contains(toPlace.toLowerCase()))
        ).collect(Collectors.toList());
    }

    public void deleteById(String id) {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        try {
            dbFirestore.collection(COLLECTION_NAME).document(id).delete().get();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
