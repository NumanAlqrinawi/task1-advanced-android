package com.example.numan_task_1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.MyHolder> {

    Context ctx;
    ArrayList<AppItem> data;

    public ItemAdapter(Context ctx, ArrayList<AppItem> data) {
        this.ctx = ctx;
        this.data = data;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.app_row, parent, false);
        return new MyHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        AppItem current = data.get(position);
        holder.txtNum.setText((position + 1) + "");
        holder.txtTitle.setText(current.appTitle);
        holder.txtType.setText(current.appType);
        holder.txtScore.setText(current.score + " ★");
        holder.txtSize.setText(current.appSize);
        holder.imgApp.setImageResource(current.appImg);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public class MyHolder extends RecyclerView.ViewHolder {
        TextView txtNum, txtTitle, txtType, txtScore, txtSize;
        ImageView imgApp;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            txtNum = itemView.findViewById(R.id.txtNum);
            imgApp = itemView.findViewById(R.id.imgApp);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtType = itemView.findViewById(R.id.txtType);
            txtScore = itemView.findViewById(R.id.txtScore);
            txtSize = itemView.findViewById(R.id.txtSize);
        }
    }
}
