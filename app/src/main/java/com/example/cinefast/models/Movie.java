package com.example.cinefast.models;

import java.io.Serializable;

public class Movie implements Serializable {
    private int imageResId;
    private String title;
    private String genreOrDuration;
    private String trailerUrl;
    private boolean isComingSoon;
    private double ticketPrice;

    public Movie(int imageResId, String title, String genreOrDuration, String trailerUrl, boolean isComingSoon, double ticketPrice) {
        this.imageResId = imageResId;
        this.title = title;
        this.genreOrDuration = genreOrDuration;
        this.trailerUrl = trailerUrl;
        this.isComingSoon = isComingSoon;
        this.ticketPrice = ticketPrice;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenreOrDuration() {
        return genreOrDuration;
    }

    public void setGenreOrDuration(String genreOrDuration) {
        this.genreOrDuration = genreOrDuration;
    }

    public String getTrailerUrl() {
        return trailerUrl;
    }

    public void setTrailerUrl(String trailerUrl) {
        this.trailerUrl = trailerUrl;
    }

    public boolean isComingSoon() {
        return isComingSoon;
    }

    public void setComingSoon(boolean comingSoon) {
        isComingSoon = comingSoon;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
