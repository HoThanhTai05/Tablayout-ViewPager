package com.example.webmasterdotnetvn.tablayoutviewpagerbaitap;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager; // Sửa
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public class Tab3Fragment extends Fragment {
    RecyclerView recyclerView;
    ArrayList<ItemModel> items;

    // --- DÁN LẠI 3 MẢNG CHO ĐÚNG ---
    int[] danhSachCo = { R.drawable.vietnam_flag, R.drawable.japan_flag, R.drawable.france_flag, R.drawable.korea_flag, R.drawable.usa_flag, R.drawable.england_flag, R.drawable.thailand_flag, R.drawable.germany_flag, R.drawable.canada_flag, R.drawable.australia_flag };
    String[] danhSachTen = { "Việt Nam", "Nhật Bản", "Pháp", "Hàn Quốc", "Hoa Kỳ (Mỹ)", "Anh Quốc", "Thái Lan", "Đức", "Canada", "Úc (Australia)" };
    String[] danhSachMoTa = { "Thủ đô: Hà Nội", "Thủ đô: Tokyo", "Thủ đô: Paris", "Thủ đô: Seoul", "Thủ đô: Washington, D.C.", "Thủ đô: London", "Thủ đô: Bangkok", "Thủ đô: Berlin", "Thủ đô: Ottawa", "Thủ đô: Canberra" };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab3, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        items = new ArrayList<>();

        int soLuongData = danhSachCo.length;
        for(int i = 0; i < 20; i++) { // Lặp 20 lần
            int index = i % soLuongData; // Lấy data xoay vòng
            items.add(new ItemModel(danhSachCo[index], danhSachTen[index], danhSachMoTa[index]));
        }

        MyItemAdapter adapter = new MyItemAdapter(getContext(), items);
        recyclerView.setAdapter(adapter);

        // Tab 3: List Ngang
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false)); // Sửa

        return view;
    }
}
