package com.example.tracks;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    Context context;
    ArrayList<F1Track> trackList;
    private OnItemClickListener itemClickListener;

    public MyAdapter(Context context, ArrayList<F1Track> trackList) {
        this.context = context;
        this.trackList = trackList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){
        View v = LayoutInflater.from(context).inflate(R.layout.item, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder,int position){
        F1Track track = trackList.get(position);

        holder.trackName.setText(track.getTrackName());
        holder.raceDistance.setText(track.getRaceDistance());
        holder.numberOfLaps.setText(track.getNumberOfLaps());
        holder.firstGrandPrix.setText(track.getFirstGrandPrix());

        if (track.getImageUrl() == null || track.getImageUrl().isEmpty()) {
            Picasso.get().load(R.drawable.ic_launcher_foreground).into(holder.trackImage);
        } else {
            Picasso.get().load(track.getImageUrl()).into(holder.trackImage);
        }

        holder.trackName.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return trackList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView trackName, raceDistance, numberOfLaps, firstGrandPrix;
        ImageView trackImage;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            trackName = itemView.findViewById(R.id.tvTrackName);
            raceDistance = itemView.findViewById(R.id.tvRaceDistance);
            numberOfLaps = itemView.findViewById(R.id.tvNumberOfLaps);
            firstGrandPrix = itemView.findViewById(R.id.tvFirstGrandPrix);
            trackImage = itemView.findViewById(R.id.ivStadiumImage);
        }
    }


    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }
}
