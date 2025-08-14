package cf;

import ae.s2;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class e3 extends o {

    /* renamed from: d  reason: collision with root package name */
    private s2 f29556d;

    public e3(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29556d = s2.a(view);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String str;
        boolean z10;
        int i11;
        boolean z11;
        String N = w1.N(jsonObject.get("title"));
        String str2 = null;
        if (N != null) {
            str = z2.r(N, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str = null;
        }
        String N2 = w1.N(jsonObject.get(WebComponentsConstants.StarsWebConstants.MESSAGE));
        if (N2 != null) {
            str2 = z2.r(N2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        s2 s2Var = this.f29556d;
        if (s2Var != null) {
            s2Var.f20177c.setText(str);
            TextView textView = s2Var.f20177c;
            int i12 = 0;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            s2Var.f20176b.setText(str2);
            TextView textView2 = s2Var.f20176b;
            if (str2 == null || str2.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!(!z11)) {
                i12 = 8;
            }
            textView2.setVisibility(i12);
        }
    }
}
