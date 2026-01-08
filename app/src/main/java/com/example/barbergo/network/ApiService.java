package com.example.barbergo.network;

//import com.example.barbergo.model.BookingResponse;
import com.example.barbergo.model.BookingRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("booking")
    Call<BookingRequest> createBooking(@Body BookingRequest request);
}
