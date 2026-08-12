package com.nic.mparivahan.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Created by u105 on 8/9/16.
 */
public class DBHelper extends SQLiteOpenHelper {
    public static final String TABLE_SAMPLE = "MSS";
    public static final String DATA_TABLE_SAMPLE = "MSS_DATA";
    public static final String KEY_ID = "id";
    public static final String KEY_TYPE = "key_type";
    public static final String KEY_DETAIL = "key_details";
    public static final String KEY_ARABIC = "key_arabic";
    public static final String KEY_IMAGE_URI = "key_image_uri";
    public static final String KEY_VIDEO_URI = "key_video_uri";
    public static final String KEY_AUDIO_URI = "key_audio_uri";
    public static final String KEY_LAT = "key_lat";
    public static final String KEY_LONG = "key_long";
    public static final String KEY_IDENTITY = "key_identity";
    public static final String KEY_SENDER_NAME = "key_sender_name";
    public static final String KEY_SENDER_MOBILE_NUMBER = "key_sender_mobile_number";
    public static final String KEY_COMMENT = "key_comment";
    public static final String KEY_ADDRESS = "key_address";
    public static final String KEY_TOKEN = "key_token";
    public static final String KEY_SURVEY_MODE = "key_survey_mode";
    public static final String KEY_TIMESTAMP = "key_timestamp";
    public static final String KEY_SENDER_ADDRESS = "key_sender_address";
    public static final String KEY_STATUS = "key_status";
    private static final String TAG = "DB";
    private static final String CITIZEN_OFFENCE_LIST_TABLE = "CITIZEN_OFFENCE_LIST_TABLE";
    private static final String OFFENCE_ID = "OFFENCE_ID";
    private static final String OFFENCE_NAME = "OFFENCE_NAME";
    private static final String ID = "ID";


    static SQLiteDatabase database;



    public DBHelper(Context context) {
        super(context, "mss.db", null, 1);
     //   Log.i("DataBase Created", "xxxxxxxx");
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

      //  db.execSQL(SAMPLE_TABLE_QUERY);
        //db.execSQL(DATA_TABLE_QUERY);
       // db.execSQL(CITIZEN_OFFENCE_LIST_QUERY);


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }



}
