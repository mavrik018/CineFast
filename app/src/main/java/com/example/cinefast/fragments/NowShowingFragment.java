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
        ArrayList<Movie> allMovies = com.example.cinefast.utils.JsonParser.getMoviesFromJson(getContext());
        for (Movie movie : allMovies) {
            if (!movie.isComingSoon()) {
                movieList.add(movie);
            }
        }
        
        adapter = new MovieAdapter(getContext(), movieList);
        recyclerView.setAdapter(adapter);
        
        return view;
    }
}
