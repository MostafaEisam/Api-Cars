package com.example.mostafaeisam.apicars.Services;

import android.content.Context;
import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;
import com.koushikdutta.ion.Response;

public class ServiceFactory {

    public static void getData(Context context, String url, final RequestListener listener) {

        Ion.with(context)
                .load(url)
                .asString()
                .withResponse()
                .setCallback(new FutureCallback<Response<String>>() {
                    @Override
                    public void onCompleted(Exception e, com.koushikdutta.ion.Response<String> result) {
                        if (result==null || result.getHeaders().code()!=200){
                            if (result==null)
                                listener.onFailure(1);
                            else
                                listener.onFailure(result.getHeaders().code());
                        }else{
                            listener.onSuccess(result.getResult());
                        }
                    }
                });
/*
        RequestQueue queue = Volley.newRequestQueue(context);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        listener.onSuccess(response);
                    }

                }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                listener.onFailure(error.networkResponse.statusCode);
            }
        });
        queue.add(stringRequest);
*/
    }
}
