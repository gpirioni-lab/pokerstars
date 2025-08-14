package vb;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import sk.i;
import sk.t;
import sk.u;
import tb.d;
import ub.a;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\bH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lvb/b;", "Ltb/d;", "T", "", "key", "default", "a", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "", "c", "", "b", "Landroid/content/ContentResolver;", "Landroid/content/ContentResolver;", "contentResolver", "Lkotlin/Function2;", "Landroid/net/Uri;", "Lkotlin/jvm/functions/Function2;", "uriGenerator", "<init>", "(Landroid/content/ContentResolver;Lkotlin/jvm/functions/Function2;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class b implements d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ContentResolver f28537a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function2<String, String, Uri> f28538b;

    public b(@NotNull ContentResolver contentResolver, @NotNull Function2<? super String, ? super String, ? extends Uri> function2) {
        this.f28537a = contentResolver;
        this.f28538b = function2;
    }

    public <T> T a(@NotNull String str, T t10) {
        String str2;
        T t11;
        JSONArray jSONArray;
        if (t10 == null || (str2 = c.g(t10)) == null) {
            str2 = SessionDescription.ATTR_TYPE;
        }
        Cursor query = this.f28537a.query(this.f28538b.invoke(str, str2), (String[]) null, (String) null, (String[]) null, (String) null);
        if (query == null) {
            return t10;
        }
        if (t10 instanceof Boolean) {
            t11 = Boolean.valueOf(rb.b.b(query, 0, false, 1, (Object) null));
        } else if (t10 instanceof Integer) {
            t11 = Integer.valueOf(rb.b.f(query, 0, 0, 1, (Object) null));
        } else if (t10 instanceof Long) {
            t11 = Long.valueOf(rb.b.h(query, 0, 0, 1, (Object) null));
        } else if (t10 instanceof Float) {
            t11 = Float.valueOf(rb.b.d(query, 0, 0.0f, 1, (Object) null));
        } else if (t10 instanceof String) {
            t11 = rb.b.j(query, 0, "", 1, (Object) null);
        } else if (t10 instanceof Set) {
            try {
                t.a aVar = t.f39789b;
                jSONArray = t.b(new JSONArray(rb.b.j(query, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, 1, (Object) null)));
            } catch (Throwable th2) {
                t.a aVar2 = t.f39789b;
                jSONArray = t.b(u.a(th2));
            }
            JSONArray jSONArray2 = new JSONArray();
            if (t.g(jSONArray)) {
                jSONArray = jSONArray2;
            }
            JSONArray jSONArray3 = (JSONArray) jSONArray;
            IntRange r10 = m.r(0, jSONArray3.length());
            ArrayList<Object> arrayList = new ArrayList<>(s.u(r10, 10));
            Iterator it = r10.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray3.get(((h0) it).nextInt()));
            }
            ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
            for (Object obj : arrayList) {
                arrayList2.add(obj.toString());
            }
            t11 = z.X0(arrayList2);
        } else {
            a.b(t10);
            throw new i();
        }
        if (t11 == null) {
            return t10;
        }
        return t11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        al.c.a(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r6 = this;
            android.content.ContentResolver r0 = r6.f28537a
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, android.net.Uri> r1 = r6.f28538b
            java.lang.String r2 = "type"
            java.lang.Object r7 = r1.invoke(r7, r2)
            r1 = r7
            android.net.Uri r1 = (android.net.Uri) r1
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r7 = r0.query(r1, r2, r3, r4, r5)
            r0 = 0
            if (r7 == 0) goto L_0x0031
            r1 = 0
            boolean r2 = r7.moveToFirst()     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x0026
            int r2 = r7.getCount()     // Catch:{ all -> 0x002a }
            if (r2 <= 0) goto L_0x0026
            r0 = 1
        L_0x0026:
            al.c.a(r7, r1)
            goto L_0x0031
        L_0x002a:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002c }
        L_0x002c:
            r1 = move-exception
            al.c.a(r7, r0)
            throw r1
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vb.b.b(java.lang.String):boolean");
    }

    @NotNull
    public Map<String, ?> c() {
        return new LinkedHashMap();
    }
}
