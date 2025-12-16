package ceb.service;

import java.util.Random;

public class Helper {
    public static String randomString(int len){
        StringBuffer sb = new StringBuffer();
        String pattern = "234567890qwertyuiopasdfghjklzxcvbnm";
        Random random = new Random();
        for(int i = 0;i < len; i++  ){
            sb.append(pattern.charAt(random.nextInt(0, pattern.length())));
        }
        return sb.toString();
    }
}
