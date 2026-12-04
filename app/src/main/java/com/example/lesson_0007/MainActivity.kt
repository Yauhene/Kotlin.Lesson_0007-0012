package com.example.lesson_0007

import android.content.res.TypedArray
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
    var adapter: MyAdapter? = null // переменная адаптера

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        navView.setNavigationItemSelectedListener(this)

        var rcView = findViewById<RecyclerView>(R.id.rcView)
        var list = ArrayList<ListItem>()

        list.addAll(fillArrays(resources.getStringArray(R.array.fish),
            resources.getStringArray(R.array.fish_content),
            getImageId(R.array.fish_image_array)))


// старый способ внесения данных
//        list.add(ListItem(R.drawable.som, "Сом", "ktfo;;jh hyfdtyr"))
//        list.add(ListItem(R.drawable.nalim, "Налим", "ktfo;;jh hyfdtyr"))
//        list.add(ListItem(R.drawable.stchuka, "Щука", "ktfo;;jh hyfdtyr"))
//        list.add(ListItem(R.drawable.carp, "Карп", "ktfo;;jh hyfdtyr"))


        rcView.hasFixedSize()
        rcView.layoutManager = LinearLayoutManager(this)
        adapter = MyAdapter(list, this) // старое присвоение адаптера напрямую
        rcView.adapter = adapter

//        nav_view.setNavigationItemSelectedListener (this)
//        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
//        drawer.openDrawer(GravityCompat.START)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        /**
         * when - аналог switch в java
         */
        when(item.itemId) {
            R.id.id_fish -> {
                Toast.makeText(this, "pressed fish", Toast.LENGTH_SHORT).show()
                adapter?.updateAdapter(fillArrays(resources.getStringArray(R.array.fish),
                    resources.getStringArray(R.array.fish_content),
                    getImageId(R.array.fish_image_array)))

            }
            R.id.id_na -> {
                Toast.makeText(this, "pressed na", Toast.LENGTH_SHORT).show()
                adapter?.updateAdapter(fillArrays(resources.getStringArray(R.array.na),
                    resources.getStringArray(R.array.na_content),
                    getImageId(R.array.na_image_array)))

            }
            R.id.id_sna -> Toast.makeText(this, "pressed `sna`", Toast.LENGTH_SHORT).show()
            R.id.id_history-> Toast.makeText(this, "pressed history", Toast.LENGTH_SHORT).show()
        }
        return true
    }

    /**
     * Функция для формирования данных для приложения из ресурсных файлов
     */
    fun fillArrays(titleArray: Array<String>, contentArray: Array<String>, imageArray: IntArray): List<ListItem> {
        var listItemArray = ArrayList<ListItem>() // создаем пустой массив для данных
        // заполнение массива  данными (изображение, название, описание рыбы)
        for (n in 0..titleArray.size-1) {
            // создаем экземпляр класса ListItem и собираем из ресурсов инфо о конкретной рыбе
            var listItem = ListItem(imageArray[n], titleArray[n], contentArray[n])
            // сохраняем готовый экземпляр в массиве
            listItemArray.add(listItem)
        }
        return listItemArray
    }

    /**
     * Функция для получения по id ресурса с изображениями массива индексов его изображений
     * imageArrayId: Int - id массива с изображениями
     */
    fun getImageId(imageArrayId: Int): IntArray {
        var tArray: TypedArray = resources.obtainTypedArray(imageArrayId) // массив, полученный по его id
        val count = tArray.length() // длина полученного массива
        val ids = IntArray(count) // создается массив чисел типа Int по размеру полученного массива
        // заполнение массива
        for (i in ids.indices) { // в данном случае цикл пробегает по всем существующим индексам массива ids
            ids[i] = tArray.getResourceId(i, 0) // defValue - значение по умолчанию
        }
        tArray.recycle()
        return ids
    }
}