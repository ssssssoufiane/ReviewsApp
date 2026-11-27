package com.example.reviewsapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reviewsapp.data.model.Review
import com.example.reviewsapp.data.repository.ReviewRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReviewViewModel(
    private val repository: ReviewRepository
) : ViewModel() {

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    private val _selectedReview = MutableStateFlow<Review?>(null)
    val selectedReview: StateFlow<Review?> = _selectedReview.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadReviews() {
        viewModelScope.launch {
            _isLoading.value = true
            _reviews.value = repository.getReviews()
            _isLoading.value = false
        }
    }

    fun getReviewById(id: Int) {
        viewModelScope.launch {
            _selectedReview.value = repository.getReviewById(id)
        }
    }

    fun selectReview(review: Review) {
        _selectedReview.value = review
    }

    fun clearSelection() {
        _selectedReview.value = null
    }

    fun addReview(review: Review) {
        viewModelScope.launch {
            val created = repository.addReview(review)
            if (created != null) {
                _reviews.value = listOf(created) + _reviews.value
            }
        }
    }

    fun updateReview(review: Review) {
        viewModelScope.launch {
            val success = repository.updateReview(review.id, review)
            if (success) {
                val current = _reviews.value.toMutableList()
                val index = current.indexOfFirst { it.id == review.id }
                if (index >= 0) {
                    current[index] = review
                } else {
                    current.add(0, review)
                }
                _reviews.value = current
            }
        }
    }

    fun deleteReview(id: Int) {
        viewModelScope.launch {
            val deleted = repository.deleteReview(id)
            if (deleted) {
                _reviews.value = _reviews.value.filter { it.id != id }
                if (_selectedReview.value?.id == id) {
                    _selectedReview.value = null
                }
            }
        }
    }
}