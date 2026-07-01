package com.lgcns.mission.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.NumberFormat;
import java.util.Locale;

public class MissionUtil {

    private static final BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

    public static String getUserInput() {
        String inputString = null;
        try {
            inputString = br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return inputString;
    }
}
