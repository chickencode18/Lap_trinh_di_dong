// app/src/main/java/com/example/th1/smarttasks/network/Api.kt
package com.example.th1.smarttasks.network

import com.google.gson.JsonElement
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

private const val BASE = "https://amock.io/api/researchUTH/"

interface SmartTasksApi {
    @GET("tasks")
    suspend fun getTasksRaw(): Response<JsonElement>      // ⬅️ đổi kiểu trả về

    @GET("task/{id}")
    suspend fun getTaskRaw(@Path("id") id: String): Response<JsonElement>  // ⬅️ đổi kiểu

    @DELETE("task/{id}")
    suspend fun deleteTask(@Path("id") id: String): Response<Unit>
}

object ApiFactory {
    val api: SmartTasksApi by lazy {
        val log = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        val client = OkHttpClient.Builder().addInterceptor(log).build()
        Retrofit.Builder()
            .baseUrl(BASE)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SmartTasksApi::class.java)
    }
}
