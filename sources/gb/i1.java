package gb;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import o7.g;
import p7.e;
import sa.n0;
import u7.c;

public class i1 extends o7.a {

    public interface a<T> {
        void a(T... tArr);
    }

    public i1() {
        super("files");
    }

    private u3 W(String str) {
        Cursor i10 = K().i((String[]) null, "localUrl=? ", new String[]{str}, (String) null, (String) null, (String) null);
        if (i10 == null) {
            return null;
        }
        try {
            if (i10.moveToFirst()) {
                return u3.a(i10);
            }
            i10.close();
            return null;
        } finally {
            i10.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Long a0(u3 u3Var, long j10) {
        c cVar = c.f17176a;
        cVar.a("AmsFiles", "Adding file: " + u3Var.f() + " type: " + u3Var.d());
        ContentValues contentValues = new ContentValues();
        contentValues.put("preview", u3Var.g());
        if (u3Var.f() != null) {
            contentValues.put("localUrl", u3Var.f());
            contentValues.put("localUrlTimestamp", Long.valueOf(System.currentTimeMillis()));
        }
        contentValues.put("fileType", u3Var.d());
        contentValues.put("loadStatus", Integer.valueOf(u3Var.e().ordinal()));
        contentValues.put("swiftPath", u3Var.i());
        contentValues.put("relatedMessageRowID", Long.valueOf(j10));
        return Long.valueOf(K().b(contentValues));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ArrayList c0(String str, List list, int i10) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(str);
        sb2.append("select ");
        sb2.append("localUrl");
        sb2.append(" from ");
        sb2.append("files");
        sb2.append(", ");
        sb2.append("messages");
        sb2.append(", ");
        sb2.append("dialogs");
        sb2.append(" where ");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("target_id");
        sb2.append("= ?");
        sb2.append(" and ");
        sb2.append("localUrl");
        sb2.append(" <> '' ");
        if (list != null && !list.isEmpty()) {
            StringBuilder sb3 = new StringBuilder(") IN (");
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (i11 == 0) {
                    sb3.append(" ? ");
                } else {
                    sb3.append(", ? ");
                }
            }
            arrayList2.addAll(list);
            sb3.append(") ");
            sb2.append(" and LOWER(");
            sb2.append("files");
            sb2.append(".");
            sb2.append("fileType");
            sb2.append(sb3);
        }
        arrayList2.add(Integer.valueOf(i10));
        sb2.append(" and ");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("dialog_id");
        sb2.append("=");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("dialogId");
        sb2.append(" and ");
        sb2.append("files");
        sb2.append(".");
        sb2.append("relatedMessageRowID");
        sb2.append("=");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("_id");
        sb2.append(" order by ");
        sb2.append("localUrlTimestamp");
        sb2.append(" limit ? ;");
        String sb4 = sb2.toString();
        c cVar = c.f17176a;
        cVar.a("AmsFiles", "query: " + sb4);
        Cursor k10 = K().k(sb4, arrayList2);
        if (k10 != null) {
            try {
                if (k10.moveToFirst()) {
                    do {
                        String string = k10.getString(0);
                        c cVar2 = c.f17176a;
                        cVar2.a("AmsFiles", "getMultipleOldestLocalPathFromDB: Add to list old file with local url: " + string);
                        arrayList.add(string);
                    } while (k10.moveToNext());
                }
            } finally {
                k10.close();
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer d0(String str, List list) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        sb2.append("select count(*) from ");
        sb2.append("files");
        sb2.append(", ");
        sb2.append("messages");
        sb2.append(", ");
        sb2.append("dialogs");
        sb2.append(" where ");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("target_id");
        sb2.append("= ? ");
        sb2.append(" and ");
        sb2.append("localUrl");
        sb2.append(" <> '' ");
        int i10 = 0;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb3 = new StringBuilder(") IN (");
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (i11 == 0) {
                    sb3.append(" ? ");
                } else {
                    sb3.append(", ? ");
                }
            }
            arrayList.addAll(list);
            sb3.append(") ");
            sb2.append(" and LOWER(");
            sb2.append("files");
            sb2.append(".");
            sb2.append("fileType");
            sb2.append(sb3);
        }
        sb2.append(" and ");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("dialog_id");
        sb2.append("=");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("dialogId");
        sb2.append(" and ");
        sb2.append("files");
        sb2.append(".");
        sb2.append("relatedMessageRowID");
        sb2.append("=");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("_id");
        String sb4 = sb2.toString();
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        Cursor l10 = K().l(sb4, strArr);
        if (l10 != null) {
            try {
                if (l10.moveToFirst()) {
                    int i12 = l10.getInt(0);
                    c cVar = c.f17176a;
                    cVar.a("AmsFiles", "query: number of records with localUrl: " + i12);
                    i10 = i12;
                }
            } finally {
                l10.close();
            }
        }
        return Integer.valueOf(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer e0(String str) {
        long j10;
        c cVar = c.f17176a;
        cVar.a("AmsFiles", "query: searching and removing localUrl: " + str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("localUrl", "");
        contentValues.put("loadStatus", Integer.valueOf(e.a.NOT_STARTED.ordinal()));
        u3 W = W(str);
        if (W != null) {
            j10 = W.h();
        } else {
            j10 = -1;
        }
        int p10 = K().p(contentValues, "localUrl=?", new String[]{str});
        n0.b().a().f28012c.l3(j10);
        cVar.a("AmsFiles", "query: removed " + p10 + " records");
        return Integer.valueOf(p10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void f0(String str, long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("localUrl", str);
        contentValues.put("localUrlTimestamp", Long.valueOf(System.currentTimeMillis()));
        K().p(contentValues, "_id =? ", new String[]{String.valueOf(j10)});
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(String str, Long l10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("swiftPath", str);
        K().p(contentValues, "_id =? ", new String[]{String.valueOf(l10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(e.a aVar, long j10, a aVar2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("loadStatus", Integer.valueOf(aVar.ordinal()));
        K().p(contentValues, "_id =? ", new String[]{String.valueOf(j10)});
        c cVar = c.f17176a;
        cVar.a("AmsFiles", "updateStatus :" + aVar + " file:" + j10);
        if (aVar2 != null) {
            aVar2.a(new Void[0]);
        }
    }

    public o7.e<Long> T(long j10, u3 u3Var) {
        return new o7.e<>(new h1(this, u3Var, j10));
    }

    public o7.e<u3> U(long j10) {
        return new o7.e<>(new a1(this, j10));
    }

    /* renamed from: V */
    public u3 b0(long j10) {
        Cursor l10 = K().l("SELECT * FROM files WHERE _id=? ", String.valueOf(j10));
        if (l10 == null) {
            return null;
        }
        try {
            if (l10.moveToFirst()) {
                return u3.a(l10);
            }
            l10.close();
            return null;
        } finally {
            l10.close();
        }
    }

    public u3 X(long j10) {
        Cursor l10 = K().l("SELECT * FROM files WHERE relatedMessageRowID=? ", String.valueOf(j10));
        if (l10 == null) {
            return null;
        }
        try {
            if (l10.moveToFirst()) {
                return u3.a(l10);
            }
            l10.close();
            return null;
        } finally {
            l10.close();
        }
    }

    public o7.e<ArrayList<String>> Y(String str, int i10, @Nullable List<String> list) {
        return new o7.e<>(new g1(this, str, list, i10));
    }

    public o7.e<Integer> Z(String str, @Nullable List<String> list) {
        return new o7.e<>(new b1(this, str, list));
    }

    public o7.e<Integer> i0(String str) {
        return new o7.e<>(new d1(this, str));
    }

    public o7.e<Void> j0(long j10, String str) {
        return new o7.e<>(new f1(this, str, j10));
    }

    public void k0(Long l10, String str) {
        g.b(new c1(this, str, l10));
    }

    public void l0(long j10, e.a aVar, @Nullable a<Void> aVar2) {
        g.b(new e1(this, aVar, j10, aVar2));
    }
}
