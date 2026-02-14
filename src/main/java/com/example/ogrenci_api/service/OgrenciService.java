package com.example.ogrenci_api.service;

import com.example.ogrenci_api.model.Ogrenci;
import com.example.ogrenci_api.repository.OgrenciRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class OgrenciService {
    @Autowired
    private OgrenciRepository ogrenciRepository;

    public List<Ogrenci> findAll() {
        return ogrenciRepository.findAll();
    }

    //ıdyye göre
    public Ogrenci ogrenciGetir(Long id) {
        Optional<Ogrenci> ogrenci = ogrenciRepository.findById(id);
        return ogrenci.orElse(null);
    }

    public Ogrenci ogrenciEkle(Ogrenci ogrenci) {
        // Email kontrolü
        if (ogrenci.getEmail() == null || ogrenci.getEmail().isEmpty()) {
            throw new RuntimeException("Email boş olamaz!");
        }

        // Email daha önce var mı?
        Ogrenci mevcutOgrenci = ogrenciRepository.findByEmail(ogrenci.getEmail());
        if (mevcutOgrenci != null) {
            throw new RuntimeException("Bu email zaten kayıtlı!");
        }

        return ogrenciRepository.save(ogrenci);
    }

    //Ogreci güncelle
    public Ogrenci ogrenciGuncelle(Long id, Ogrenci yeniOgrenci) {
        Ogrenci mevcutOgrenci = ogrenciGetir(id);

        if (mevcutOgrenci == null) {
            throw new RuntimeException("Öğrenci bulunamadı!");
        }

        mevcutOgrenci.setAd(yeniOgrenci.getAd());
        mevcutOgrenci.setSoyad(yeniOgrenci.getSoyad());
        mevcutOgrenci.setYas(yeniOgrenci.getYas());
        mevcutOgrenci.setBolum(yeniOgrenci.getBolum());
        mevcutOgrenci.setEmail(yeniOgrenci.getEmail());

        return ogrenciRepository.save(mevcutOgrenci);
    }


    // ogrenci sil
    public void ogrenciSil(Long id ){
        if (!ogrenciRepository.existsById(id)) {
            throw new RuntimeException("Öğrencii Bulunamadı");

        }
        ogrenciRepository.deleteById(id);
    }



    public List<Ogrenci> bolumOgrencileri ( String bolum){
        return ogrenciRepository.findByBolum(bolum);
    }


    public List<Ogrenci> tumOgrencileriGetir() {
        return ogrenciRepository.findAll();
    }





















}