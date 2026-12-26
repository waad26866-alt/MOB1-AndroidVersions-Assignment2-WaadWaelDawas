package com.example.androidversions;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.androidversions.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private boolean ascending = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setupRecyclerView();//استدعاء دالة تجهيز القائمة وعرض البيانات
        setupSortButton();//استدعاء دالة ربط زر الفرز.
    }
    private void setupRecyclerView() {
        versionList = createAndroidVersions();
        mainBinding.recyclerViewVersions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AndroidVersionAdapter(versionList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });

        mainBinding.recyclerViewVersions.setAdapter(adapter);
    }

    private void setupSortButton() {
        mainBinding.btnSort.setOnClickListener(v -> {
            Comparator<AndroidVersion> comparator =
                    (a, b) -> a.getCodeName().compareToIgnoreCase(b.getCodeName());
            if (!ascending) {
                comparator = comparator.reversed();
            }
            Collections.sort(versionList, comparator);
            ascending = !ascending;
            mainBinding.btnSort.setText(ascending ? "Sort Z-A" : "Sort A-Z");
            adapter.notifyDataSetChanged(); //إخبار الـ Adapter أن البيانات تغيرت لإعادة رسم القائمة.
        });
    }

    private List<AndroidVersion> createAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();

        list.add(new AndroidVersion(R.drawable.donat, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.eclair, "Eclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(R.drawable.ice, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(R.drawable.jelly, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(R.drawable.marshamelwo, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1"));
        return list;
    }
}
