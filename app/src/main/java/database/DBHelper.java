package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "absensi.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE absensi (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nama TEXT," +
                        "nim TEXT," +
                        "tanggal TEXT," +
                        "status TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS absensi");
        onCreate(db);
    }

    // CREATE
    public void insertAbsensi(String nama, String nim, String tanggal, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("nim", nim);
        cv.put("tanggal", tanggal);
        cv.put("status", status);
        db.insert("absensi", null, cv);
    }

    // READ
    public Cursor getAllAbsensi() {
        return getReadableDatabase().rawQuery("SELECT * FROM absensi", null);
    }

    // UPDATE
    public void updateAbsensi(int id, String nama, String nim, String tanggal, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("nim", nim);
        cv.put("tanggal", tanggal);
        cv.put("status", status);
        db.update("absensi", cv, "id=?", new String[]{String.valueOf(id)});
    }

    // DELETE
    public void deleteAbsensi(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("absensi", "id=?", new String[]{String.valueOf(id)});
    }
}
