package com.wxj.codebaselearn;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.List;

/**
 * @author wxj
 * @version 1.0.0
 * @ClassName MyStringUtlis.java
 * @Description TODO
 * @createTime 2022年02月16日 19:32:00
 */
public class MyStringUtlis {

    public static void main(String[] args) {

//        System.out.println(formatString("java"));
        String message = "存在以下问题，清单如下：";
        List<String> strings = Arrays.asList("a", "b", "c");
//        String format = MessageFormat.format("存在以下问题，清单如下：{}", strings);

        String format = String.format("存在以下问题，清单如下：%s",
                String.join(", ", strings));
        System.out.println(format);
    }

    public static String formatString(String input){

        return  input + " hello world";
    }
}
