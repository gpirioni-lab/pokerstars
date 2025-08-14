package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c extends b {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f38578b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38579a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull JsonObject jsonObject) {
        this.f38579a = jsonObject;
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        String z10 = w1.z(this.f38579a, "d");
        if (z10 != null && Intrinsics.a("toggle_auto_accept", z10)) {
            MfRAMService.R1().k6(!MfRAMService.R1().r1());
        }
    }
}
