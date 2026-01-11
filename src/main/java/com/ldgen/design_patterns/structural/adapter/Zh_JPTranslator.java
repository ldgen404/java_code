package com.ldgen.design_patterns.structural.adapter;

/**
 * ZH_JP翻译器
 * ZH_EN翻译器
 */
public class Zh_JPTranslator implements Translator {
    @Override
    public String translate(String text) {
        if ("你好".equals(text)) {
            return "空你吉瓦";
        }
        if ("什么".equals(text)) {
            return "纳尼";
        }
        return "***********";
    }
}
