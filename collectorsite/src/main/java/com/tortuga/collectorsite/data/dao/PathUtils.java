package com.tortuga.collectorsite.data.dao;

import java.util.Random;

public class PathUtils {


    public static String get(String path)
    {
        return "uploads/" + path;
    }

    public static String getRandomProfilePic(){
        Random random = new Random();

        switch (random.nextInt(7)){
            case 0:
                return "images/profilepics/vinyl_black.png";
            case 1:
                return "images/profilepics/vinyl_blue.png";
            case 2:
                return "images/profilepics/vinyl_gray.png";
            case 3:
                return "images/profilepics/vinyl_green.png";
            case 4:
                return "images/profilepics/vinyl_orange.png";
            case 5:
                return "images/profilepics/vinyl_red.png";
            case 6:
                return "images/profilepics/vinyl_violet.png";
        }
        return null;
    }
}
