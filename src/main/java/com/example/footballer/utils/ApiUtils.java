package com.example.footballer.utils;

import com.example.footballer.constants.ApiConstant;

public class ApiUtils {

    public static String getCurrentMethodName(){

        try {

            return Thread.currentThread().getStackTrace()[2].getMethodName();

        }catch (Exception e){
            return ApiConstant.UNDEFINED;
        }
    }

}
