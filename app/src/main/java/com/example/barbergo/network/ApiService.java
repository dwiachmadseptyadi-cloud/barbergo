package com.example.barbergo.network;

import com.example.barbergo.model.BookingRequest;
import com.example.barbergo.model.BookingResponse; // Uncomment ini

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("booking")
    Call<BookingResponse> createBooking(@Body BookingRequest request); // Ubah ke BookingResponse
}