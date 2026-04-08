package com.travel.feedback.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    private String id;
    private String userId; // Changed to String to match User.id type
    private String busNumber;
    private String busName;
    private String fromPlace;
    private String toPlace;
    private Integer rating;
    private String comments;
    private String date; // Using String or timestamp mapped format for ease with Firestore
}
