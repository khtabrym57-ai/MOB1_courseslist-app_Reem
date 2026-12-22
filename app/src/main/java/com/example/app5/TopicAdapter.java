package com.example.app5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    private final List<Topic> topics;
    private int itemHeight = 0;

    // ألوان الوضع الداكن للبطاقة والنصوص والأيقونة
    private static final int DARK_CARD_BG = Color.parseColor("#231F26");
    private static final int DARK_TEXT_PRIMARY = Color.parseColor("#F3EDF7");
    private static final int DARK_TEXT_SECONDARY = Color.parseColor("#C7C0CE");
    private static final int DARK_ICON_TINT = Color.parseColor("#D8CFE0");

    public TopicAdapter(List<Topic> topics) {
        this.topics = topics;
    }

    public void setItemHeight(int itemHeight) {
        this.itemHeight = itemHeight;
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic_card, parent, false);

        applyDarkThemeToCard(view);

        if (itemHeight > 0) {
            ViewGroup.LayoutParams params = view.getLayoutParams();
            if (params != null) {
                params.height = itemHeight;
                view.setLayoutParams(params);
            }
        }

        return new TopicViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        Topic topic = topics.get(position);

        applyDarkThemeToCard(holder.itemView);

        if (itemHeight > 0) {
            ViewGroup.LayoutParams params = holder.itemView.getLayoutParams();
            if (params != null && params.height != itemHeight) {
                params.height = itemHeight;
                holder.itemView.setLayoutParams(params);
            }
        }

        holder.title.setText(topic.getTitle());
        holder.title.setTextColor(DARK_TEXT_PRIMARY);

        holder.count.setText(String.valueOf(topic.getCourseCount()));
        holder.count.setTextColor(DARK_TEXT_SECONDARY);

        if (holder.icon != null) {
            holder.icon.setColorFilter(DARK_ICON_TINT);
        }

        Bitmap bitmap = decodeSampledBitmap(holder.itemView, topic.getImageResId(), 400, 300);
        holder.image.setImageBitmap(bitmap);
    }

    @Override
    public int getItemCount() {
        return topics != null ? topics.size() : 0;
    }

    private void applyDarkThemeToCard(View itemView) {
        if (itemView instanceof CardView) {
            ((CardView) itemView).setCardBackgroundColor(DARK_CARD_BG);
        } else {
            itemView.setBackgroundColor(DARK_CARD_BG);
        }
    }

    private Bitmap decodeSampledBitmap(View itemView, int resId, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(itemView.getResources(), resId, options);

        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(itemView.getResources(), resId, options);
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            int halfHeight = height / 2;
            int halfWidth = width / 2;
            while ((halfHeight / inSampleSize) >= reqHeight
                    && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }

    static class TopicViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final ImageView icon;
        final TextView title;
        final TextView count;

        TopicViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.topic_image);
            icon = itemView.findViewById(R.id.topic_icon);
            title = itemView.findViewById(R.id.topic_title);
            count = itemView.findViewById(R.id.topic_count);
        }
    }
}