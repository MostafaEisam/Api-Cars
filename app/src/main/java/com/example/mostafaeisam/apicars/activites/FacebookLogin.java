package com.example.mostafaeisam.apicars.activites;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.widget.TextView;

import com.example.mostafaeisam.apicars.R;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import butterknife.BindView;
import butterknife.ButterKnife;

public class FacebookLogin extends AppCompatActivity {
    @BindView(R.id.login_button)
    LoginButton login_button;
    CallbackManager callbackManager;
    /*
    @BindView(R.id.tv)
    TextView tv;
*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FacebookSdk.sdkInitialize(getApplicationContext());
        setContentView(R.layout.activity_facebook_login);
        ButterKnife.bind(this);
        callbackManager = CallbackManager.Factory.create();

        login_button.registerCallback(callbackManager, new FacebookCallback<LoginResult>() {
            @Override
            public void onSuccess(LoginResult loginResult) {
                /*
                tv.setText("Login success \n"+
                loginResult.getAccessToken().getUserId()+
                "\n"+
                loginResult.getAccessToken().getToken());
                */
                Intent i = new Intent(FacebookLogin.this, MainActivity.class);
                startActivity(i);
            }

            @Override
            public void onCancel() {
                //tv.setText("Login Cancelled");
            }

            @Override
            public void onError(FacebookException error) {
                //tv.setText("Error");
            }
        });

        //getHashKey();

    }

    private void getHashKey() {

        PackageInfo info;
        try {
            info = getPackageManager().getPackageInfo("com.example.mostafaeisam.apicars", PackageManager.GET_SIGNATURES);
            for (Signature signature : info.signatures) {
                MessageDigest md;
                md = MessageDigest.getInstance("SHA");
                md.update(signature.toByteArray());
                String something = new String(Base64.encode(md.digest(), 0));
                //String something = new String(Base64.encodeBytes(md.digest()));
                Log.e("hash key", something);
            }
        } catch (PackageManager.NameNotFoundException e1) {
            //Log.e("name not found", e1.toString());
        } catch (NoSuchAlgorithmException e) {
           // Log.e("no such an algorithm", e.toString());
        } catch (Exception e) {
           // Log.e("exception", e.toString());
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        callbackManager.onActivityResult(requestCode,resultCode,data);
    }

}
