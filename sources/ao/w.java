package ao;

import bo.d;
import kotlin.Metadata;
import kotlin.text.y;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.i;
import yn.a;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u001a"}, d2 = {"Lao/w;", "Lyn/a;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "n", "h", "", "l", "", "H", "", "t", "Lao/a;", "a", "Lao/a;", "lexer", "Lbo/d;", "b", "Lbo/d;", "()Lbo/d;", "serializersModule", "Lzn/a;", "json", "<init>", "(Lao/a;Lzn/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class w extends a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f41258a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f41259b;

    public w(@NotNull a aVar, @NotNull zn.a aVar2) {
        this.f41258a = aVar;
        this.f41259b = aVar2.a();
    }

    public byte H() {
        a aVar = this.f41258a;
        String s10 = aVar.s();
        try {
            return y.a(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "UByte" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    @NotNull
    public d a() {
        return this.f41259b;
    }

    public int h() {
        a aVar = this.f41258a;
        String s10 = aVar.s();
        try {
            return y.d(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "UInt" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    public long l() {
        a aVar = this.f41258a;
        String s10 = aVar.s();
        try {
            return y.g(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "ULong" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    public int n(@NotNull f fVar) {
        throw new IllegalStateException("unsupported".toString());
    }

    public short t() {
        a aVar = this.f41258a;
        String s10 = aVar.s();
        try {
            return y.j(s10);
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "UShort" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }
}
