package activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajarandroid.R;

import database.DBHelper;

public class AddActivity extends AppCompatActivity {

    EditText etNama, etNim, etTanggal, etStatus;
    Button btnSimpan;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        etNama = findViewById(R.id.etNama);
        etNim = findViewById(R.id.etNim);
        etTanggal = findViewById(R.id.etTanggal);
        etStatus = findViewById(R.id.etStatus);
        btnSimpan = findViewById(R.id.btnSimpan);

        db = new DBHelper(this);

        btnSimpan.setOnClickListener(v -> {
            db.insertAbsensi(
                    etNama.getText().toString(),
                    etNim.getText().toString(),
                    etTanggal.getText().toString(),
                    etStatus.getText().toString()
            );
            finish();
        });
    }
}
