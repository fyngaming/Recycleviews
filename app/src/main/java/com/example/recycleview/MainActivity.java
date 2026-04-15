package com.example.recycleview;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<ItemData> itemValues;
    private RecyclerView recyclerView;
    private ItemAdapter itemAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        recyclerView = findViewById(R.id.RecyclerView);
        itemValues = new ArrayList<>();
        
        for (int i = 1; i <= 10; i++) {
            itemValues.add(new ItemData("Title Data -" + i, "Subtitle Data -" + i));
        }
        
        itemAdapter = new ItemAdapter(this, itemValues);
        
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(itemAdapter);

        // Tambahkan listener untuk tombol FAB
        View fabAdd = findViewById(R.id.fab_add);
        if (fabAdd != null) {
            fabAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    addData(v);
                }
            });
        }
    }

    public void addData(View view) {
        // PERBAIKAN: Menambahkan kembali subtitle agar muncul di bawah judul
        ItemData data = new ItemData("Title Data - Update", "Subtitle Data - Update");
        itemValues.add(data);
        itemAdapter.notifyDataSetChanged();
        
        // Scroll ke posisi paling bawah agar item baru terlihat
        recyclerView.smoothScrollToPosition(itemValues.size() - 1);
    }
}
