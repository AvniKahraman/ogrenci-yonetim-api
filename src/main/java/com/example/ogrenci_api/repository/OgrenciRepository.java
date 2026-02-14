package com.example.ogrenci_api.repository;

import com.example.ogrenci_api.model.Ogrenci;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OgrenciRepository extends JpaRepository<Ogrenci, Long> {

    List<Ogrenci> findByBolum(String bolum);
    Ogrenci findByEmail(String email);
    List<Ogrenci> findByYasBetween(int min, int max);
}