package com.heart.util;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class KuoHao {
    /*public static Map<String, String> extractTextInBrackets(String input, boolean includeBrackets) {
        Map<String,String> result =new HashMap<>();
        if (input == null || input.length() == 0) {
            result.put("emo","null");
            return result;
        }

        // 正则表达式，匹配圆括号()中的内容
        // 这里使用非贪婪模式匹配，确保能正确处理多个括号的情况
        Pattern pattern = Pattern.compile("\\((.*?)\\)");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            if (includeBrackets) {
                // 包含括号本身
                result.put("emo",matcher.group(0));
            } else {
                // 只包含括号内的内
                result.put("emo",matcher.group(1));
            }
        }

        return result;
    }*/

    public static List<String> extractTextInBrackets(String input, boolean includeBrackets) {
        List<String> result =new ArrayList<>();
        //Map<String,String> result =new HashMap<>();
        if (input == null || input.length() == 0) {
            result.add(input);
            return result;
        }

        // 正则表达式，匹配圆括号()中的内容
        // 这里使用非贪婪模式匹配，确保能正确处理多个括号的情况
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            if (includeBrackets) {
                // 包含括号本身
                result.add(matcher.group(0));
            } else {
                // 只包含括号内的内荣
                result.add(matcher.group(1));
            }
        }

        return result;
    }
}
