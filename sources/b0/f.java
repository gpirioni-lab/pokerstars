package b0;

import android.content.Context;
import android.content.Intent;
import b0.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class f extends a<String[], Map<String, Boolean>> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7750d = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull String[] strArr) {
            return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        }
    }

    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull String[] strArr) {
        return f7750d.a(strArr);
    }

    /* renamed from: b */
    public a.C0117a<Map<String, Boolean>> getSynchronousResult(@NotNull Context context, @NotNull String[] strArr) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return new a.C0117a<>(n0.i());
        }
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            if (androidx.core.content.a.checkSelfPermission(context, strArr[i10]) == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z12 = false;
                break;
            }
            i10++;
        }
        if (!z12) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(strArr.length), 16));
        for (String a10 : strArr) {
            Pair a11 = y.a(a10, Boolean.TRUE);
            linkedHashMap.put(a11.c(), a11.d());
        }
        return new a.C0117a<>(linkedHashMap);
    }

    @NotNull
    /* renamed from: c */
    public Map<String, Boolean> parseResult(int i10, Intent intent) {
        boolean z10;
        if (i10 != -1) {
            return n0.i();
        }
        if (intent == null) {
            return n0.i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return n0.i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            if (i11 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            arrayList.add(Boolean.valueOf(z10));
        }
        return n0.t(z.a1(m.C(stringArrayExtra), arrayList));
    }
}
