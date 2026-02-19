package com.example.sqlitedemo_v1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {


    EditText movie_name;
    EditText year;
    EditText duration;
    RatingBar ratingBar;
    RadioButton pythonMovie, reactMovie;
    RadioButton female;
    RadioButton male;
    CheckBox mssqlMovie, javaMovie;
    Button btnSave, btnAdd;
    MovieReview moviereview;

    //    String strRatingBar;
    int intDuration;
    int intYear;

    DatabaseAccessModifier databaseAccessModifier;

    ArrayAdapter arrayAdapter;

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        movie_name = findViewById(R.id.movie_name);
        year = findViewById(R.id.year);
        duration = findViewById(R.id.duration);
        ratingBar = findViewById(R.id.ratingBar);
        pythonMovie = findViewById(R.id.pythonMovie);
        reactMovie = findViewById(R.id.reactMovie);
        female = findViewById(R.id.female);
        male = findViewById(R.id.male);
        mssqlMovie = findViewById(R.id.mssqlMovie);
        javaMovie = findViewById(R.id.javaMovie);
        btnSave = findViewById(R.id.btnSave);
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.listView);

        databaseAccessModifier = new DatabaseAccessModifier(this);

        arrayAdapter
                = new ArrayAdapter<MovieReview>(MainActivity.this,
                android.R.layout.simple_list_item_1,
                databaseAccessModifier.getResultList());

        listView.setAdapter(arrayAdapter);

        btnSave.setOnClickListener(view -> {

            try {

                intYear = Integer.parseInt(year.getText().toString());
                intDuration = Integer.parseInt(duration.getText().toString());

                moviereview =
                        new MovieReview(
                                -1,
                                movie_name.getText().toString(),
                                pythonMovie.getText().toString(),
                                reactMovie.getText().toString(),
                                mssqlMovie.getText().toString(),
                                javaMovie.getText().toString(),
                                intYear,
                                intDuration,
                                ratingBar.getRating(),
                                female.getText().toString(),
                                male.getText().toString()
                        );

                DatabaseAccessModifier databaseAccessModifier = new DatabaseAccessModifier(MainActivity.this);

                boolean success = databaseAccessModifier.addOne(moviereview);

                Toast.makeText(MainActivity.this,
                        "Data Saved!!!" + success, Toast.LENGTH_SHORT).show();

                arrayAdapter = new ArrayAdapter<MovieReview>(MainActivity.this, android.R.layout.simple_list_item_1, databaseAccessModifier.getResultList());
                listView.setAdapter(arrayAdapter);
            } catch (Exception ex) {
                Toast.makeText(this, "Missing Inputs", Toast.LENGTH_SHORT).show();
            }
        });

        btnAdd.setOnClickListener(view -> {
            databaseAccessModifier = new DatabaseAccessModifier(MainActivity.this);
            List<MovieReview> allMembers = databaseAccessModifier.getResultList();

            arrayAdapter = new ArrayAdapter<MovieReview>(MainActivity.this, android.R.layout.simple_list_item_1, databaseAccessModifier.getResultList());
            listView.setAdapter(arrayAdapter);

            Toast.makeText(MainActivity.this, allMembers.toString(), Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                MovieReview clickedMember = (MovieReview) adapterView.getItemAtPosition(i);
                databaseAccessModifier.deleteOne(clickedMember);
                arrayAdapter = new ArrayAdapter<MovieReview>(MainActivity.this, android.R.layout.simple_list_item_1, databaseAccessModifier.getResultList());
                listView.setAdapter(arrayAdapter);
                Toast.makeText(MainActivity.this, "Deleted " + clickedMember.toString(), Toast.LENGTH_SHORT).show();
            }
        });

    }

}
