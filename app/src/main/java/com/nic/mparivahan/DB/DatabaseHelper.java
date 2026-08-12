package com.nic.mparivahan.DB;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.nic.mparivahan.APIConstant;
import com.nic.mparivahan.APIController;
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils;
import com.nic.mparivahan.Dl.Model.DLDocument;
import com.nic.mparivahan.Dl.Model.Dldetobj;
import com.nic.mparivahan.Dl.Model.DldetobjX;
import com.nic.mparivahan.RC.Model.Document;
import com.nic.mparivahan.RC.Model.NrvDetails;
import com.nic.mparivahan.RC.Model.RecentSearch;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;


public class DatabaseHelper extends SQLiteOpenHelper
    {

        private static final int VALIDATE_DAYS = 30;
       private static final int DATABASE_VERSION = 31;
    private static DatabaseHelper dbHelper = null;
    private static SQLiteDatabase db = null;
    private static final String RC_DETAILS_TABLE = "RC_DETAILS_TABLE";
    private static final String ID = "ID";
    private static final String RC_ID = "RC_ID";
    private static final String OFFENCE_ID = "OFFENCE_ID";
    private static final String RC_DETAILS = "RC_DETAILS";
    private static final String RC_STATUS = "RC_STATUS"; // 0 =>,updated-1
    private static final String RC_DOC_ID = "RC_DOC_Id"; // 0 => MyRC, 1 => Shared, 2 => Received

    private static final String DL_DETAILS_TABLE = "DL_DETAILS_TABLE";
    private static final String DL_ID = "DL_ID";
    private static final String DL_DETAILS = "DL_DETAILS";
    private static final String DL_DOC_ID = "DL_DOC_Id"; // 0 => MyRC, 1 => Shared, 2 => Received
        private static final String DL_DOB = "DL_DOB"; // 0 => MyRC, 1 => Shared, 2 => Received
        private static final String RECENT_SEARCH_TABLE = "RECENT_SEARCH_TABLE";
    private static final String RECENT_SEARCH_USER_NAME = "RECENT_SEARCH_USER_NAME";
    private static final String RECENT_SEARCH_NUMBER = "RECENT_SEARCH_NUMBER";
    private static final String RECENT_SEARCH_TYPE = "RECENT_SEARCH_TYPE";
    private static final String RECENT_SEARCH_TIME_STAMP = "RECENT_SEARCH_TIME_STAMP";
    private static final String RECENT_SEARCH_IMAGE = "RECENT_SEARCH_IMAGE";
    private Context context;
    public DatabaseHelper(Context context)
    {
        super(context, APIController.getInstance().MParivahanDB(),null, DATABASE_VERSION);
        this.context = context;
        dbHelper = this;
    }

    @Override
    public void onCreate(SQLiteDatabase database)
    {
        database.execSQL(APIConstant.getInstance().rcTable());
        database.execSQL(APIConstant.getInstance().dlTable());
        database.execSQL(APIConstant.getInstance().rcShareTable());
        database.execSQL(APIConstant.getInstance().recentSearchTable());
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion)
    {
        database.execSQL(APIConstant.getInstance().dropDlTable());
        database.execSQL(APIConstant.getInstance().rcDropShareTable());
        database.execSQL(APIConstant.getInstance().dlDetailsTable());
        database.execSQL(APIConstant.getInstance().rcRecenTable());
        onCreate(database);
    }

    public void deleteCreateDLDetailsTable()
    {
        SQLiteDatabase database = null;
        try
        {
            database = this.getWritableDatabase();
            database.execSQL(APIConstant.getInstance().dlDetailsTable());
            database.execSQL(APIConstant.getInstance().dlTable());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            database.close();
        }
    }


    public void deleteCreateDocTable()
    {
        SQLiteDatabase database = null;
        try
        {
            database = this.getWritableDatabase();
            database.execSQL(APIConstant.getInstance().dropDlTable());
            database.execSQL(APIConstant.getInstance().rcDropShareTable());
            database.execSQL(APIConstant.getInstance().dlDetailsTable());
            database.execSQL(APIConstant.getInstance().rcRecenTable());
            database.execSQL(APIConstant.getInstance().rcTable());
            database.execSQL(APIConstant.getInstance().dlTable());
            database.execSQL(APIConstant.getInstance().rcShareTable());
            database.execSQL(APIConstant.getInstance().recentSearchTable());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            database.close();
        }
    }

        public void deleteCreateDocRCTable()
        {
            SQLiteDatabase database = null;
            try
            {
                database = this.getWritableDatabase();
                database.execSQL(APIConstant.getInstance().dropDlTable());
                database.execSQL(APIConstant.getInstance().rcTable());
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            finally
            {
                database.close();
            }
        }

        // will return a singleton object of this class will as well open the connection for convinient
    public static DatabaseHelper getInstance(Context context)
    {
        if (dbHelper == null)
        {
            dbHelper = new DatabaseHelper(context);
            openConnecion();
        }
        return dbHelper;
    }

    private static void openConnecion()
    {
        if (db == null)
        {
            db = dbHelper.getWritableDatabase();
        }
    }
    public long saveRCDetails(String rcID,String doc_ID, NrvDetails details, int status)
    {
        SQLiteDatabase db = null;
        long count = -1;
        try {
            db = this.getWritableDatabase();
            Gson gson = new Gson();
            ContentValues values = new ContentValues();
            values.put(RC_ID, rcID);
            values.put(RC_DOC_ID, doc_ID);
            if (details != null)
            {
                values.put(RC_DETAILS, gson.toJson(details).getBytes());
            }
            values.put(RC_STATUS, status);
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
                String query = APIConstant.getInstance().rcQuery()+ RC_ID + " =" + "'" + rcID + "'";
                cursor = db.rawQuery(query, null);
                if (cursor != null)
                {
                    if (cursor.getCount() > 0)
                    {
                        count = db.update(RC_DETAILS_TABLE, values, RC_ID + "=?", new String[]{String.valueOf(rcID)});
                        return count;
                    } else
                    {
                        count = db.insert(RC_DETAILS_TABLE, null, values);
                        //Log.v("RC_SAVE_STATUS", "Count : " + count);
                        return count;
                    }
                }
                else
                {
                    count = db.insert(RC_DETAILS_TABLE, null, values);
                    return count;
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            return count;
        } catch (SQLiteConstraintException e) {
            e.printStackTrace();
            return count;
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return count;
        } finally {
            if (db != null) {
                db.close();
            }
        }
    }


        // get the Rc Details -->
        public NrvDetails getRCDetails(String rcID) {
            NrvDetails  details = null;
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
                Gson gson = new Gson();
                cursor = db.query(RC_DETAILS_TABLE, new String[]{RC_ID, RC_DETAILS},
                        RC_ID + "=?", new String[]{String.valueOf(rcID)}, null, null, null, null);
                if (cursor != null)
                    cursor.moveToFirst();
             //   details = new NrvDetails();
                byte[] blob = cursor.getBlob(1);
                if (blob != null)
                {
                    String json = new String(blob);
                    details = gson.fromJson(json, new TypeToken<NrvDetails>() {
                    }.getType());

                }
                return details;
            }
            catch (CursorIndexOutOfBoundsException e)
            {
                e.printStackTrace();
                return null;
            }
            catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }

        //get Doc_id by RC -- >
        public String  getDocIdByRc(String rcID) {
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();

                cursor = db.query(RC_DETAILS_TABLE, new String[]{RC_ID, RC_DOC_ID},
                        RC_ID + "=?", new String[]{rcID.trim()}, null, null, null, null);
                if (cursor != null)
                {
                    if(cursor.getCount()>0)
                    {
                        cursor.moveToFirst();
                        String doc_id = cursor.getString(1);
                        return doc_id;
                    }
                    else
                    {
                        return "0";
                    }
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
            return "0";

        }


        public String getDocIdByDL(String rcID)
        {
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try {

                db = this.getReadableDatabase();
                cursor = db.query(DL_DETAILS_TABLE, new String[]{DL_ID,DL_DOC_ID},
                        DL_ID + "=?", new String[]{String.valueOf(rcID)}, null, null, null, null);
                if (cursor != null)
                {
                    if(cursor.getCount()>0)
                    {
                        cursor.moveToFirst();
                        String doc_id = cursor.getString(1);

                        if(doc_id!=null)
                        {
                            return doc_id;

                        }
                        else
                        {
                            return "0";

                        }

                    }
                    else
                    {
                        return "0";

                    }
                }
                else
                {
                    return "0";

                }


            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }



//delet the My Rc--
        public void deleteRCDetails(String id) {
            SQLiteDatabase db = null;
            try {
                db = this.getWritableDatabase();
                db.delete(RC_DETAILS_TABLE, RC_ID + " = ?", new String[]{id});
                db.close();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }


        // delet recent number --->

        public void deletRecentSearch(String id) {
     //   Log.e("DLNumber-->delet ",id);
            SQLiteDatabase db = null;
            try {
                db = this.getWritableDatabase();
                db.delete(RECENT_SEARCH_TABLE, RECENT_SEARCH_NUMBER + " = ?", new String[]{id});
                db.close();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }



// total count of RC -- >

        public int getRCCount() {
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
               // final String query = "select " + RC_ID + " from " + RC_DETAILS_TABLE;
                int count = db.rawQuery(APIConstant.getInstance().rcId(), null).getCount();
                return count;
            } catch (Exception e)
            {
                e.printStackTrace();
            }
            finally
            {
                if (cursor != null && !cursor.isClosed())
                {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
            return 0;
        }


// for rc DashBoard --
        public ArrayList<NrvDetails> getRCDetailsList()
        {
            SQLiteDatabase db = null;
            ArrayList<NrvDetails> detailsList = null;
            NrvDetails details = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
              //  final String query = "select " + RC_ID + ", " + RC_DETAILS + " from " + RC_DETAILS_TABLE;
                cursor = db.rawQuery(APIConstant.getInstance().getRCList(),null);
                if (cursor != null) {
                    Gson gson = new Gson();
                    detailsList = new ArrayList<NrvDetails>();
                    if (cursor.moveToFirst()) {
                        do
                            {
                            byte[] blob = cursor.getBlob(1);
                            if (blob != null)
                            {
                                String json = new String(blob);
                                 details = (NrvDetails) gson.fromJson(json, new TypeToken<NrvDetails>() {
                                }.getType());
                                detailsList.add(details);
                            }

                        } while (cursor.moveToNext());
                    }
                }
                return detailsList;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }


        public int checkRecentSearchAvailableDetails(String recentSearch) {
            SQLiteDatabase db = null;
            try {
                db = this.getReadableDatabase();
                return db.query(RECENT_SEARCH_TABLE, null,
                        RECENT_SEARCH_NUMBER + "=?", new String[]{String.valueOf(recentSearch)}, null, null, null, null).getCount();

            }
            catch (Exception e)
            {
                e.printStackTrace();
                return 0;
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }

        public ArrayList<RecentSearch> getRecentSearch(String recentSearchType) {
            RecentSearch recentSearch = null;
            ArrayList<RecentSearch> recentSearchList = null;

            try {
                db = this.getReadableDatabase();
                Cursor cursor;
                cursor = db.rawQuery(APIConstant.getInstance().getRecentList()
                        + " = '" + recentSearchType + "' ORDER BY " + ID + " DESC limit 5;", null);

                if (cursor != null && cursor.moveToFirst()) {
                    recentSearchList = new ArrayList<>();
                    do {
                        recentSearch = new RecentSearch();
                        recentSearch.setSearchNumber(cursor.getString(0));
                        recentSearch.setSearchUserName(cursor.getString(1));
                        recentSearch.setDriverImage(cursor.getString(2));
                        /*recentSearch.setContent(cursor.getString(2));
                        recentSearch.setUpdatedAt(cursor.getString(3));*/
                        recentSearchList.add(recentSearch);
                        // Log.v("Addedd data ", cursor.getString(0));
                    } while (cursor.moveToNext());

                }
                return recentSearchList;

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }


            return null;
        }

        public void detel_recent_rc( String id,String type)
        {
            SQLiteDatabase db = null;
            try {
                db = this.getWritableDatabase();
                int result = db.delete(RECENT_SEARCH_TABLE, RECENT_SEARCH_NUMBER + " = ? and "+RECENT_SEARCH_TYPE + " = ?", new String[]{id,type});
                //   Log.e("delect result",result+"");
                db.close();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }

        public void saveRecentSearch(String searchNumber, String userName, String searchType, String searchTimeStamp, String driverImage) {
            //Log.v("STATE_WISE_SERVICE", serviceID);
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(RECENT_SEARCH_NUMBER, searchNumber);
                values.put(RECENT_SEARCH_USER_NAME, userName);
                values.put(RECENT_SEARCH_TYPE, searchType);
                values.put(RECENT_SEARCH_TIME_STAMP, searchTimeStamp);
                values.put(RECENT_SEARCH_IMAGE, driverImage);

                count = db.insert(RECENT_SEARCH_TABLE, null, values);
                // return count;
            } catch (SQLiteConstraintException e) {
                e.printStackTrace();
                // return count;
            } catch (Exception e) {
                Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
                e.printStackTrace();
                //return count;
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }
        public int recentSearchNumber(String recentSearchNumber, String recentSearchTimeStamp,String recent_search_username)
        {
            SQLiteDatabase db = null;
            try
            {
                db = this.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(RECENT_SEARCH_TIME_STAMP, recentSearchTimeStamp);
                values.put(RECENT_SEARCH_USER_NAME, recent_search_username);

                return db.update(RECENT_SEARCH_TABLE, values, RECENT_SEARCH_NUMBER + "=?", new String[]{String.valueOf(recentSearchNumber)});
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            finally
            {
                if (db != null) {
                    db.close();
                }
            }
            return 0;
        }


        public long saveDLDetailsForVirtualDoc(String dlID, DldetobjX details)
        {
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(DL_ID, dlID.trim());
                values.put(DL_DOB,details.getBioObj().getBioDob());
                if (details != null)
                {
                    values.put(DL_DETAILS, gson.toJson(details).getBytes());
                }

                Cursor cursor = null;
                try {
                    db = this.getReadableDatabase();
                    cursor = db.rawQuery(APIConstant.getInstance().dlSelQuery() + " =" + "'" + dlID + "'", null);
                    if (cursor != null) {
                        if (cursor.getCount() > 0)
                        {
                            count = db.update(DL_DETAILS_TABLE, values, DL_ID + "=?", new String[]{String.valueOf(dlID)});
                            return count;
                        }
                        else
                        {
                            count = db.insert(DL_DETAILS_TABLE, null, values);
                            return count;
                        }
                    }
                    else
                    {
                        count = db.insert(DL_DETAILS_TABLE, null, values);
                        return count;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return count;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
            return count;
        }
        public long saveDLDetails(String dlID, DldetobjX details,String doc_id,String dob)
        {
            //Log.v("DB_DL_DETAILS", dlID);
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(DL_ID, dlID.trim());
                values.put(DL_DOC_ID, doc_id.trim());

                if(dob!=null)
                {
                    values.put(DL_DOB, dob.trim());
                }
                if (details != null)
                {
                    values.put(DL_DETAILS, gson.toJson(details).getBytes());
                }

                Cursor cursor = null;
                try {
                    db = this.getReadableDatabase();
                    cursor = db.rawQuery(APIConstant.getInstance().dlDetails() + " =" + "'" + dlID + "'", null);
                    if (cursor != null) {
                        if (cursor.getCount() > 0)
                        {
                            count = db.update(DL_DETAILS_TABLE, values, DL_ID + "=?", new String[]{String.valueOf(dlID)});
                            return count;
                        }
                        else
                        {
                            count = db.insert(DL_DETAILS_TABLE, null, values);
                            return count;
                        }
                    } else {
                        count = db.insert(DL_DETAILS_TABLE, null, values);
                        return count;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }


                //    count = db.insert(DL_DETAILS_TABLE, null, values);
                //Log.v("DL_SAVE_STATUS", "Count : " + count);
                return count;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
            return count;
        }



        public long saveOrUpdateDLDetails(String dlID, DldetobjX details,String doc_id,String dob)
        {
         //   Log.v("DB_DL_DETAILS", dlID+" "+ doc_id+" "+dob);
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(DL_ID, dlID.trim());
                values.put(DL_DOC_ID, doc_id.trim());
                if(dob!=null)
                {
                    values.put(DL_DOB, dob.trim());
                }
                if (details != null)
                {
                    values.put(DL_DETAILS, gson.toJson(details).getBytes());
                }

                Cursor cursor = null;
                try {
                    db = this.getReadableDatabase();
                    cursor = db.rawQuery(APIConstant.getInstance().dlDetTable()+ DL_DOC_ID + " =" + "'" + doc_id + "'", null);
                    if (cursor != null) {
                        if (cursor.getCount() > 0)
                        {
                            count = db.update(DL_DETAILS_TABLE, values, DL_DOC_ID + "=?", new String[]{String.valueOf(doc_id)});
                            return count;
                        }
                        else
                        {
                            count = db.insert(DL_DETAILS_TABLE, null, values);
                          //  Log.v("DL_DETAILS_TABLE", "Count : " + count);
                            return count;
                        }
                    } else {
                        count = db.insert(DL_DETAILS_TABLE, null, values);
                        //Log.v("RC_SAVE_STATUS", "Count : " + count);
                        return count;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }



                return count;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
            return count;
        }


        public long updateDL(String dlID, DldetobjX details)
        {
            //Log.v("DB_DL_DETAILS", dlID);
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(DL_ID, dlID);

                if (details != null)
                {
                    values.put(DL_DETAILS, gson.toJson(details).getBytes());
                }

                Cursor cursor = null;
                try {
                    db = this.getReadableDatabase();
                    cursor = db.rawQuery(APIConstant.getInstance().dlDetTable() + DL_ID + " =" + "'" + dlID + "'", null);
                    if (cursor != null) {
                        if (cursor.getCount() > 0)
                        {
                            count = db.update(DL_DETAILS_TABLE, values, DL_ID + "=?", new String[]{String.valueOf(dlID)});
                            return count;
                        }
                        else
                        {
                            count = db.insert(DL_DETAILS_TABLE, null, values);
                            Log.v("DL_DETAILS_TABLE", "Count : " + count);
                            return count;
                        }
                    } else {
                        count = db.insert(DL_DETAILS_TABLE, null, values);
                        //Log.v("RC_SAVE_STATUS", "Count : " + count);
                        return count;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }


                //    count = db.insert(DL_DETAILS_TABLE, null, values);
                //Log.v("DL_SAVE_STATUS", "Count : " + count);
                return count;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (db != null) {
                    db.close();
                }
            }
            return count;
        }


        public DldetobjX getDLDetails() {
            DldetobjX details = null;
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
                Gson gson = new Gson();

                cursor = db.query(DL_DETAILS_TABLE, new String[]{DL_ID, DL_DETAILS},
                        null, null, null, null, null, null);

              //  Log.e("Count--> ",cursor.getCount()+" ");
                if (cursor.getCount()>0)
                {
               //     Log.e("Count-->inner ",cursor.getCount()+" ");
                    if (cursor.moveToLast())
                    {
                  //      Log.e("Count-->inner1 ",cursor.getCount()+" ");
                        do {
                   //         Log.e("Count-->inner2 ",cursor.getCount()+" ");

                            byte[] blob = cursor.getBlob(1);
                            if (blob != null)
                            {
                       //         Log.e("Count-->3 ",cursor.getCount()+" ");

                                String json = new String(blob);
                                details = gson.fromJson(json, new TypeToken<DldetobjX>() {
                                }.getType());
                                // details.setDlStatus(dlStatus);
                            }
                        }
                        while (cursor.moveToNext());
                    }

                }
                else
                {
                  //  Log.e("Count--> ","null");

                    return null;

                }
                return details;
            } catch (Exception e)
            {
                Log.e("Count-->Exception ","null");
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }


        public NrvDetails get_Rc_details_for_RC_Id(String rc_id) {
            SQLiteDatabase db = null;

            //   RCDetails rcDetails = null;
            NrvDetails  rcDetails = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
                cursor = db.rawQuery(APIConstant.getInstance().rcDetTable() + RC_ID + " =" + "'" + rc_id + "'", null);
                if (cursor != null) {
                    Gson gson = new Gson();
                    if (cursor.moveToFirst())
                    {
                        do {
                            byte[] blob = cursor.getBlob(1);
                            if (blob != null) {
                                String json = new String(blob);

                                //     Log.e("Rc_list_data", json.toString());
                                    rcDetails = (NrvDetails) gson.fromJson(json, new TypeToken<NrvDetails>() {
                                }.getType());

                            }

                        } while (cursor.moveToNext());
                    }
                }
                return rcDetails;
            } catch (Exception e) {
                e.printStackTrace();
                return rcDetails;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }



        public ArrayList<Document> getRcListForHomeAdapter()
        {
            SQLiteDatabase db = null;
            Document document  = null;
            ArrayList<Document> detailsList = null;
            NrvDetails details = null;
            Cursor cursor = null;
            try {
                db = this.getReadableDatabase();
                cursor = db.rawQuery(APIConstant.getInstance().setrcDetTable(), null);
                if (cursor != null)
                {
                    Gson gson = new Gson();
                    detailsList = new ArrayList<Document>();
                    if (cursor.moveToFirst()) {
                        do {
                            String rc_number = cursor.getString(0);
                            byte[] blob = cursor.getBlob(1);
                            if (blob != null)
                            {
                                String json = new String(blob);
                                details = (NrvDetails) gson.fromJson(json, new TypeToken<NrvDetails>() {
                                }.getType());

                            }
                            document = new Document(details,rc_number);
                            detailsList.add(document);
                        } while (cursor.moveToNext());
                    }
                }
                return detailsList;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }


        // FOR CHECKING THE RC is expire or no -->
        public ArrayList<Document> checkRCExpire()
        {
            SQLiteDatabase db = null;
            NrvDetails details = null;
            Cursor cursor = null;
            boolean is_expire = false;
            Document document  = null;
            ArrayList<Document> detailsList = null;
            try
            {
                db = this.getReadableDatabase();
                cursor = db.rawQuery(APIConstant.getInstance().setrcDetTable1(),null);
                if (cursor != null)
                {
                    if(cursor.getCount()>0)
                    {
                        detailsList = new ArrayList<Document>();
                        Gson gson = new Gson();
                        if (cursor.moveToFirst())
                        {
                            do {

                                String rc_number = cursor.getString(0);
                                byte[] blob = cursor.getBlob(1);
                                if (blob != null)
                                {
                                    String json = new String(blob);
                                    details = (NrvDetails) gson.fromJson(json, new TypeToken<NrvDetails>() {
                                    }.getType());

                                    if(checkInsurance(details) || checkMVTax(details) || checkPucc(details))
                                    {
                                        detailsList.add(new Document(details,rc_number));
                                    }
                                }

                            } while (cursor.moveToNext());
                        }
                    }
                    else
                    {
                        return  null;
                    }
                }
                else
                {
                    return null;
                }
                return detailsList;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }

        //check expire date after update -- >
        public ArrayList<Document> checkRCExpireAfterUpdate()
        {
            SQLiteDatabase db = null;
            NrvDetails details = null;
            Cursor cursor = null;
            boolean is_expire = false;
            Document document  = null;
            ArrayList<Document> detailsList = null;
            try
            {
                db = this.getReadableDatabase();
                cursor = db.rawQuery(APIConstant.getInstance().setrcDetTable1(), null);
                if (cursor != null)
                {
                    if(cursor.getCount()>0)
                    {
                        detailsList = new ArrayList<Document>();
                        Gson gson = new Gson();
                        if (cursor.moveToFirst())
                        {
                            do
                                {
                                    String rc_number = cursor.getString(0);
                                byte[] blob = cursor.getBlob(1);
                                if (blob != null)
                                {
                                    String json = new String(blob);
                                    details = (NrvDetails) gson.fromJson(json, new TypeToken<NrvDetails>() {
                                    }.getType());
                                    if(checkInsurance(details) || checkMVTax(details) || checkPucc(details) || checkNPermit(details) || checkPermit(details))
                                    {
                                        detailsList.add(new Document(details,rc_number));
                                    }

                                }
                                } while (cursor.moveToNext());
                        }
                    }
                    else
                    {
                        return  null;
                    }
                }
                else
                {
                    return null;
                }
                return detailsList;
            } catch (Exception e)
            {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }



        //update the Rc -- >
        public int updateRCDetails(String rcID, NrvDetails details)
        {
            SQLiteDatabase db = null;
            try
            {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(RC_DETAILS, gson.toJson(details).getBytes());
                return db.update(RC_DETAILS_TABLE, values, RC_ID + "=?", new String[]{String.valueOf(rcID)});
            }
            catch (Exception e)
            {
                e.printStackTrace();
                return 0;
            }
            finally
            {
                if (db != null)
                {
                    db.close();
                }
            }
        }



        public long UploadRc(String rcID, NrvDetails details, int status)
        {
            //Log.v("DB_RC_DETAILS", rcID);
            SQLiteDatabase db = null;
            long count = -1;
            try {
                db = this.getWritableDatabase();
                Gson gson = new Gson();
                ContentValues values = new ContentValues();
                values.put(RC_ID, rcID);
                if (details != null)
                {
                    values.put(RC_DETAILS, gson.toJson(details).getBytes());
                }
                values.put(RC_STATUS, status);
                Cursor cursor = null;
                try {
                    db = this.getReadableDatabase();

                    cursor = db.rawQuery(APIConstant.getInstance().rcDetail20() + RC_ID + " =" + "'" + rcID + "'", null);
                    if (cursor != null)
                    {
                        if (cursor.getCount() > 0)
                        {
                            count = db.update(RC_DETAILS_TABLE, values, RC_ID + "=?", new String[]{String.valueOf(rcID)});
                            return count;
                        } else
                        {
                            count = db.insert(RC_DETAILS_TABLE, null, values);
                            //Log.v("RC_SAVE_STATUS", "Count : " + count);
                            return count;
                        }
                    } else {
                        count = db.insert(RC_DETAILS_TABLE, null, values);
                        //Log.v("RC_SAVE_STATUS", "Count : " + count);
                        return count;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                //  count = db.insert(RC_DETAILS_TABLE, null, values);
                //Log.v("RC_SAVE_STATUS", "Count : " + count);
                return count;
            } catch (SQLiteConstraintException e) {
                e.printStackTrace();
                return count;
            } catch (Exception e) {
                Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
                e.printStackTrace();
                return count;
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        }


        //get Dl DETAILS lIST -->
        public ArrayList<DLDocument> getDLDetailsList()
        {
            DldetobjX details = null;
            ArrayList<DLDocument> documentDetailsList = null;
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try
            {
                db = this.getReadableDatabase();
                Gson gson = new Gson();

                cursor = db.query(DL_DETAILS_TABLE, new String[]{DL_ID, DL_DETAILS,DL_DOC_ID,DL_DOB},
                        null, null, null, null, null, null);
                if (cursor.getCount()>0)
                {
                    documentDetailsList = new ArrayList<DLDocument>();
                }
                else
                {
                    return null;
                }
                if (cursor.moveToLast())
                {
                    do
                       {
                        String dl_number = cursor.getString(0);
                        byte[] blob = cursor.getBlob(1);
                        String dob = cursor.getString(3);
                        if (blob != null)
                        {
                             String json = new String(blob);
                             details = gson.fromJson(json, new TypeToken<DldetobjX>() {}.getType());
                        }
                        if(dob!=null)
                        {

                        }
                        else
                        {
                            return null;
                        }
                        documentDetailsList.add(new DLDocument(dl_number,details,dob));

                    } while (cursor.moveToNext());
                }


                return documentDetailsList;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }



        public ArrayList<DLDocument> getDLDetailsListDoc()
        {
            DldetobjX details = null;
            ArrayList<DLDocument> documentDetailsList = null;
            SQLiteDatabase db = null;
            Cursor cursor = null;
            try
            {
                db = this.getReadableDatabase();
                Gson gson = new Gson();

                cursor = db.query(DL_DETAILS_TABLE, new String[]{DL_ID, DL_DETAILS,DL_DOC_ID,DL_DOB},
                        null, null, null, null, null, null);
                if (cursor.getCount()>0)
                {
                    documentDetailsList = new ArrayList<DLDocument>();
                }
                else
                {
                    return null;

                }

                if (cursor.moveToLast())
                {
                    do
                    {
                        String dl_number = cursor.getString(0);
                        byte[] blob = cursor.getBlob(1);
                        String dob = cursor.getString(3);
                        if (blob != null)
                        {
                            String json = new String(blob);
                            details = gson.fromJson(json, new TypeToken<DldetobjX>() {}.getType());
                        }
//                        if(dob!=null)
//                        {
//
//                        }
//                        else
//                        {
//                            return null;
//                        }
                        documentDetailsList.add(new DLDocument(dl_number,details,dob));

                    } while (cursor.moveToNext());
                }


                return documentDetailsList;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (db != null) {
                    db.close();
                }
            }
        }

        public boolean checkInsurance(NrvDetails details)
        {
            try
            {
              return compareDatesBefore(details.getRc_insurance_upto().trim());
            }
            catch (Exception e)
            {
                return false;
            }

        }


        public boolean checkMVTax(NrvDetails details)
        {
            try
            {
              //  if(details.getRc_tax_upto().trim())
                return compareDatesBefore(details.getRc_tax_upto().trim());
            }
            catch (Exception e)
            {
                return false;
            }

        }
        public boolean checkPucc(NrvDetails details)
        {
            try
            {
                return compareDatesBefore(details.getRc_pucc_upto().trim());
            }
            catch (Exception e)
            {
                return false;
            }

        }

      //check for state permit -- >
        public boolean checkPermit(NrvDetails details)
        {
            try
            {
                if(is_Null(details.getRc_permit_valid_upto()))
                {
                    return false;
                }
                else
                {

                    return compareDatesBefore(details.getRc_permit_valid_upto().trim());

                }

            }
            catch (Exception e)
            {
                return false;
            }

        }




        // CHECK FOR National Permit
        public boolean checkNPermit(NrvDetails details)
        {
            try
            {
                if(is_Null(details.getRc_np_upto()))
                {
                    return false;
                }
                else
                {
                    return compareDatesBefore(details.getRc_np_upto().trim());

                }

            }
            catch (Exception e)
            {
                return false;
            }

        }



        public  boolean compareDatesBefore(String d1)
        {
            try
            {
            //  Log.e("Check-"," "+d1);

                Date today = new Date();
                @SuppressLint("SimpleDateFormat") SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
                Date date1 = sdf.parse(d1);
                if((date1.before(today)) ||  (date1.after(today) && getdays(date1,today)<VALIDATE_DAYS))
                {
                    return true;
                }
                else
                {
                    return false;
                }
            }
            catch(ParseException ex)
            {
                ex.printStackTrace();
                return false;
            }
            catch (Exception ex)
            {
                ex.printStackTrace();
                return false;
            }

        }


        public int getdays(Date date1, Date date2)
        {
            try {
                long date1InMs = date1.getTime();
                long date2InMs = date2.getTime();
                long timeDiff = 0;
                if (date1InMs > date2InMs) {
                    timeDiff = date1InMs - date2InMs;
                } else {
                    timeDiff = date2InMs - date1InMs;
                }
                int daysDiff = (int) (timeDiff / (1000 * 60 * 60 * 24));
              //  Log.e("days-->",daysDiff+"  ");
                return daysDiff;
            }
            catch (Exception e)
            {
                return  0;
            }
        }



        public boolean is_Null(String stringVal)
    {
        if (stringVal.equals(null) || stringVal.equals("null")|| stringVal == null)
        {
            return true;
        }
        else if(stringVal.equals(" ") || stringVal.equals("") ||stringVal.equalsIgnoreCase("NA"))
        {
            return true;
        }
        else if(stringVal.isEmpty() )
        {
            return true;

        }
        else
        {
            return false;
        }



    }






    }
