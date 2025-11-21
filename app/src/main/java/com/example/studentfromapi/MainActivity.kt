package com.example.studentfromapi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentfromapi.apisupport.Student
import com.example.studentfromapi.helpers.RecyclerviewAdapterStudent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val rv = findViewById<RecyclerView>(R.id.studentListRV)
        rv.layoutManager = LinearLayoutManager(this)
        val list = listOf<Student>(
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
        )
        rv.adapter = RecyclerviewAdapterStudent(list)
    }
}