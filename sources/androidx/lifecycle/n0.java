package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.core.os.d;
import androidx.savedstate.a;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import on.h;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class n0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f5955f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Class<? extends Object>[] f5956g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f5957a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, a.c> f5958b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, b<?>> f5959c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, x<Object>> f5960d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final a.c f5961e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n0 a(Bundle bundle, Bundle bundle2) {
            boolean z10;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(UserMetadata.KEYDATA_FILENAME);
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
                if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size = parcelableArrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        linkedHashMap.put((String) parcelableArrayList.get(i10), parcelableArrayList2.get(i10));
                    }
                    return new n0(linkedHashMap);
                }
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            } else if (bundle2 == null) {
                return new n0();
            } else {
                HashMap hashMap = new HashMap();
                for (String next : bundle2.keySet()) {
                    hashMap.put(next, bundle2.get(next));
                }
                return new n0(hashMap);
            }
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class isInstance : n0.f5956g) {
                if (isInstance.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class b<T> extends d0<T> {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f5962b;

        /* renamed from: c  reason: collision with root package name */
        private n0 f5963c;

        public final void b() {
            this.f5963c = null;
        }

        public void setValue(T t10) {
            n0 n0Var = this.f5963c;
            if (n0Var != null) {
                n0Var.f5957a.put(this.f5962b, t10);
                x xVar = (x) n0Var.f5960d.get(this.f5962b);
                if (xVar != null) {
                    xVar.setValue(t10);
                }
            }
            super.setValue(t10);
        }
    }

    public n0(@NotNull Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f5957a = linkedHashMap;
        this.f5958b = new LinkedHashMap();
        this.f5959c = new LinkedHashMap();
        this.f5960d = new LinkedHashMap();
        this.f5961e = new m0(this);
        linkedHashMap.putAll(map);
    }

    /* access modifiers changed from: private */
    public static final Bundle i(n0 n0Var) {
        for (Map.Entry entry : n0.v(n0Var.f5958b).entrySet()) {
            n0Var.j((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> keySet = n0Var.f5957a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String next : keySet) {
            arrayList.add(next);
            arrayList2.add(n0Var.f5957a.get(next));
        }
        return d.a(y.a(UserMetadata.KEYDATA_FILENAME, arrayList), y.a("values", arrayList2));
    }

    public final <T> T e(@NotNull String str) {
        try {
            return this.f5957a.get(str);
        } catch (ClassCastException unused) {
            g(str);
            return null;
        }
    }

    @NotNull
    public final <T> l0<T> f(@NotNull String str, T t10) {
        Map<String, x<Object>> map = this.f5960d;
        x<Object> xVar = map.get(str);
        if (xVar == null) {
            if (!this.f5957a.containsKey(str)) {
                this.f5957a.put(str, t10);
            }
            xVar = on.n0.a(this.f5957a.get(str));
            this.f5960d.put(str, xVar);
            map.put(str, xVar);
        }
        return h.b(xVar);
    }

    public final <T> T g(@NotNull String str) {
        T remove = this.f5957a.remove(str);
        b remove2 = this.f5959c.remove(str);
        if (remove2 != null) {
            remove2.b();
        }
        this.f5960d.remove(str);
        return remove;
    }

    @NotNull
    public final a.c h() {
        return this.f5961e;
    }

    public final <T> void j(@NotNull String str, T t10) {
        d0 d0Var;
        if (f5955f.b(t10)) {
            b<?> bVar = this.f5959c.get(str);
            if (bVar instanceof d0) {
                d0Var = bVar;
            } else {
                d0Var = null;
            }
            if (d0Var != null) {
                d0Var.setValue(t10);
            } else {
                this.f5957a.put(str, t10);
            }
            x xVar = this.f5960d.get(str);
            if (xVar != null) {
                xVar.setValue(t10);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Can't put value with type " + t10.getClass() + " into saved state");
    }

    public n0() {
        this.f5957a = new LinkedHashMap();
        this.f5958b = new LinkedHashMap();
        this.f5959c = new LinkedHashMap();
        this.f5960d = new LinkedHashMap();
        this.f5961e = new m0(this);
    }
}
