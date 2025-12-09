package com.example.tracks;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class TrackListFragment extends Fragment {

    private RecyclerView recyclerView;
    private TrackListAdapter adapter;
    private ArrayList<F1Track> trackList;
    private FirebaseFirestore db;

    public TrackListFragment() { }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_track_list, container, false);

        recyclerView = view.findViewById(R.id.rvTracklist);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        trackList = new ArrayList<>();

        adapter = new TrackListAdapter(getActivity(), trackList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        loadTracks();

        return view;
    }

    private void loadTracks() {
        db.collection("Tracks")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    trackList.clear();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        F1Track track = doc.toObject(F1Track.class);
                        if (track != null) trackList.add(track);
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(Throwable::printStackTrace);
    }
}
