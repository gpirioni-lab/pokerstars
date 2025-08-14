package p7;

import android.database.sqlite.SQLiteDatabase;
import u7.c;

public class d implements a {
    public String a() {
        return "create table dialogs(_id integer primary key autoincrement,dialog_id text unique,conversation_id text,dialog_type text,channel_type text,brand_id text,target_id text,assigned_agent_id text,unread_msg_count integer default -1,start_timestamp big int not null,request_id big int,ttr_type integer,last_server_sequence integer default -1,csat_status long default -1,end_timestamp long default -1,close_reason integer default -1,concurrent_requests_counter integer default 0,state integer, UNIQUE ( dialog_id) ON CONFLICT IGNORE);";
    }

    public String b() {
        return "dialogs";
    }

    public void c(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i11 == 6) {
            c.f17176a.i("DialogsTable", "It's the version of this table's arrival");
        }
    }

    public String getName() {
        return "DialogsTable";
    }
}
