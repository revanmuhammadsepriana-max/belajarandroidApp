package activity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajarandroid.R;

import database.DBHelper;

public class EditActivity extends AppCompatActivity {

    EditText etNama, etNim, etTanggal, etStatus;
    Button btnUpdate;
    DBHelper db;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        etNama = findViewById(R.id.etNama);
        etNim = findViewById(R.id.etNim);
        etTanggal = findViewById(R.id.etTanggal);
        etStatus = findViewById(R.id.etStatus);
        btnUpdate = findViewById(R.id.btnUpdate);

        db = new DBHelper(this);
        id = getIntent().getIntExtra("id", -1);

        Cursor c = db.getReadableDatabase()
                .rawQuery("SELECT * FROM absensi WHERE id=?", new String[]{String.valueOf(id)});

        if (c.moveToFirst()) {
            etNama.setText(c.getString(1));
            etNim.setText(c.getString(2));
            etTanggal.setText(c.getString(3));
            etStatus.setText(c.getString(4));
        }
        c.close();

        btnUpdate.setOnClickListener(v -> {
            db.updateAbsensi(
                    id,
                    etNama.getText().toString(),
                    etNim.getText().toString(),
                    etTanggal.getText().toString(),
                    etStatus.getText().toString()
            );
            finish();
        });
    }
}
