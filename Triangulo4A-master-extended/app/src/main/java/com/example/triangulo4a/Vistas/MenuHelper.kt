package com.example.triangulo4a.Vistas

import android.content.Intent
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity

object MenuHelper {
    fun handleMenu(item: MenuItem, activity: AppCompatActivity): Boolean {
        when (item.itemId) {
            com.example.triangulo4a.R.id.action_triangulo -> {
                // TrianguloActivity likely exists in project
                try {
                    val cls = Class.forName("com.example.triangulo4a.Vistas.MainActivity")
                    activity.startActivity(Intent(activity, cls))
                } catch (_: Exception) {}
                return true
            }
            com.example.triangulo4a.R.id.action_rectangulo -> {
                try {
                    val cls = Class.forName("com.example.triangulo4a.Vistas.RectanguloActivity")
                    activity.startActivity(Intent(activity, cls))
                } catch (_: Exception) {}
                return true
            }
            com.example.triangulo4a.R.id.action_trapecio -> {
                try {
                    val cls = Class.forName("com.example.triangulo4a.Vistas.TrapecioActivity")
                    activity.startActivity(Intent(activity, cls))
                } catch (_: Exception) {}
                return true
            }
            com.example.triangulo4a.R.id.action_rombo -> {
                try {
                    val cls = Class.forName("com.example.triangulo4a.Vistas.RomboActivity")
                    activity.startActivity(Intent(activity, cls))
                } catch (_: Exception) {}
                return true
            }
        }
        return false
    }
}
