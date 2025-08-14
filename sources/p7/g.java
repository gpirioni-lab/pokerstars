package p7;

import android.database.sqlite.SQLiteDatabase;

public class g implements a {
    public String a() {
        return "create table users(_id integer primary key autoincrement,originatorId text unique not null,brandId text,description text,firstName text not null,lastName text,nickname text,phoneNumber text,userType integer not null,requestId big int,email text,profileImage text,encryptVer integer not null,coverImage text);";
    }

    public String b() {
        return "users";
    }

    public void c(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    public String getName() {
        return "UsersTable";
    }
}
