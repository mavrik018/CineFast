package com.example.cinefast.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinefast.R;
import com.example.cinefast.adapters.MovieAdapter;
import com.example.cinefast.models.Movie;

import java.util.ArrayList;

public class NowShowingFragment extends Fragment {
    
    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private ArrayList<Movie> movieList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_now_showing, container, false);
        
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        movieList = new ArrayList<>();
        movieList.add(new Movie(R.drawable.dark_night, "The Dark Knight", "Action • 152 min", "https://www.youtube.com/watch?v=EXeTwQWrcwY", false, 15.0));
        movieList.add(new Movie(R.drawable.inception, "Inception", "Sci-Fi • 148 min", "https://www.youtube.com/watch?v=YoHD9XEInc0", false, 15.0));
        movieList.add(new Movie(R.drawable.interstellar, "Interstellar", "Sci-Fi • 169 min", "https://www.youtube.com/watch?v=zSWdZVtXT7E", false, 20.0));
        movieList.add(new Movie(R.drawable.avengers, "Avengers: Endgame", "Action • 181 min", "https://www.youtube.com/watch?v=TcMBFSGVi1c", false, 18.0));
        
        adapter = new MovieAdapter(getContext(), movieList);
        recyclerView.setAdapter(adapter);
        
        return view;
    }
}
