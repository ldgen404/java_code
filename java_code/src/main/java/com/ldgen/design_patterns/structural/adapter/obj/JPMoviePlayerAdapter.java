package com.ldgen.design_patterns.structural.adapter.obj;

import com.ldgen.design_patterns.structural.adapter.Player;
import com.ldgen.design_patterns.structural.adapter.Zh_JPTranslator;
import com.ldgen.design_patterns.structural.adapter.Translator;
/**
 * 组合的方式：对象结构模型，适配转换到了翻译器的功能上
 * （继承，组合）、封装、多态
 */
public class JPMoviePlayerAdapter implements Player {
    //组合的方式
    private Translator translator = new Zh_JPTranslator(); //翻译官
    private Player target;//被适配对象
    public JPMoviePlayerAdapter(Player target){
        this.target = target;
    }



    @Override
    public String play() {
        String play = target.play();
        //转换字幕
        String translate = translator.translate(play);
        System.out.println("日文"+translate);
        return play;
    }
}
