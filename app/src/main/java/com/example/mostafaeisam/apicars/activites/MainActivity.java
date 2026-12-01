package com.example.mostafaeisam.apicars.activites;

import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import com.example.mostafaeisam.apicars.utilities.InternetConnection;
import com.example.mostafaeisam.apicars.R;
import com.example.mostafaeisam.apicars.helpers.BottomNavigationViewHelper;
import com.example.mostafaeisam.apicars.Services.RequestListener;
import com.example.mostafaeisam.apicars.Services.ServiceFactory;
import com.example.mostafaeisam.apicars.classes.Items;
import com.example.mostafaeisam.apicars.fragments.EditFragment;
import com.example.mostafaeisam.apicars.fragments.FavoriteFragment;
import com.example.mostafaeisam.apicars.fragments.HomeFragment;
import com.example.mostafaeisam.apicars.fragments.ListFragment;
import com.example.mostafaeisam.apicars.fragments.BidsFragment;
import com.example.mostafaeisam.apicars.responses.GetCarsListResponse;
import com.google.gson.Gson;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements RequestListener {
    private BottomNavigationView bottomNavigationView;
    public List<Items> mCarsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initView();
        CheckingInternetConnection();
        setHomeFragment();

        // Buttons Of NavigationBar
        BottomNavigationViewHelper.disableShiftMode(bottomNavigationView);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_home:
                        Toast.makeText(MainActivity.this, "Home Clicked", Toast.LENGTH_SHORT).show();
                        setHomeFragment();
                        break;
                    case R.id.action_edit:
                        Toast.makeText(MainActivity.this, "edit Clicked", Toast.LENGTH_SHORT).show();
                        setEditFragment();
                        break;
                    case R.id.action_favorite:
                        Toast.makeText(MainActivity.this, "favorite Clicked", Toast.LENGTH_SHORT).show();
                        setFavoriteFragment();
                        break;
                    case R.id.action_mybids:
                        Toast.makeText(MainActivity.this, "My Bids Clicked", Toast.LENGTH_SHORT).show();
                        setMybidsFragment();
                        break;
                    case R.id.action_list:
                        Toast.makeText(MainActivity.this, "List Clicked", Toast.LENGTH_SHORT).show();
                        setListFragment();
                        break;
                }
                return true;
            }
        });
    }

    private void initView() {
        //used to hide Status Bar
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        bottomNavigationView = findViewById(R.id.btv_buttons);
    }

    private void getCarsData() {
        ServiceFactory.getData(this, "http://api.emiratesauction.com/v2/carsonline", this);
    }

    @Override
    public void onSuccess(Object object) {
        Toast.makeText(this, "Done", Toast.LENGTH_SHORT).show();
        GetCarsListResponse mAllCarsListResponse = new Gson().fromJson((String) object, GetCarsListResponse.class);
        mCarsList.addAll(mAllCarsListResponse.getCarsList());

    }

    @Override
    public void onFailure(int errorCode) {
        //Toast.makeText(this, "Try Again", Toast.LENGTH_SHORT).show();
    }


    private void setListFragment() {
        android.support.v4.app.FragmentManager fragmentManagerList = getSupportFragmentManager();
        android.support.v4.app.FragmentTransaction fragmentTransactionList = fragmentManagerList.beginTransaction();
        ListFragment listFragment = new ListFragment();
        fragmentTransactionList.add(R.id.fragment_container, listFragment);
        fragmentTransactionList.commit();
    }

    private void setMybidsFragment() {
        android.support.v4.app.FragmentManager fragmentManagerMybids = getSupportFragmentManager();
        android.support.v4.app.FragmentTransaction fragmentTransactionMybids = fragmentManagerMybids.beginTransaction();
        BidsFragment bidsFragment = new BidsFragment();
        fragmentTransactionMybids.add(R.id.fragment_container, bidsFragment);
        fragmentTransactionMybids.commit();
    }

    private void setFavoriteFragment() {
        android.support.v4.app.FragmentManager fragmentManagerFavorite = getSupportFragmentManager();
        android.support.v4.app.FragmentTransaction fragmentTransactionFavorite = fragmentManagerFavorite.beginTransaction();
        FavoriteFragment favoriteFragment = new FavoriteFragment();
        fragmentTransactionFavorite.add(R.id.fragment_container, favoriteFragment);
        fragmentTransactionFavorite.commit();
    }

    private void setEditFragment() {
        android.support.v4.app.FragmentManager fragmentManagerEdit = getSupportFragmentManager();
        android.support.v4.app.FragmentTransaction fragmentTransaction = fragmentManagerEdit.beginTransaction();
        EditFragment editFragment = new EditFragment();
        fragmentTransaction.add(R.id.fragment_container, editFragment);
        fragmentTransaction.commit();
    }

    private void setHomeFragment() {
        android.support.v4.app.FragmentManager fragmentManagerHome = getSupportFragmentManager();
        android.support.v4.app.FragmentTransaction fragmentTransactionHome = fragmentManagerHome.beginTransaction();
        HomeFragment homeFragment = new HomeFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bundle_key", (Serializable) mCarsList);
        homeFragment.setArguments(bundle);
        fragmentTransactionHome.add(R.id.fragment_container, homeFragment);
        fragmentTransactionHome.commit();
    }

    public void LinearLayout_Filter(View view) {
        Toast.makeText(this, "Filter List Clicked", Toast.LENGTH_SHORT).show();
    }

    public void LinearLayout_Sort(View view) {
        Toast.makeText(this, "Sort Clicked", Toast.LENGTH_SHORT).show();
    }

    public void LinearLayout_GridView(View view) {
        Toast.makeText(this, "GridView Clicked", Toast.LENGTH_SHORT).show();
    }

    public void goBackButton(View view) {
        onBackPressed();
    }

    private void CheckingInternetConnection() {
        if (InternetConnection.checkConnection(this)) {
            getCarsData();
        } else {
            Toast.makeText(this, "No Internet Connection", Toast.LENGTH_LONG).show();
        }
    }
}
