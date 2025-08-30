package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmList;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KRS extends RealmObject {
    @PrimaryKey
    private int krsID;
    private String semester;
    private int tahun;
    private String tanggalBuat;

    private Mahasiswa mahasiswa;

    private RealmList<KRSDetail> details;

    public KRS(){}

    public KRS(int krsID, String semester, int tahun, String tanggalBuat, Mahasiswa mahasiswa) {
        this.krsID = krsID;
        this.semester = semester;
        this.tahun = tahun;
        this.tanggalBuat = tanggalBuat;
        this.mahasiswa = mahasiswa;
        this.details = new RealmList<>();
    }

    public int getKrsID() {
        return krsID;
    }

    public void setKrsID(int krsID) {
        this.krsID = krsID;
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

    public String getTanggalBuat() {
        return tanggalBuat;
    }

    public void setTanggalBuat(String tanggalBuat) {
        this.tanggalBuat = tanggalBuat;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public RealmList<KRSDetail> getDetails() {
        return details;
    }

    public void setDetails(RealmList<KRSDetail> details) {
        this.details = details;
    }
}
