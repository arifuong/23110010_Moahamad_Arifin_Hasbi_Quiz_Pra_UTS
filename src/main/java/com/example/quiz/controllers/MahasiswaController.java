package com.example.quiz.controllers;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.example.quiz.models.Mahasiswa;

import com.example.quiz.services.MahasiswaService;


@RestController
@RequestMapping("mahasiswa")
public class MahasiswaController {
  private final MahasiswaService mahasiswaService;

  public MahasiswaController(MahasiswaService mahasiswaService) {
    this.mahasiswaService = mahasiswaService;
  }

 // running di http://localhost:8110/mahasiswa
  // kerjakan bagian service dan controller
  // model jangan dirubah
  // kerjakan tanpa menggunakan AI
  // hargai kemampuan diri sendiri dan junjung tinggi kejujuran
  // nilai bukan hasil yang utama. 
  // selamat mengerjakan

  // @GetMapping()
  // 1. tampilkan semua data mahasiswa
@GetMapping()
  public Map<String, Mahasiswa> getAllMahasiswa() {
    return mahasiswaService.getAllMahasiswa();
  }
  // @GetMapping("/{nim}")
  // 2. tampilkan data mahasiswa berdasarkan nim
   @GetMapping("/{nim}")
  public Mahasiswa getMahasiswaByNim(@PathVariable String nim) {
    return mahasiswaService.getMahasiswaByNim(nim);
  } 

  // @PostMapping()
  // 3. tambahkan data mahasiswa
  
  @PostMapping()
  public Mahasiswa createMahasiswa(@RequestBody Mahasiswa mahasiswa) {
    return mahasiswaService.create(mahasiswa);
  }   

  // @PutMapping("/{nim}")
  // 4. update data mahasiswa
  @PutMapping("/{nim}")
  public Mahasiswa updateMahasiswa(@PathVariable String nim, @RequestBody Mahasiswa mahasiswa) {
    return mahasiswaService.update(nim, mahasiswa);
  }

  // @DeleteMapping("/{nim}")
  // 5. hapus data mahasiswa
  @DeleteMapping("/{nim}")
  public boolean deleteMahasiswa(@PathVariable String nim) {
    return mahasiswaService.delete(nim);
  } 
}


