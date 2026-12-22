package com.example.app5;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TopicAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        applyDarkThemeToScreen();

        recyclerView = findViewById(R.id.topics_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Topic> topics = getTopics();
        adapter = new TopicAdapter(topics);
        recyclerView.setAdapter(adapter);

        adjustCardsHeightToFillScreen();
    }

    private void applyDarkThemeToScreen() {
        View root = findViewById(R.id.main);
        if (root != null) {
            root.setBackgroundColor(Color.parseColor("#141216"));
        }

        TextView titleView = findViewById(R.id.tv_title);
        if (titleView != null) {
            titleView.setTextColor(Color.parseColor("#F5EFF8"));
        }
    }

    private void adjustCardsHeightToFillScreen() {
        recyclerView.post(() -> {
            int totalHeight = recyclerView.getHeight()
                    - recyclerView.getPaddingTop()
                    - recyclerView.getPaddingBottom();
            if (totalHeight <= 0 || adapter == null) {
                return;
            }

            int totalItems = adapter.getItemCount();
            int rows = (int) Math.ceil(totalItems / 2.0);
            int verticalMarginPerRow = dpToPx(10);
            int targetCardHeight = (totalHeight / rows) - verticalMarginPerRow;

            if (targetCardHeight <= 0) {
                return;
            }

            for (int i = 0; i < recyclerView.getChildCount(); i++) {
                View child = recyclerView.getChildAt(i);
                ViewGroup.LayoutParams params = child.getLayoutParams();
                if (params != null) {
                    params.height = targetCardHeight;
                    child.setLayoutParams(params);
                }
            }

            adapter.setItemHeight(targetCardHeight);
            adapter.notifyDataSetChanged();
        });
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    private List<Topic> getTopics() {
        List<Topic> list = new ArrayList<>();
        list.add(new Topic("Architecture", 58, R.drawable.photo1));
        list.add(new Topic("Automotive", 30, R.drawable.photo2));
        list.add(new Topic("Biology", 90, R.drawable.photo3));
        list.add(new Topic("Crafts", 121, R.drawable.photo4));
        list.add(new Topic("Business", 78, R.drawable.photo5));
        list.add(new Topic("Culinary", 118, R.drawable.photo6));
        list.add(new Topic("Design", 423, R.drawable.photo7));
        list.add(new Topic("Ecology", 28, R.drawable.photo8));
        list.add(new Topic("Engineering", 67, R.drawable.photo9));
        list.add(new Topic("Fashion", 92, R.drawable.photo10));
        list.add(new Topic("Finance", 100, R.drawable.photo11));
        list.add(new Topic("Film", 165, R.drawable.photo12));
        list.add(new Topic("Gaming", 37, R.drawable.photo13));
        list.add(new Topic("Geology", 290, R.drawable.photo14));
        return list;
    }
}