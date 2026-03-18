package com.example.mybucketlists_udemy;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class PlacesToGoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places_to_go);

        setupList();
    }

    private void setupList() {
        BucketListEntry[] thingsToDo = new BucketListEntry[]{
                new BucketListEntry("Vietnam", "Do it the diffcult way!", R.drawable.vietnam, 5),
                new BucketListEntry("India", "Somewhere in artic circle, probably Norway", R.drawable.kerala, 4.5f),
                new BucketListEntry("Japan", "Just Drive", R.drawable.japan, 3),
                new BucketListEntry("Iceland", "In KohTao, Thailand", R.drawable.iceland, 4),
                new BucketListEntry("Amazon", "Adrenaline Rush", R.drawable.amazon, 3.5f),
        };

        RecyclerView recyclerView = findViewById(R.id.recycler_places_to_go);
        BucketListEntryAdapter adapter = new BucketListEntryAdapter(thingsToDo);
        recyclerView.setAdapter(adapter);

    }
}