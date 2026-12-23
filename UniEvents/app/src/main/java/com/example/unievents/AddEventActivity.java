package com.example.unievents;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AddEventActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etDate, etVenue, etDescription;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        db = FirebaseFirestore.getInstance();

        etTitle = findViewById(R.id.etTitle);
        etDate = findViewById(R.id.etDate);
        etVenue = findViewById(R.id.etVenue);
        etDescription = findViewById(R.id.etDescription);
        Button btnSave = findViewById(R.id.btnSaveEvent);

        btnSave.setOnClickListener(v -> saveEventToFirestore());
    }

    private void saveEventToFirestore() {
        String title = etTitle.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String venue = etVenue.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(date) || TextUtils.isEmpty(venue)) {
            Toast.makeText(this, "Please fill title, date, and venue", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> eventMap = new HashMap<>();
        eventMap.put("title", title);
        eventMap.put("date", date);
        eventMap.put("venue", venue);
        eventMap.put("description", desc);
        eventMap.put("rsvpCount", 0);

        db.collection("events").add(eventMap)
                .addOnSuccessListener(docRef -> {
                    Toast.makeText(this, "Event Published!", Toast.LENGTH_SHORT).show();
                    finish(); // Goes back to EventsActivity
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
