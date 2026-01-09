package com.ldgen.design_patterns.structural.adapter;

/**
 * 电影播放器
 * 阅读器
 */
public class MoviePlayer implements Player {
    @Override
    public String play() {
        System.out.println("电影播放中 李大帅的宝贵时间...");
        String content = "你好";
        System.out.println(content);
        return content;
    }
}
