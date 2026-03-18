package com.example.mybucketlists_udemy;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class ThingsToDoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_things_to_do);

        setupList();
    }

    private void setupList() {
        BucketListEntry[] thingsToDo = new BucketListEntry[]{
                new BucketListEntry("Climb Mt Kilimajaro", "Do it the diffcult way!", R.drawable.kilimanjaro, 5),
                new BucketListEntry("The Northern Lights", "Somewhere in artic circle, probably Norway",R.drawable.northern_lights, 4.5f),
                new BucketListEntry("Road Trip across USA", "Just Drive", R.drawable.road_trip, 3),
                new BucketListEntry("Scuba Dive", "In KohTao, Thailand", R.drawable.scubadive, 4),
                new BucketListEntry("Skydive", "Adrenaline Rush", R.drawable.skydive, 3.5f),
        };

        RecyclerView recyclerView = findViewById(R.id.recycler_things_to_do);
        BucketListEntryAdapter adapter = new BucketListEntryAdapter(thingsToDo);
        recyclerView.setAdapter(adapter);
    }
}