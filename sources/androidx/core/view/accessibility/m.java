package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

public class m {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Object f4723a;

    @RequiresApi
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        final m f4724a;

        a(m mVar) {
            this.f4724a = mVar;
        }

        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            l b10 = this.f4724a.b(i10);
            if (b10 == null) {
                return null;
            }
            return b10.F0();
        }

        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<l> c10 = this.f4724a.c(str, i10);
            if (c10 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c10.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(c10.get(i11).F0());
            }
            return arrayList;
        }

        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f4724a.f(i10, i11, bundle);
        }
    }

    @RequiresApi
    static class b extends a {
        b(m mVar) {
            super(mVar);
        }

        public AccessibilityNodeInfo findFocus(int i10) {
            l d10 = this.f4724a.d(i10);
            if (d10 == null) {
                return null;
            }
            return d10.F0();
        }
    }

    @RequiresApi
    static class c extends b {
        c(m mVar) {
            super(mVar);
        }

        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f4724a.a(i10, l.G0(accessibilityNodeInfo), str, bundle);
        }
    }

    public m() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4723a = new c(this);
        } else {
            this.f4723a = new b(this);
        }
    }

    public void a(int i10, @NonNull l lVar, @NonNull String str, @Nullable Bundle bundle) {
    }

    @Nullable
    public l b(int i10) {
        return null;
    }

    @Nullable
    public List<l> c(@NonNull String str, int i10) {
        return null;
    }

    @Nullable
    public l d(int i10) {
        return null;
    }

    @Nullable
    public Object e() {
        return this.f4723a;
    }

    public boolean f(int i10, int i11, @Nullable Bundle bundle) {
        return false;
    }

    public m(@Nullable Object obj) {
        this.f4723a = obj;
    }
}
