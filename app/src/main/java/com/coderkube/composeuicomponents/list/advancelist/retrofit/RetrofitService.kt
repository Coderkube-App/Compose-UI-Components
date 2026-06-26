package com.coderkube.composeuicomponents.list.advancelist.retrofit

import com.coderkube.composeuicomponents.list.advancelist.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RetrofitService {
    @GET("popular")
    suspend fun getMovieList(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int
    ): MovieResponse
}