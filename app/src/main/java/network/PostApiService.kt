package com.example.lab09.network

import retrofit2.http.GET
import retrofit2.http.Path
import com.example.lab09.model.PostModel

interface PostApiService {
    @GET("posts")
    suspend fun getUserPosts(): List<PostModel>

    @GET("posts/{id}")
    suspend fun getUserPostById(@Path("id") id: Int): PostModel
}
