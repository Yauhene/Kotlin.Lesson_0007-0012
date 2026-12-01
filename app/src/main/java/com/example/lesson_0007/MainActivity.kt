package com.example.lesson_0007

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView


/**class MainActivity : ComponentActivity(), NavigationView.OnNavigationItemSelectedListener
 * по сути объявление используемого интерфейса:
 * NavigationView.OnNavigationItemSelectedListener (аналог implements в java)
 */
class MainActivity : ComponentActivity(), NavigationView.OnNavigationItemSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        navView.setNavigationItemSelectedListener(this)

        var list = ArrayList<ListItem>()
        list.add(ListItem(R.drawable.som, "Сом", "ktfo;;jh hyfdtyr"))
        list.add(ListItem(R.drawable.nalim, "Налим", "ktfo;;jh hyfdtyr"))
        list.add(ListItem(R.drawable.stchuka, "Щука", "ktfo;;jh hyfdtyr"))
        list.add(ListItem(R.drawable.carp, "Карп", "ktfo;;jh hyfdtyr"))



        var rcView = findViewById<RecyclerView>(R.id.rcView)
        Log.d("TEST", "---- I'm here FIRST----------------------------")
        rcView.hasFixedSize()
        Log.d("TEST", "---- I'm here ----------------------------")
        rcView.layoutManager = LinearLayoutManager(this)
        rcView.adapter = MyAdapter(list, this)

//        nav_view.setNavigationItemSelectedListener (this)
//        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
//        drawer.openDrawer(GravityCompat.START)

        Log.d("TEST", " ----- START ------------------")




    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        /**
         * when - аналог switch в java
         */
        when(item.itemId) {
            R.id.id_fish -> Toast.makeText(this, "pressed fish", Toast.LENGTH_SHORT).show()
            R.id.id_na -> Toast.makeText(this, "pressed na", Toast.LENGTH_SHORT).show()
            R.id.id_sna -> Toast.makeText(this, "pressed `sna`", Toast.LENGTH_SHORT).show()
            R.id.id_history-> Toast.makeText(this, "pressed history", Toast.LENGTH_SHORT).show()
        }

        return true
    }


}