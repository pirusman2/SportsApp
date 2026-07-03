package com.example.sportsapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1 recyclerView
        val recyclerView: RecyclerView = findViewById(R.id.recyclerview)
        recyclerView.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.VERTICAL,false
        )

        // 2 DataSource : List of sportsModel objects
        var sportsList: ArrayList<SportsModel> = ArrayList()

        val sport1 = SportsModel(R.drawable.football,"Football")
        val sport2 = SportsModel(R.drawable.basketball,"BasketBall")
        val sport3 = SportsModel(R.drawable.ping,"PingPong")
        val sport4 = SportsModel(R.drawable.tennis,"Tennis")
        val sport5 = SportsModel(R.drawable.volley,"VolleyBall")

        sportsList.add(sport1)
        sportsList.add(sport2)
        sportsList.add(sport3)
        sportsList.add(sport4)
        sportsList.add(sport5)

        // 3 Adapter
        val adapter = SportsAdapter(sportsList)
        recyclerView.adapter = adapter
    }
}