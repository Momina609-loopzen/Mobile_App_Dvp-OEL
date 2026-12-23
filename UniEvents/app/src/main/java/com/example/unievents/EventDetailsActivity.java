package com.example.unievents;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

public class EventDetailsActivity extends AppCompatActivity {

    private String eventId;
    private int currentRsvp;
    private TextView tvDetailRsvp;
    private Button btnRsvp;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        db = FirebaseFirestore.getInstance();

        eventId = getIntent().getStringExtra("id");
        String title = getIntent().getStringExtra("title");
        String date = getIntent().getStringExtra("date");
        String venue = getIntent().getStringExtra("venue");
        String description = getIntent().getStringExtra("description");
        currentRsvp = getIntent().getIntExtra("rsvpCount", 0);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDate = findViewById(R.id.tvDetailDate);
        TextView tvVenue = findViewById(R.id.tvDetailVenue);
        TextView tvDesc = findViewById(R.id.tvDetailDescription);
        tvDetailRsvp = findViewById(R.id.tvDetailRsvp);
        btnRsvp = findViewById(R.id.btnRsvp);

        tvTitle.setText(title);
        tvDate.setText("When: " + date);
        tvVenue.setText("Where: " + venue);
        tvDesc.setText(description);
        tvDetailRsvp.setText(currentRsvp + " Students Going");

        btnRsvp.setOnClickListener(v -> showRsvpDialog(title));
    }

    private void showRsvpDialog(String title) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm RSVP")
                .setMessage("Do you want to reserve your spot for " + title + "?")
                .setPositiveButton("Yes, Count Me In", (dialog, which) -> confirmRsvp())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void confirmRsvp() {
        db.collection("events").document(eventId)
                .update("rsvpCount", FieldValue.increment(1))
                .addOnSuccessListener(unused -> {
                    currentRsvp++;
                    tvDetailRsvp.setText(currentRsvp + " Students Going");
                    btnRsvp.setEnabled(false);
                    btnRsvp.setText("You're Going ✓");
                    Toast.makeText(this, "RSVP Confirmed!", Toast.LENGTH_SHORT).show();
                });
    }
}
