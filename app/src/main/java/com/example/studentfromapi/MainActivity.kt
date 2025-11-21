package com.example.studentfromapi

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentfromapi.apisupport.MyRetrofit
import com.example.studentfromapi.apisupport.Student
import com.example.studentfromapi.apisupport.StudentService
import com.example.studentfromapi.helpers.RecyclerviewAdapterStudent
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    lateinit var list:List<Student>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val rv = findViewById<RecyclerView>(R.id.studentListRV)
        rv.layoutManager = LinearLayoutManager(this)
//        val list = listOf<Student>(
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//            Student("20/2/2001","Aslam","BSCS","22-1112","3A"),
//        )

        val service = MyRetrofit.getService(StudentService::class.java)
        val callStudents = service.getStudents()
        callStudents.enqueue(object: Callback<List<Student>> {
            override fun onResponse(
                call: Call<List<Student>?>,
                response: Response<List<Student>?>
            ) {
                if(response.isSuccessful)
                {
                    //Log.i("DATA", response.body().toString())
                    list = response.body()!!
                    rv.adapter = RecyclerviewAdapterStudent(list)
                }
            }

            override fun onFailure(
                call: Call<List<Student>?>,
                t: Throwable
            ) {
                Log.e("onFailure: ", t.message.toString(), )
            }

        })


    }
}