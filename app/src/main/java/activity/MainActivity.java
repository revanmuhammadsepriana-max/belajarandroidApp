package activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.belajarandroid.R;

import java.util.ArrayList;

import database.DBHelper;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnTambah;
    DBHelper db;

    ArrayList<String> data = new ArrayList<>();
    ArrayList<Integer> idList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnTambah = findViewById(R.id.btnTambah);
        db = new DBHelper(this);

        tampilData();

        // Tambah data
        btnTambah.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddActivity.class))
        );

        // Tekan lama item = Edit / Hapus
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            int dataId = idList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Pilih Aksi")
                    .setItems(new String[]{"Edit", "Hapus"}, (dialog, which) -> {
                        if (which == 0) {
                            // Edit
                            Intent i = new Intent(this, EditActivity.class);
                            i.putExtra("id", dataId);
                            startActivity(i);
                        } else {
                            // Hapus
                            db.deleteAbsensi(dataId);
                            tampilData();
                        }
                    })
                    .show();
            return true;
        });
    }

    private void tampilData() {
        data.clear();
        idList.clear();

        Cursor cursor = db.getAllAbsensi();

        if (cursor != null) {
            int no = 1; // NOMOR URUT

            while (cursor.moveToNext()) {
                idList.add(cursor.getInt(0)); // id

                data.add(
                        no + ". " +                    // NOMOR
                                cursor.getString(1) + " | " +  // nama
                                cursor.getString(2) + " | " +  // nim
                                cursor.getString(3) + " | " +  // tanggal
                                cursor.getString(4)            // status
                );

                no++;
            }
            cursor.close();
        }
        listView.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                data
        ));
    }

    @Override
    protected void onResume() {
        super.onResume();
        tampilData();
    }
}
