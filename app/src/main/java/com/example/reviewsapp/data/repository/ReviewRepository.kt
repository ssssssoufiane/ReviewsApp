package com.example.reviewsapp.data.repository

import android.util.Log
import com.example.reviewsapp.data.model.Review
import com.example.reviewsapp.data.remote.RetrofitInstance
import retrofit2.HttpException
import java.io.IOException

class ReviewRepository {
    private val api = RetrofitInstance.api

    suspend fun getReviews(): List<Review> {
        return try {
            api.getReviews()
        } catch (e: HttpException) {
            Log.e("ReviewRepo", e.toString())
            emptyList()
        } catch (e: IOException) {
            Log.e("ReviewRepo", e.toString())
            emptyList()
        }
    }

    suspend fun getReviewById(id: Int): Review? {
        return try {
            api.getReviewById(id)
        } catch (e: HttpException) {
            null
        } catch (e: IOException) {
            null
        }
    }

    suspend fun addReview(review: Review): Review? {
        return try {
            api.addReview(review)
        } catch (e: HttpException) {
            Log.e("ReviewRepo", e.toString())
            null
        } catch (e: IOException) {
            null
        }
    }

    suspend fun updateReview(id: Int, review: Review): Boolean {
        return try {
            api.updateReview(id, review)
            true
        } catch (e: HttpException) {
            Log.e("ReviewRepo", e.toString())
            false
        } catch (e: IOException) {
            false
        }
    }

    suspend fun deleteReview(id: Int): Boolean {
        return try {
            api.deleteReview(id)
            true
        } catch (e: HttpException) {
            false
        } catch (e: IOException) {
            false
        }
    }
}