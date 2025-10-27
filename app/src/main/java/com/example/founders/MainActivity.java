package com.example.founders;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FounderAdapter adapter;
    List<Founder> founderList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.founderRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        founderList = new ArrayList<>();

//  CAT FOUNDERS
        founderList.add(new Founder("Billu", R.drawable.cat1, "Founder and creative thinker. Known for his sharp eyes and smarter ideas."));
        founderList.add(new Founder("Kallu", R.drawable.cat2, "Design Head. Mixes simplicity with beauty — every screen has his touch."));
        founderList.add(new Founder("Mithu", R.drawable.cat3, "Tech wizard who codes faster than he blinks. The brain behind every feature."));
        founderList.add(new Founder("Chintu", R.drawable.cat4, "Marketing head and social butterfly — makes everyone notice the brand."));
        founderList.add(new Founder("Sweety", R.drawable.cat5, "Finance guru who balances every rupee — and loves her morning milk."));

//  DOG FOUNDERS
        founderList.add(new Founder("Sheru", R.drawable.dog1, "CEO and motivator-in-chief. Leads with energy and loyalty, never misses a deadline."));
        founderList.add(new Founder("Raju", R.drawable.dog2, "Head of Operations. Keeps the team disciplined and projects running like clockwork."));
        founderList.add(new Founder("Bholu", R.drawable.dog3, "Product Manager with a kind heart. Keeps the users happy and the app stable."));
        founderList.add(new Founder("Tommy", R.drawable.dog4, "Lead Developer. Debugs faster than you can say 'fetch'."));
        founderList.add(new Founder("Rocky", R.drawable.dog5, "Creative Director. Adds flair and fun to every campaign."));
        founderList.add(new Founder("Kaju", R.drawable.dog6, "Community Manager. Builds strong connections and never forgets a friendly face."));

        adapter = new FounderAdapter(this, founderList);
        recyclerView.setAdapter(adapter);
    }
}
