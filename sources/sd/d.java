package sd;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final b f28168g = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28169a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28170b;

    /* renamed from: c  reason: collision with root package name */
    private String[] f28171c;

    /* renamed from: d  reason: collision with root package name */
    private List<? extends Pair<String, ? extends Object>> f28172d;

    /* renamed from: e  reason: collision with root package name */
    private String[] f28173e;

    /* renamed from: f  reason: collision with root package name */
    private int f28174f;

    public enum a {
        kBEInputType_checkbox,
        kBEInputType_date,
        kBEInputType_dropdown,
        kBEInputType_number,
        kBEInputType_password,
        kBEInputType_radio,
        kBEInputType_range,
        kBEInputType_switch,
        kBEInputType_tel,
        kBEInputType_text,
        kBEInputType_textarea,
        kBEInputType_comboList,
        kBEInputType_bundleControl,
        kBEInputType_listControl
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(@NotNull String str, @NotNull String str2, String[] strArr, List<? extends Pair<String, ? extends Object>> list, String[] strArr2, int i10) {
        this.f28169a = str;
        this.f28170b = str2;
        this.f28171c = strArr;
        this.f28172d = list;
        this.f28173e = strArr2;
        this.f28174f = i10;
    }

    public final List<Pair<String, Object>> a() {
        return this.f28172d;
    }

    public final String[] b() {
        return this.f28173e;
    }

    public final int c() {
        return this.f28174f;
    }

    @NotNull
    public final String d() {
        return this.f28170b;
    }

    public final String[] e() {
        return this.f28171c;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(String str, String str2, String[] strArr, List list, String[] strArr2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : strArr, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : strArr2, (i11 & 32) != 0 ? 0 : i10);
    }
}
