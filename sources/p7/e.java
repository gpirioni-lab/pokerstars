package p7;

import android.database.sqlite.SQLiteDatabase;

public class e implements a {

    public enum a {
        NOT_STARTED,
        PROCESSING,
        REQUESTING_URL,
        UPLOADING,
        DOWNLOADING,
        COMPLETED,
        FAILED,
        PREVIEW_ERROR,
        TOKEN_EXPIRED
    }

    public String a() {
        return "create table files(_id integer primary key autoincrement,preview text,swiftPath text,fileType text,localUrl text,loadStatus integer,localUrlTimestamp big int,relatedMessageRowID integer default -1);";
    }

    public String b() {
        return "files";
    }

    public void c(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < 4) {
            sQLiteDatabase.execSQL(a());
        }
    }

    public String getName() {
        return "FilesTable";
    }
}
