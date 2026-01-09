package com.ldgen.design_patterns.structural.adapter.clazz;

import com.ldgen.design_patterns.structural.adapter.MoviePlayer;
import com.ldgen.design_patterns.structural.adapter.obj.JPMoviePlayerAdapter;

public class MainTest {
    public static void main(String[] args) {
        MoviePlayer player = new MoviePlayer();
//        JPMoviePlayerAdapter adapter = new JPMoviePlayerAdapter(player);
//
//
//        adapter.play();
        player.play();

    }
}
