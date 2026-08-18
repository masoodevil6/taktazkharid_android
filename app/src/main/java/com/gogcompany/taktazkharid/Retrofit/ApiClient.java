package com.gogcompany.taktazkharid.Retrofit;

import android.content.Context;
import android.content.SharedPreferences;

import com.gogcompany.taktazkharid.core.BaseModel;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class ApiClient {

    private static final String baseUrl = URL_SITE + "API/";
    private static Retrofit apiClient;
    private ApiClient(){

    }

    /*private OkHttpClient getDataLoginForRequest(Context context){
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(new Interceptor() {
                    @Override
                    public Response intercept(Chain chain) throws IOException {
                        Request oldRequest = chain.request();
                        Request.Builder newRequest = oldRequest.newBuilder();

                        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
                        String email = sharedPreferences.getString("clientEmail" , "");
                        String token = sharedPreferences.getString("clientToken" , "");

                        newRequest.addHeader("email" , email);
                        newRequest.addHeader("token" , token);

                        newRequest.method(oldRequest.method(),oldRequest.body());

                        return chain.proceed(newRequest.build());
                    }
                })
                .build();

        return okHttpClient;
    }*/




    public static Retrofit getApiClient(){
        if (apiClient == null){
            Gson gson = new GsonBuilder()
                    .setLenient()
                    .create();

            apiClient = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .addConverterFactory(GsonConverterFactory.create(gson))
                    .build();
        }
        return apiClient;
    }
}
