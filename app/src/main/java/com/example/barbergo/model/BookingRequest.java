package com.example.barbergo.model;

import java.util.List;

public class BookingRequest {
    public String nama;
    public int barber_id;
    public String tanggal;
    public String waktu;
    public List<LayananItem> layanan;
}
