package anuar.morabet.miaplicacion.data

import retrofit2.http.GET
import retrofit2.http.Query


interface BookApiService {
    @GET("search.json")
    suspend fun getBooks(
        @Query("author") author: String?,
        @Query("title") title: String?,
        @Query("subject") subject: String?
    ): BookResponse
}