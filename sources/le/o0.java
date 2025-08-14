package le;

import android.text.Spanned;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class o0 {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f26968k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f26969a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f26970b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f26971c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f26972d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final CharSequence f26973e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f26974f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f26975g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f26976h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final JsonArray f26977i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26978j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public o0(@NotNull JsonObject jsonObject) {
        String str;
        this.f26969a = b2.g(jsonObject, "withText", false);
        JsonArray n10 = w1.n(jsonObject, "text");
        this.f26977i = n10;
        if (n10.size() == 0) {
            str = w1.z(jsonObject, "text");
        } else {
            str = null;
        }
        this.f26978j = str;
        String z10 = w1.z(jsonObject, "iconAction");
        String str2 = "";
        this.f26970b = z10 == null ? str2 : z10;
        String z11 = w1.z(jsonObject, "textAction");
        this.f26971c = z11 == null ? str2 : z11;
        String z12 = w1.z(jsonObject, "imageAction");
        this.f26972d = z12 != null ? z12 : str2;
        this.f26974f = b2.g(jsonObject, "withFirstIcon", false);
        this.f26975g = b2.g(jsonObject, "withSecondaryIcon", false);
        this.f26976h = w1.p(jsonObject, "withSecondaryIcon.superimposed", false);
        this.f26973e = a(str, n10);
    }

    private final CharSequence a(String str, JsonArray jsonArray) {
        if (str != null) {
            return p1.n(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        String str2 = "";
        int i10 = 0;
        for (Object next : jsonArray) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            Spanned n10 = p1.n(z2.r(w1.O((JsonElement) next, ""), (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (i10 == jsonArray.size() - 1) {
                str2 = str2 + n10;
            } else {
                str2 = str2 + n10 + System.getProperty("line.separator");
            }
            i10 = i11;
        }
        return str2;
    }

    @NotNull
    public final String b() {
        return this.f26970b;
    }

    @NotNull
    public final String c() {
        return this.f26972d;
    }

    @NotNull
    public final CharSequence d() {
        return this.f26973e;
    }

    @NotNull
    public final String e() {
        return this.f26971c;
    }

    public final boolean f() {
        return this.f26974f;
    }

    public final boolean g() {
        return this.f26975g;
    }

    public final boolean h() {
        return this.f26976h;
    }

    public final boolean i() {
        return this.f26969a;
    }
}
