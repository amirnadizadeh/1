package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VerticalAdapter extends RecyclerView.Adapter<VerticalAdapter.ViewHolder> {

    private Context context;
    private List<List<User>> categoryUserList;
    private List<String> categoryTitles;
    private OnUserClickListener listener;

    public VerticalAdapter(Context context, List<String> categoryTitles, List<List<User>> categoryUserList, OnUserClickListener listener) {
        this.context = context;
        this.categoryUserList = categoryUserList;
        this.categoryTitles = categoryTitles;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory;
        RecyclerView horizontalRecyclerView;

        public ViewHolder(View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            horizontalRecyclerView = itemView.findViewById(R.id.horizontalRecyclerView);
        }
    }

    @Override
    public VerticalAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_vertical, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(VerticalAdapter.ViewHolder holder, int position) {
        holder.tvCategory.setText(categoryTitles.get(position));

        HorizontalAdapter horizontalAdapter = new HorizontalAdapter(
                context,
                categoryUserList.get(position),
                listener
        );

        holder.horizontalRecyclerView.setLayoutManager(
                new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        );
        holder.horizontalRecyclerView.setAdapter(horizontalAdapter);
    }

    @Override
    public int getItemCount() {
        return categoryTitles.size();
    }
}
