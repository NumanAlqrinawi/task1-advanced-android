package com.example.numan_task_1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<AppItem> appList;
    ItemAdapter itemAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);

        appList = new ArrayList<>();
        appList.add(new AppItem("The Holy Quran", "Books & Reference", 4.3, "28 MB", R.drawable.holy_quran));
        appList.add(new AppItem("Google Translate", "Tools • Translation", 4.3, "28 MB", R.drawable.google_translate));
        appList.add(new AppItem("SoundCloud", "Music & Audio ", 4.5, "15 MB", R.drawable.soundcloud));
        appList.add(new AppItem("Telegram", "Communication • Messaging", 3.5, "60 MB", R.drawable.telegram));
        appList.add(new AppItem("Microsoft Word", "Productivity • Documents", 4.5, "72 MB", R.drawable.ms_word));
        appList.add(new AppItem("Notion", "Productivity • Notes", 4.5, "42 MB", R.drawable.notion));
        appList.add(new AppItem("Adobe Lightroom", "Photography • Editor", 4.5, "105 MB", R.drawable.lightroom));
        appList.add(new AppItem("Todoist", "Productivity • Tasks", 4.3, "20 MB", R.drawable.todoist));
        appList.add(new AppItem("Proton VPN", "Tools • Security", 4.5, "35 MB", R.drawable.proton_vpn));
        appList.add(new AppItem("Canva", "Art & Design • Editor", 4.6, "38 MB", R.drawable.canva));
        appList.add(new AppItem("ChatGPT", "Productivity • AI", 4.8, "45 MB", R.drawable.chatgpt));
        appList.add(new AppItem("The Holy Quran", "Books & Reference", 4.3, "28 MB", R.drawable.holy_quran));
        appList.add(new AppItem("Google Translate", "Tools • Translation", 4.3, "28 MB", R.drawable.google_translate));
        appList.add(new AppItem("SoundCloud", "Music & Audio ", 4.5, "15 MB", R.drawable.soundcloud));
        appList.add(new AppItem("Telegram", "Communication • Messaging", 3.5, "60 MB", R.drawable.telegram));
        appList.add(new AppItem("Microsoft Word", "Productivity • Documents", 4.5, "72 MB", R.drawable.ms_word));
        appList.add(new AppItem("Notion", "Productivity • Notes", 4.5, "42 MB", R.drawable.notion));
        appList.add(new AppItem("Adobe Lightroom", "Photography • Editor", 4.5, "105 MB", R.drawable.lightroom));
        appList.add(new AppItem("Todoist", "Productivity • Tasks", 4.3, "20 MB", R.drawable.todoist));
        appList.add(new AppItem("Proton VPN", "Tools • Security", 4.5, "35 MB", R.drawable.proton_vpn));
        appList.add(new AppItem("Canva", "Art & Design • Editor", 4.6, "38 MB", R.drawable.canva));
        appList.add(new AppItem("ChatGPT", "Productivity • AI", 4.8, "45 MB", R.drawable.chatgpt));

        itemAdapter = new ItemAdapter(this, appList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(itemAdapter);
    }
}