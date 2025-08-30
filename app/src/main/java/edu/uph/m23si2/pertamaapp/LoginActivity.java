package edu.uph.m23si2.pertamaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.uph.m23si2.pertamaapp.model.KRS;
import edu.uph.m23si2.pertamaapp.model.KRSDetail;
import edu.uph.m23si2.pertamaapp.model.KelasMatakuliah;
import edu.uph.m23si2.pertamaapp.model.Mahasiswa;
import edu.uph.m23si2.pertamaapp.model.Matakuliah;
import edu.uph.m23si2.pertamaapp.model.Prodi;
import io.realm.Realm;
import io.realm.RealmConfiguration;

public class LoginActivity extends AppCompatActivity {
    Button btnLogin;
    EditText edtNama, edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Realm.init(this);
        RealmConfiguration config = new RealmConfiguration.Builder()
                .name("default.realm")
                .schemaVersion(1)
                .allowWritesOnUiThread(true) // sementara aktifkan untuk demo
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);
        initData();
        btnLogin = findViewById(R.id.btnLogin);
        edtNama = findViewById(R.id.edtNama);
        edtPassword = findViewById(R.id.edtPassword);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toDashboard();
            }
        });
    }

    public void initData() { // menambahkan prodi dan matakuliah
        Realm realm = Realm.getDefaultInstance();
        realm.executeTransaction(r -> {
            if (r.where(Prodi.class).equalTo("prodiID", 0).findFirst() == null) {
                Prodi prodiSI = r.createObject(Prodi.class, 0);
                prodiSI.setFakultas("Fakultas Teknologi Informasi");
                prodiSI.setNama("Sistem Informasi");

                Matakuliah matMobile = r.createObject(Matakuliah.class, 0);
                matMobile.setNama("Pemrograman Mobile Lanjut");
                matMobile.setSks(3);
                matMobile.setProdi(prodiSI);

                Matakuliah matPBO = r.createObject(Matakuliah.class, 1);
                matPBO.setNama("Pemrograman Berorientasi Objek");
                matPBO.setSks(3);
                matPBO.setProdi(prodiSI);

                Matakuliah matBasisData = r.createObject(Matakuliah.class, 2);
                matBasisData.setNama("Sistem Basis Data");
                matBasisData.setSks(2);
                matBasisData.setProdi(prodiSI);

                Mahasiswa mhs1 = r.createObject(Mahasiswa.class, 1001);
                mhs1.setNama("Jansen");
                mhs1.setJenisKelamin("Laki-laki");
                mhs1.setEmail("jansen@student.uph.edu");
                mhs1.setHobi("Membaca");
                mhs1.setProdi("Sistem Informasi");

                Mahasiswa mhs2 = r.createObject(Mahasiswa.class, 1002);
                mhs2.setNama("Budi");
                mhs2.setJenisKelamin("Laki-Laki");
                mhs2.setEmail("budi@student.uph.edu");
                mhs2.setHobi("Coding");
                mhs2.setProdi("Sistem Informasi");

                KelasMatakuliah kelasMobile = r.createObject(KelasMatakuliah.class, 2001);
                kelasMobile.setKodeKelas("23S2");
                kelasMobile.setDosen("Bapak Ade");
                kelasMobile.setRuangan("Ruang AD101");
                kelasMobile.setKapasitas(30);
                kelasMobile.setSemester("Ganjil");
                kelasMobile.setTahun(2025);
                kelasMobile.setMatakuliah(matMobile);

                KelasMatakuliah kelasPBO = r.createObject(KelasMatakuliah.class, 2002);
                kelasPBO.setKodeKelas("23S2");
                kelasPBO.setDosen("Bapak Des");
                kelasPBO.setRuangan("Ruang AD106");
                kelasPBO.setKapasitas(40);
                kelasPBO.setSemester("Ganjil");
                kelasPBO.setTahun(2025);
                kelasPBO.setMatakuliah(matPBO);

                KRS krsJansen = r.createObject(KRS.class, 3001);
                krsJansen.setSemester("Ganjil");
                krsJansen.setTahun(2025);
                krsJansen.setTanggalBuat("2025-08-30");
                krsJansen.setMahasiswa(mhs1);

                KRS krsBudi = r.createObject(KRS.class, 3002);
                krsBudi.setSemester("Ganjil");
                krsBudi.setTahun(2025);
                krsBudi.setTanggalBuat("2025-08-30");
                krsBudi.setMahasiswa(mhs2);

                KRSDetail detailJansen1 = r.createObject(KRSDetail.class, 4001);
                detailJansen1.setStatus("Diambil");
                detailJansen1.setNilai("-");
                detailJansen1.setKrs(krsJansen);
                detailJansen1.setKelasMatakuliah(kelasMobile);

                KRSDetail detailJansen2 = r.createObject(KRSDetail.class, 4002);
                detailJansen2.setStatus("Diambil");
                detailJansen2.setNilai("-");
                detailJansen2.setKrs(krsJansen);
                detailJansen2.setKelasMatakuliah(kelasPBO);

                KRSDetail detailBudi1 = r.createObject(KRSDetail.class, 4003);
                detailBudi1.setStatus("Diambil");
                detailBudi1.setNilai("-");
                detailBudi1.setKrs(krsBudi);
                detailBudi1.setKelasMatakuliah(kelasMobile);
            }
        });
        Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show();
    }
    public void toProfil(){
        Intent intent = new Intent(this,ProfilActivity.class);
        intent.putExtra("nama",edtNama.getText().toString());
        startActivity(intent);
    }
    public void toDashboard(){
        Intent intent = new Intent(this,DashboardActivity.class);
        startActivity(intent);
    }
}