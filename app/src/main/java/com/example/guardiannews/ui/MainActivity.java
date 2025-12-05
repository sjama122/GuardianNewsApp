package com.example.guardiannews.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.guardiannews.R;
import com.example.guardiannews.model.NewsArticle;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editSearch;
    private Button btnSearch;
    private ProgressBar progressBar;
    private ListView listResults;
    private DrawerLayout drawerLayout;

    private ArrayList<NewsArticle> articles = new ArrayList<>();
    private NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Drawer
        drawerLayout = findViewById(R.id.drawerLayout);

        // UI
        editSearch = findViewById(R.id.editSearch);
        btnSearch = findViewById(R.id.btnSearch);
        progressBar = findViewById(R.id.progressBar);
        listResults = findViewById(R.id.listResults);

        // Adapter
        newsAdapter = new NewsAdapter(this, articles);
        listResults.setAdapter(newsAdapter);

        // Search click
        btnSearch.setOnClickListener(v -> {
            String q = editSearch.getText().toString().trim();
            if (q.isEmpty()) {
                Toast.makeText(this, "Enter a search term", Toast.LENGTH_SHORT).show();
                return;
            }
            new FetchNewsTask().execute(q);
        });

        // Click open details screen
        listResults.setOnItemClickListener((parent, view, position, id) -> {
            NewsArticle article = articles.get(position);

            Intent intent = new Intent(MainActivity.this, ArticleDetailsActivity.class);
            intent.putExtra("title", article.getTitle());
            intent.putExtra("url", article.getUrl());
            intent.putExtra("section", article.getSection());

            startActivity(intent);
        });
    }

    // Open drawer when pressing back button in toolbar
    @Override
    public boolean onSupportNavigateUp() {
        drawerLayout.openDrawer(GravityCompat.START);
        return true;
    }

    /**
     * Fetch API Results
     */
    private class FetchNewsTask extends AsyncTask<String, Void, ArrayList<NewsArticle>> {

        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
        }

        @Override
        protected ArrayList<NewsArticle> doInBackground(String... params) {
            String query = params[0];
            String apiKey = "test"; // Your API KEY
            String urlString =
                    "https://content.guardianapis.com/search?q="
                            + query + "&api-key=" + apiKey;

            ArrayList<NewsArticle> list = new ArrayList<>();

            try {
                URL url = new URL(urlString);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(conn.getInputStream()));

                StringBuilder json = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }

                JSONObject root = new JSONObject(json.toString());
                JSONObject response = root.getJSONObject("response");
                JSONArray results = response.getJSONArray("results");

                for (int i = 0; i < results.length(); i++) {
                    JSONObject obj = results.getJSONObject(i);

                    String title = obj.getString("webTitle");
                    String section = obj.getString("sectionName");
                    String urlArticle = obj.getString("webUrl");

                    list.add(new NewsArticle(title, section, urlArticle));
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            return list;
        }

        @Override
        protected void onPostExecute(ArrayList<NewsArticle> result) {
            progressBar.setVisibility(View.GONE);

            articles.clear();
            articles.addAll(result);
            newsAdapter.notifyDataSetChanged();
        }
    }
}
