package androidx.core.app;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.core.app.a0;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Set;

@RequiresApi
class z0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f4409a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f4410b = new Object();

    static Bundle a(a0.a aVar) {
        int i10;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat d10 = aVar.d();
        if (d10 != null) {
            i10 = d10.k();
        } else {
            i10 = 0;
        }
        bundle2.putInt("icon", i10);
        bundle2.putCharSequence("title", aVar.h());
        bundle2.putParcelable("actionIntent", aVar.a());
        if (aVar.c() != null) {
            bundle = new Bundle(aVar.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle2.putBoolean("showsUserInterface", aVar.g());
        bundle2.putInt("semanticAction", aVar.f());
        return bundle2;
    }

    private static Bundle b(j1 j1Var) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", j1Var.i());
        bundle.putCharSequence("label", j1Var.h());
        bundle.putCharSequenceArray("choices", j1Var.e());
        bundle.putBoolean("allowFreeFormInput", j1Var.c());
        bundle.putBundle("extras", j1Var.g());
        Set<String> d10 = j1Var.d();
        if (d10 != null && !d10.isEmpty()) {
            ArrayList arrayList = new ArrayList(d10.size());
            for (String add : d10) {
                arrayList.add(add);
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] c(j1[] j1VarArr) {
        if (j1VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[j1VarArr.length];
        for (int i10 = 0; i10 < j1VarArr.length; i10++) {
            bundleArr[i10] = b(j1VarArr[i10]);
        }
        return bundleArr;
    }
}
