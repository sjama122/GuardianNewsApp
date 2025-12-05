package com.example.guardiannews.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.guardiannews.R;
import com.example.guardiannews.model.NewsArticle;

import java.util.List;

public class FavoritesAdapter extends ArrayAdapter<NewsArticle> {

    public FavoritesAdapter(Context context, List<NewsArticle> favorites) {
        super(context, 0, favorites);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_favorite_article, parent, false);
        }

        NewsArticle article = getItem(position);

        TextView title = convertView.findViewById(R.id.textFavTitle);
        TextView section = convertView.findViewById(R.id.textFavSection);

        title.setText(article.getTitle());
        section.setText(article.getSection());

        return convertView;
    }
}

