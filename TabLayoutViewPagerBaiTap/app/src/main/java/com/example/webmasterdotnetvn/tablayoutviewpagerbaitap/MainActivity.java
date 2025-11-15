package com.example.webmasterdotnetvn.tablayoutviewpagerbaitap;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager2 viewPager;
    ViewPagerAdapter viewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);

        // 1. Khởi tạo ViewPagerAdapter
        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);

        // 2. Gắn TabLayout với ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        // Cài đặt tên cho từng tab
                        switch (position) {
                            case 0:
                                tab.setText("List Dọc");
                                tab.setIcon(R.drawable.ic_launcher_background); // (Bạn có thể đổi icon khác)
                                break;
                            case 1:
                                tab.setText("List Lưới");
                                tab.setIcon(R.drawable.ic_launcher_background);
                                break;
                            case 2:
                                tab.setText("List Ngang");
                                tab.setIcon(R.drawable.ic_launcher_background);
                                break;
                        }
                    }
                }).attach(); // Rất quan trọng
    }
}