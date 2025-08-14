package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.r;
import androidx.camera.core.s;
import androidx.camera.core.t;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.List;

@RequiresApi
public class r1 implements s {

    /* renamed from: b  reason: collision with root package name */
    private int f2375b;

    public r1(int i10) {
        this.f2375b = i10;
    }

    public /* synthetic */ g1 a() {
        return r.a(this);
    }

    @NonNull
    public List<t> b(@NonNull List<t> list) {
        ArrayList arrayList = new ArrayList();
        for (t next : list) {
            i.b(next instanceof h0, "The camera info doesn't contain internal implementation.");
            Integer c10 = ((h0) next).c();
            if (c10 != null && c10.intValue() == this.f2375b) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f2375b;
    }
}
