package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KelasMatakuliah extends RealmObject {
    @PrimaryKey
    private int kelasID;
    private String kodeKelas;
    private String dosen;
    private String ruangan;
    private int kapasitas;
    private String semester;
    private int tahun;

    private Matakuliah matakuliah;

    public KelasMatakuliah(){}

    public KelasMatakuliah(int kelasID, String kodeKelas, String dosen, String ruangan,
                           int kapasitas, String semester, int tahun, Matakuliah matakuliah) {
        this.kelasID = kelasID;
        this.kodeKelas = kodeKelas;
        this.dosen = dosen;
        this.ruangan = ruangan;
        this.kapasitas = kapasitas;
        this.semester = semester;
        this.tahun = tahun;
        this.matakuliah = matakuliah;
    }

    public int getKelasID() {
        return kelasID;
    }

    public void setKelasID(int kelasID) {
        this.kelasID = kelasID;
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public void setKodeKelas(String kodeKelas) {
        this.kodeKelas = kodeKelas;
    }

    public String getDosen() {
        return dosen;
    }

    public void setDosen(String dosen) {
        this.dosen = dosen;
    }

    public String getRuangan() {
        return ruangan;
    }

    public void setRuangan(String ruangan) {
        this.ruangan = ruangan;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getTahun() {
        return tahun;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    public Matakuliah getMatakuliah() {
        return matakuliah;
    }

    public void setMatakuliah(Matakuliah matakuliah) {
        this.matakuliah = matakuliah;
    }
}
