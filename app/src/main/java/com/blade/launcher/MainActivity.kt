package com.blade.launcher

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private var currentWall = 0
    private val walls = listOf(
        R.drawable.blade_wallpaper1, R.drawable.blade_wallpaper2,
        R.drawable.blade_wallpaper3, R.drawable.blade_wallpaper4
    )
    private lateinit var apps: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val wallpaper = findViewById<ImageView>(R.id.wallpaper)
        val clock = findViewById<TextView>(R.id.clock)
        val date = findViewById<TextView>(R.id.dateText)
        apps = findViewById(R.id.appsList)

        val tf = BladeFont.get(this)
        if (tf != null) {
            clock.typeface = tf
            date.typeface = tf
            findViewById<Button>(R.id.drawerBtn).typeface = tf
        }
        clock.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        date.text = SimpleDateFormat("dd MMMM  |  'DAYWALKER'", Locale("ru")).format(Date()).uppercase()

        wallpaper.setOnClickListener {
            currentWall = (currentWall + 1) % walls.size
            wallpaper.setImageResource(walls[currentWall])
        }
        findViewById<Button>(R.id.drawerBtn).setOnClickListener { showApps() }
    }

    private fun showApps() {
        val list = AppsAdapter.load(this)
        apps.layoutManager = GridLayoutManager(this, 4)
        apps.adapter = AppsAdapter(this, list)
        apps.visibility = View.VISIBLE
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (apps.visibility == View.VISIBLE) apps.visibility = View.GONE
    }

    override fun onNewIntent(intent: android.content.Intent?) {
        super.onNewIntent(intent)
        apps.visibility = View.GONE
    }
}
