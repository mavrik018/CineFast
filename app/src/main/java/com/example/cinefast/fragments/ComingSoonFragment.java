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

public class ComingSoonFragment extends Fragment {
    
    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private ArrayList<Movie> movieList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_coming_soon, container, false);
        
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        movieList = new ArrayList<>();
        movieList.add(new Movie(R.drawable.spiderman, "Spider-Man: No Way Home", "Action • 148 min", "https://www.youtube.com/watch?v=JfVOs4VSpmA", true, 0.0));
        movieList.add(new Movie(R.drawable.dune, "Dune", "Sci-Fi • 155 min", "https://www.youtube.com/watch?v=n9xhKvTKcWE", true, 0.0));
        movieList.add(new Movie(R.drawable.topgun, "Top Gun: Maverick", "Action • 130 min", "https://www.youtube.com/watch?v=giXcoVnwO20", true, 0.0));
        
        adapter = new MovieAdapter(getContext(), movieList);
        recyclerView.setAdapter(adapter);
        
        return view;
    }
}
