package com.example.lab3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .replace(R.id.input_container, InputFragment())
            .commit()
    }


    fun showResult(info: String) {
        val frag = ResultFragment.newInstance(info)
        supportFragmentManager.beginTransaction()
            .replace(R.id.result_container, frag)
            .commit()
    }

    fun resetAll() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.input_container, InputFragment())
            .remove(supportFragmentManager.findFragmentById(R.id.result_container)!!)
            .commit()
    }
}