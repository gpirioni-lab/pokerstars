package h8;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.core.view.n0;
import gb.z3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.t;
import sk.u;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lgb/z3;", "", "accessibilityText", "Landroid/content/Context;", "context", "a", "Landroid/view/View;", "", "isHeading", "", "b", "messaging_ui_release"}, k = 2, mv = {1, 6, 0})
public final class a {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* renamed from: h8.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0260a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f18508a;

        static {
            int[] iArr = new int[z3.c.values().length];
            iArr[z3.c.AGENT_FORM.ordinal()] = 1;
            iArr[z3.c.AGENT_STRUCTURED_CONTENT.ordinal()] = 2;
            iArr[z3.c.AGENT_URL.ordinal()] = 3;
            iArr[z3.c.AGENT_MARKDOWN_HYPERLINK.ordinal()] = 4;
            f18508a = iArr;
        }
    }

    @NotNull
    public static final String a(@NotNull z3 z3Var, @NotNull String str, @NotNull Context context) {
        int i10;
        Object obj;
        Object obj2;
        z3.c t10 = z3Var.t();
        if (t10 == null) {
            i10 = -1;
        } else {
            i10 = C0260a.f18508a[t10.ordinal()];
        }
        Object obj3 = null;
        if (i10 == 1) {
            try {
                t.a aVar = t.f39789b;
                obj = t.b(new JSONObject(z3Var.e()).getString("title") + ". " + str);
            } catch (Throwable th2) {
                t.a aVar2 = t.f39789b;
                obj = t.b(u.a(th2));
            }
            Throwable e10 = t.e(obj);
            if (e10 != null) {
                c.f17176a.e("AccessibilityUtils", r7.a.ERR_000000A2, "JSONException while unpacking Agent Form.", e10);
            }
            if (!t.g(obj)) {
                obj3 = obj;
            }
            str = (String) obj3;
        } else if (i10 == 2) {
            try {
                t.a aVar3 = t.f39789b;
                obj2 = t.b(fa.c.j(new JSONObject(z3Var.e()), context));
            } catch (Throwable th3) {
                t.a aVar4 = t.f39789b;
                obj2 = t.b(u.a(th3));
            }
            Throwable e11 = t.e(obj2);
            if (e11 != null) {
                c.f17176a.e("AccessibilityUtils", r7.a.ERR_000000A2, "JSONException while unpacking Structure content.", e11);
            }
            if (!t.g(obj2)) {
                obj3 = obj2;
            }
            str = (String) obj3;
        } else if (i10 == 3) {
            str = z3Var.e() + ". " + str;
        } else if (i10 != 4) {
            str = z3Var.e();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final void b(@NotNull View view, boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            view.setAccessibilityHeading(z10);
        } else {
            n0.w0(view, z10);
        }
    }
}
