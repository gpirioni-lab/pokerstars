package dg;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import eg.e;
import fg.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import qg.m;

public class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private static m f38162a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, m> f38163b = new HashMap();

    @NonNull
    public static c a(@NonNull Context context, @NonNull String str, @NonNull e eVar, @NonNull eg.a... aVarArr) {
        m mVar = f38163b.get(str);
        if (mVar != null) {
            ArrayList arrayList = new ArrayList(Arrays.asList(aVarArr));
            arrayList.add(eVar);
            mVar.t(arrayList);
        } else {
            mVar = new m(context, str, eVar, Arrays.asList(aVarArr));
            b(mVar);
        }
        return mVar.k();
    }

    private static synchronized boolean b(@NonNull m mVar) {
        boolean z10;
        synchronized (a.class) {
            if (f38163b.put(mVar.i(), mVar) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (f38162a == null) {
                f38162a = mVar;
            }
        }
        return z10;
    }
}
