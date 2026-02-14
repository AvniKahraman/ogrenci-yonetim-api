package com.example.ogrenci_api.controller;

import com.example.ogrenci_api.model.Ogrenci;
import com.example.ogrenci_api.service.OgrenciService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ogrenciler")
public class OgrenciController {

    @Autowired
    private OgrenciService ogrenciService;

    // Tüm öğrencileri getir
    @GetMapping
    public List<Ogrenci> tumOgrenciler() {
        return ogrenciService.tumOgrencileriGetir();
    }

    // ID'ye göre öğrenci getir
    @GetMapping("/{id}")
    public ResponseEntity<Ogrenci> ogrenciGetir(@PathVariable Long id) {
        Ogrenci ogrenci = ogrenciService.ogrenciGetir(id);
        if (ogrenci == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ogrenci);
    }

    // Yeni öğrenci ekle
    @PostMapping
    public ResponseEntity<Ogrenci> ogrenciEkle(@RequestBody Ogrenci ogrenci) {
        try {
            Ogrenci yeni = ogrenciService.ogrenciEkle(ogrenci);
            return ResponseEntity.status(HttpStatus.CREATED).body(yeni);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Öğrenci güncelle
    @PutMapping("/{id}")
    public ResponseEntity<Ogrenci> ogrenciGuncelle(@PathVariable Long id, @RequestBody Ogrenci ogrenci) {
        try {
            Ogrenci guncellenmis = ogrenciService.ogrenciGuncelle(id, ogrenci);
            return ResponseEntity.ok(guncellenmis);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Öğrenci sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> ogrenciSil(@PathVariable Long id) {
        try {
            ogrenciService.ogrenciSil(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Bölüme göre filtrele
    @GetMapping("/bolum/{bolum}")
    public List<Ogrenci> bolumOgrencileri(@PathVariable String bolum) {
        return ogrenciService.bolumOgrencileri(bolum);
    }
}