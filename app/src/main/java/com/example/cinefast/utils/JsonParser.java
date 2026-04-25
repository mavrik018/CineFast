package com.example.cinefast.utils;

import android.content.Context;
import com.example.cinefast.models.Movie;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class JsonParser {

    public static ArrayList<Movie> getMoviesFromJson(Context context) {
        ArrayList<Movie> movieList = new ArrayList<>();
        String json = null;
        try {
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");

            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                
                String title = obj.getString("title");
                String genre = obj.getString("genreOrDuration");
                String trailer = obj.getString("trailerUrl");
                boolean comingSoon = obj.getBoolean("isComingSoon");
                double price = obj.getDouble("ticketPrice");
                String imageName = obj.getString("imageName");
                
                // Get resource ID from name
                int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
                
                movieList.add(new Movie(resId, title, genre, trailer, comingSoon, price));
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
        return movieList;
    }
}
