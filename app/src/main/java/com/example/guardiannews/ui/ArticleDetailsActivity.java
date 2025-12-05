package com.example.guardiannews.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.guardiannews.R;

public class ArticleDetailsActivity extends AppCompatActivity {

    TextView txtTitle, txtSection, txtUrl;
    Button btnOpen, btnFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_article_details);

        txtTitle = findViewById(R.id.txtTitle);
        txtSection = findViewById(R.id.txtSection);
        txtUrl = findViewById(R.id.txtUrl);
        btnOpen = findViewById(R.id.btnOpen);
        btnFavorite = findViewById(R.id.btnFavorite);

        // Receive article info from MainActivity
        Intent intent = getIntent();
        String title = intent.getStringExtra("title");
        String section = intent.getStringExtra("section");
        String url = intent.getStringExtra("url");

        txtTitle.setText(title);
        txtSection.setText(section);
        txtUrl.setText(url);

        // Open article in browser
        btnOpen.setOnClickListener(v -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(browserIntent);
        });

        // TODO: Save article to Favorites (next step)
        btnFavorite.setOnClickListener(v -> {
            // Placeholder for now
        });
    }
}
