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

public class NewsAdapter extends ArrayAdapter<NewsArticle> {

    public NewsAdapter(Context context, List<NewsArticle> articles) {
        super(context, 0, articles);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_news_article, parent, false);
        }

        NewsArticle article = getItem(position);

        TextView title = convertView.findViewById(R.id.textTitle);
        TextView section = convertView.findViewById(R.id.textSection);

        title.setText(article.getTitle());
        section.setText(article.getSection());

        return convertView;
    }
}

