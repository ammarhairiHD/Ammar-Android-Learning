package dev.ammarhairi.mybucketlists;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ToDoListsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_to_do_lists);

        RecyclerView toDoLists = findViewById(R.id.recycler_view_projects_todo);

        ViewLists[] lists = {
                new ViewLists("Making podcast with high status people", "Prof Ir Aziz Ismail, Puan Nik Zabiah, Tuan Shahril Ahmad", R.drawable.things_to_do),
                new ViewLists("Finishing Guadina", "Women Safety Platform App", R.drawable.things_to_do),
                new ViewLists("Completing Young Guards", "Gamified Cybersecurity Learning PLatform", R.drawable.things_to_do),
                new ViewLists("Getting Buffed", "Natural Calisthenics Workout", R.drawable.things_to_do),
        };

        ListsAdapter adapter = new ListsAdapter(lists);

        toDoLists.setAdapter(adapter);

    }
}
