package androidx.work.impl.model;

import a3.b;
import a3.d;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.a;
import androidx.room.m0;
import androidx.room.p0;
import androidx.work.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import r3.g;

public final class RawWorkInfoDao_Impl implements g {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f7578a;

    private void __fetchRelationshipWorkProgressAsandroidxWorkData(a<String, ArrayList<e>> aVar) {
        byte[] bArr;
        int i10;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                a aVar2 = new a(999);
                int size = aVar.size();
                int i11 = 0;
                loop0:
                while (true) {
                    i10 = 0;
                    while (i11 < size) {
                        aVar2.put(aVar.i(i11), aVar.m(i11));
                        i11++;
                        i10++;
                        if (i10 == 999) {
                            __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                            aVar2 = new a(999);
                        }
                    }
                    break loop0;
                }
                if (i10 > 0) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                    return;
                }
                return;
            }
            StringBuilder b10 = d.b();
            b10.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            d.a(b10, size2);
            b10.append(")");
            p0 d10 = p0.d(b10.toString(), size2 + 0);
            int i12 = 1;
            for (String next : keySet) {
                if (next == null) {
                    d10.H0(i12);
                } else {
                    d10.o0(i12, next);
                }
                i12++;
            }
            Cursor c10 = b.c(this.f7578a, d10, false, (CancellationSignal) null);
            try {
                int d11 = a3.a.d(c10, "work_spec_id");
                if (d11 != -1) {
                    while (c10.moveToNext()) {
                        ArrayList arrayList = aVar.get(c10.getString(d11));
                        if (arrayList != null) {
                            if (c10.isNull(0)) {
                                bArr = null;
                            } else {
                                bArr = c10.getBlob(0);
                            }
                            arrayList.add(e.g(bArr));
                        }
                    }
                    c10.close();
                }
            } finally {
                c10.close();
            }
        }
    }

    private void __fetchRelationshipWorkTagAsjavaLangString(a<String, ArrayList<String>> aVar) {
        String str;
        int i10;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                a aVar2 = new a(999);
                int size = aVar.size();
                int i11 = 0;
                loop0:
                while (true) {
                    i10 = 0;
                    while (i11 < size) {
                        aVar2.put(aVar.i(i11), aVar.m(i11));
                        i11++;
                        i10++;
                        if (i10 == 999) {
                            __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                            aVar2 = new a(999);
                        }
                    }
                    break loop0;
                }
                if (i10 > 0) {
                    __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                    return;
                }
                return;
            }
            StringBuilder b10 = d.b();
            b10.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            d.a(b10, size2);
            b10.append(")");
            p0 d10 = p0.d(b10.toString(), size2 + 0);
            int i12 = 1;
            for (String next : keySet) {
                if (next == null) {
                    d10.H0(i12);
                } else {
                    d10.o0(i12, next);
                }
                i12++;
            }
            Cursor c10 = b.c(this.f7578a, d10, false, (CancellationSignal) null);
            try {
                int d11 = a3.a.d(c10, "work_spec_id");
                if (d11 != -1) {
                    while (c10.moveToNext()) {
                        ArrayList arrayList = aVar.get(c10.getString(d11));
                        if (arrayList != null) {
                            if (c10.isNull(0)) {
                                str = null;
                            } else {
                                str = c10.getString(0);
                            }
                            arrayList.add(str);
                        }
                    }
                    c10.close();
                }
            } finally {
                c10.close();
            }
        }
    }

    public static List<Class<?>> a() {
        return Collections.emptyList();
    }
}
