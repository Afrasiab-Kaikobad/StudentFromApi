package com.example.studentfromapi.apisupport

import retrofit2.Call
import retrofit2.http.GET

interface StudentService {
    @GET("api/students")
    fun getStudents(): Call<List<Student>>
}