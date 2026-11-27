package com.example.mpclass;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;


public class DashboardActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private ViewpagerAdapter viewpagerAdapter;
    private int[] iconList = {R.drawable.home, R.drawable.compass, R.drawable.bell, R.drawable.user};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        findViews();
        initToolbar();
    }

    private void findViews() {
        toolbar = findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewpager);

        setViewPager();
        tabLayout.setupWithViewPager(viewPager);
        setIcon();
    }

    private void initToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("MP");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    private void setViewPager() {
        viewpagerAdapter = new ViewpagerAdapter(getSupportFragmentManager());
        viewpagerAdapter.addFragment(new HomeFragment(), "Home");
        viewpagerAdapter.addFragment(new ExploreFragment(), "Explore");
        viewpagerAdapter.addFragment(new NotificationsFragment(), "Notifications");
        viewpagerAdapter.addFragment(new ProfileFragment(), "Profile");
        viewPager.setAdapter(viewpagerAdapter);
    }

    private void setIcon() {
        tabLayout.getTabAt(0).setIcon(iconList[0]);
        tabLayout.getTabAt(1).setIcon(iconList[1]);
        tabLayout.getTabAt(2).setIcon(iconList[2]);
        tabLayout.getTabAt(3).setIcon(iconList[3]);
    }
}
