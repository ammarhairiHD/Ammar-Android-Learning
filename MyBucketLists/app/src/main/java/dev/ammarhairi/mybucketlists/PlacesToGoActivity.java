package dev.ammarhairi.mybucketlists;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

public class PlacesToGoActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places_to_go_lists);

        RecyclerView toDoLists = findViewById(R.id.recycler_view_projects_placestogo);

        ViewLists[] lists = {
                new ViewLists("New Zealand", "Let see the sea", R.drawable.things_to_do),
                new ViewLists("", "Women Safety Platform App", R.drawable.things_to_do),
                new ViewLists("Completing Young Guards", "Gamified Cybersecurity Learning PLatform", R.drawable.things_to_do),
                new ViewLists("Getting Buffed", "Natural Calisthenics Workout", R.drawable.things_to_do),
        };

        ListsAdapter adapter = new ListsAdapter(lists);

        toDoLists.setAdapter(adapter);

    }

}
