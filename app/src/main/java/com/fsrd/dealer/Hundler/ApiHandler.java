package com.fsrd.dealer.Hundler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.fsrd.dealer.Interface.ApiInterface;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiHandler
{

//    public static final String PRODUCTION_URL = "https://sms.federalseed.gov.pk/api/";

    public static final String PRODUCTION_URL = "https://sms.federalseed.gov.pk/api/";

    private static ApiInterface apiInterface;

    public static ApiInterface getApiInterface() {


        OkHttpClient okHttpClient = new OkHttpClient().newBuilder()
                .connectTimeout(180, TimeUnit.SECONDS)
                .readTimeout(180, TimeUnit.SECONDS)
                .writeTimeout(180, TimeUnit.SECONDS)
                .build();

        if (apiInterface == null) {

            Gson gson = new GsonBuilder()
                    .setLenient()
                    .create();
            Retrofit retrofit = new Retrofit.Builder().addConverterFactory(GsonConverterFactory.create(gson))
                    .baseUrl(PRODUCTION_URL)
                    .client(okHttpClient)
                    .build();

            apiInterface = retrofit.create(ApiInterface.class);
            return apiInterface;
        } else {
            return apiInterface;
        }
    }

}
