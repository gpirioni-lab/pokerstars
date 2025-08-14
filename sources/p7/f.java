package p7;

import android.database.sqlite.SQLiteDatabase;
import u7.c;

public class f implements a {
    public String a() {
        return "create table messages(_id integer primary key autoincrement,eventId text UNIQUE,serverSequence integer,dialogId text,text text not null,contentType text not null,type integer not null,status integer not null,originatorId text,timeStamp big int not null,encryptVer integer not null,metadata text);";
    }

    public String b() {
        return "messages";
    }

    public void c(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < 6) {
            long currentTimeMillis = System.currentTimeMillis();
            sQLiteDatabase.execSQL("ALTER TABLE messages RENAME TO " + "messagesOld");
            sQLiteDatabase.execSQL(a());
            sQLiteDatabase.execSQL("insert into messages (eventId, serverSequence, dialogId, text, contentType, type, status, originatorId, timeStamp, encryptVer) select cast(_id as text) , serverSequence, convID, text, contentType, type, status, originatorId, timeStamp, encryptVer from " + "messagesOld");
            sQLiteDatabase.execSQL("DROP TABLE " + "messagesOld");
            c cVar = c.f17176a;
            cVar.a("MessagesTable", "Finished upgrading Messages table total time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (i10 < 7) {
            sQLiteDatabase.execSQL("alter table messages add metadata text");
        }
    }

    public String getName() {
        return "MessagesTable";
    }
}
