package com.example.bai20_2

import android.graphics.Color
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        registerForContextMenu(findViewById(R.id.txtContext))
    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu?.add(0, 1, 0, "Red")
        menu?.add(0, 2, 1, "Green")
        menu?.add(0, 3, 2, "Black")

        var subMenu = menu?.addSubMenu( 0, 4, 3, "Giới Tính")
        subMenu?.add(1, 6, 2, "Bede")?.setCheckable(true)
        subMenu?.add(1, 4, 0, "Nam")
        subMenu?.add(1, 5, 1, "Nữ")

        subMenu?.setGroupCheckable(1, true, true)
        return super.onCreateOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var txtOption = findViewById<TextView>(R.id.txtOption)
        var txtContext = findViewById<TextView>(R.id.txtContext)
        when (item.itemId) {
            1 -> {
                txtOption.setTextColor(Color.RED)
            }
            2 -> {
                txtOption.setTextColor(Color.GREEN)
            }
            3 -> {
                txtOption.setTextColor(Color.BLACK)
            }
            4 ->{
                txtContext.text = "Nam"
            }
            5 ->{
                txtContext.text = "Nữ"
            }
            6 ->{
                txtContext.text = "Bede"
            }
        }
        return super.onOptionsItemSelected(item)
    }
    override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menu?.add(3, 30, 0, "Red")
        menu?.add(3, 31, 1, "Green")
        menu?.add(3, 32, 2, "Black")
        menu?.setHeaderTitle("Set Color")
    }
    override fun onContextItemSelected(item: MenuItem): Boolean {
        var txtContext = findViewById<TextView>(R.id.txtContext)
        when (item.itemId) {
            30 -> {
                txtContext.setTextColor(Color.RED)
            }
            31 -> {
                txtContext.setTextColor(Color.GREEN)
            }
            32 -> {
                txtContext.setTextColor(Color.BLACK)
            }
        }
        return super.onContextItemSelected(item)
    }
}