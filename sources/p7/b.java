package p7;

import android.database.sqlite.SQLiteDatabase;

public class b implements a {
    public String a() {
        return "create table brandProfile(_id integer primary key autoincrement,bio text,name text not null,brandId text not null,skill text,logoImage text,isSaved integer,coverImage text);";
    }

    public String b() {
        return "brandProfile";
    }

    public void c(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    public String getName() {
        return "BrandProfileTable";
    }
}
