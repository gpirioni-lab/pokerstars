package le;

import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.j;

public final class q0 implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private UUID f26999a;

    /* renamed from: b  reason: collision with root package name */
    private Long f27000b;

    /* renamed from: c  reason: collision with root package name */
    private JsonObject f27001c;

    /* renamed from: d  reason: collision with root package name */
    private UUID f27002d;

    public q0(@NotNull q0 q0Var) {
        if (j.e(q0Var)) {
            this.f26999a = q0Var.f26999a;
            this.f27000b = q0Var.f27000b;
            JsonObject jsonObject = q0Var.f27001c;
            this.f27001c = jsonObject != null ? w1.f(jsonObject) : null;
            this.f27002d = q0Var.f27002d;
        }
    }

    public final JsonObject a() {
        return this.f27001c;
    }

    public final UUID b() {
        return this.f27002d;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (Intrinsics.a(this.f26999a, q0Var.f26999a) && Intrinsics.a(this.f27000b, q0Var.f27000b) && Intrinsics.a(this.f27001c, q0Var.f27001c) && Intrinsics.a(this.f27002d, q0Var.f27002d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        UUID uuid = this.f26999a;
        int i13 = 0;
        if (uuid != null) {
            i10 = uuid.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        Long l10 = this.f27000b;
        if (l10 != null) {
            i11 = l10.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        JsonObject jsonObject = this.f27001c;
        if (jsonObject != null) {
            i12 = jsonObject.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        UUID uuid2 = this.f27002d;
        if (uuid2 != null) {
            i13 = uuid2.hashCode();
        }
        return i16 + i13;
    }

    public q0(JsonObject jsonObject) {
        this.f27001c = jsonObject;
    }
}
