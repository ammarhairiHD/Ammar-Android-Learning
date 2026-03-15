package dev.ammarhairi.ammarsandroidprojects;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView list = findViewById(R.id.recycler_view_projects);

        Project[] projects = {
                new Project(
                        "Getting Started App",
                        "The classic 'Hello World' project where I learned the basics of Android UI and activity lifecycles.",
                        R.drawable.getting_started

                ),
                new Project(
                        "That dev Quote",
                        "A motivational app that displays a random, inspiring quote for developers to keep the grind going.",
                        R.drawable.quote
                ),
                new Project(
                        "BMI Calculator",
                        "A health-focused utility that takes user input for height and weight to calculate Body Mass Index.",
                        R.drawable.calculator
                ),
                new Project(
                        "Inches Converter",
                        "A simple but effective conversion tool to translate inches into centimeters in real-time.",
                        R.drawable.tape
                ),
                new Project(
                        "The Hungry Developer",
                        "A restaurant picker and menu app—because every developer needs a good meal after a long bug-fixing session!",
                        R.drawable.hungry_developer
                )
        };

        ProjectsAdapter adapter = new ProjectsAdapter(projects);

        list.setAdapter(adapter);

    }
}