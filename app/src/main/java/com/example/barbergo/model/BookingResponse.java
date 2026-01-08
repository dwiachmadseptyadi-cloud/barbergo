package com.example.barbergo.model;

import com.google.gson.annotations.SerializedName;

public class BookingResponse {

    @SerializedName("success")
    public boolean success;

    @SerializedName("message")
    public String message;

    // Anda bisa menambahkan field lain jika API mengembalikannya,
    // misalnya data booking yang baru dibuat
}