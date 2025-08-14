package le;

import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.j;

public final class z implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private UUID f27043a;

    /* renamed from: b  reason: collision with root package name */
    private Long f27044b;

    /* renamed from: c  reason: collision with root package name */
    private JsonObject f27045c;

    /* renamed from: d  reason: collision with root package name */
    private UUID f27046d;

    public z(@NotNull z zVar) {
        if (j.e(zVar)) {
            this.f27043a = zVar.f27043a;
            this.f27044b = zVar.f27044b;
            JsonObject jsonObject = zVar.f27045c;
            this.f27045c = jsonObject != null ? w1.f(jsonObject) : null;
            this.f27046d = zVar.f27046d;
        }
    }

    public final JsonObject a() {
        return this.f27045c;
    }

    public final UUID b() {
        return this.f27046d;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<z> cls2 = z.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        z zVar = (z) obj;
        if (Intrinsics.a(this.f27043a, zVar.f27043a) && Intrinsics.a(this.f27044b, zVar.f27044b) && Intrinsics.a(this.f27045c, zVar.f27045c) && Intrinsics.a(this.f27046d, zVar.f27046d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        UUID uuid = this.f27043a;
        int i13 = 0;
        if (uuid != null) {
            i10 = uuid.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        Long l10 = this.f27044b;
        if (l10 != null) {
            i11 = l10.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        JsonObject jsonObject = this.f27045c;
        if (jsonObject != null) {
            i12 = jsonObject.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        UUID uuid2 = this.f27046d;
        if (uuid2 != null) {
            i13 = uuid2.hashCode();
        }
        return i16 + i13;
    }

    public z(JsonObject jsonObject) {
        this.f27045c = jsonObject;
    }
}
