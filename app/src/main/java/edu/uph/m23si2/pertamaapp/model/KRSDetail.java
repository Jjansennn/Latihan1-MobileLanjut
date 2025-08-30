package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KRSDetail extends RealmObject {
    @PrimaryKey
    private int krsDetailID;
    private String status;
    private String nilai;

    private KRS krs;

    private KelasMatakuliah kelasMatakuliah;

    public KRSDetail(){}

    public KRSDetail(int krsDetailID, String status, String nilai, KRS krs, KelasMatakuliah kelasMatakuliah) {
        this.krsDetailID = krsDetailID;
        this.status = status;
        this.nilai = nilai;
        this.krs = krs;
        this.kelasMatakuliah = kelasMatakuliah;
    }

    public int getKrsDetailID() {
        return krsDetailID;
    }

    public void setKrsDetailID(int krsDetailID) {
        this.krsDetailID = krsDetailID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNilai() {
        return nilai;
    }

    public void setNilai(String nilai) {
        this.nilai = nilai;
    }

    public KRS getKrs() {
        return krs;
    }

    public void setKrs(KRS krs) {
        this.krs = krs;
    }

    public KelasMatakuliah getKelasMatakuliah() {
        return kelasMatakuliah;
    }

    public void setKelasMatakuliah(KelasMatakuliah kelasMatakuliah) {
        this.kelasMatakuliah = kelasMatakuliah;
    }
}
