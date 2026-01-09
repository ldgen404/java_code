package com.ldgen.design_patterns.structural.adapter.obj;

import com.ldgen.design_patterns.structural.adapter.MoviePlayer;

public class MainTest {
    public static void main(String[] args) {
        JPMoviePlayerAdapter jpMoviePlayerAdapter = new JPMoviePlayerAdapter(new MoviePlayer());
        jpMoviePlayerAdapter.play();
    }
}
