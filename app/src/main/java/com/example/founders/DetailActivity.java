package com.example.founders;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailActivity extends AppCompatActivity {

    ImageView imageView;
    TextView nameView, descView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // show back arrow
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        imageView = findViewById(R.id.detailImage);
        nameView = findViewById(R.id.detailName);
        descView = findViewById(R.id.detailDescription);

        // Get data from intent
        String name = getIntent().getStringExtra("name");
        int image = getIntent().getIntExtra("image", 0);
        String description = getIntent().getStringExtra("description");

        // Set data
        nameView.setText(name);
        imageView.setImageResource(image);
        descView.setText(description);
    }
}
