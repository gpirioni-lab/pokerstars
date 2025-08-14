package zn;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\nR\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR(\u0010'\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010\u0010\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010\nR\"\u00102\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R\"\u00106\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR\"\u0010:\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010\nR\"\u0010@\u001a\u00020;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b\f\u0010>\"\u0004\b\u001b\u0010?¨\u0006E"}, d2 = {"Lzn/d;", "", "Lzn/f;", "a", "()Lzn/f;", "", "Z", "getEncodeDefaults", "()Z", "setEncodeDefaults", "(Z)V", "encodeDefaults", "b", "getExplicitNulls", "setExplicitNulls", "getExplicitNulls$annotations", "()V", "explicitNulls", "c", "getIgnoreUnknownKeys", "e", "ignoreUnknownKeys", "d", "isLenient", "setLenient", "getAllowStructuredMapKeys", "allowStructuredMapKeys", "f", "getPrettyPrint", "setPrettyPrint", "prettyPrint", "", "g", "Ljava/lang/String;", "getPrettyPrintIndent", "()Ljava/lang/String;", "setPrettyPrintIndent", "(Ljava/lang/String;)V", "getPrettyPrintIndent$annotations", "prettyPrintIndent", "h", "getCoerceInputValues", "coerceInputValues", "i", "getUseArrayPolymorphism", "setUseArrayPolymorphism", "useArrayPolymorphism", "j", "getClassDiscriminator", "setClassDiscriminator", "classDiscriminator", "k", "getAllowSpecialFloatingPointValues", "setAllowSpecialFloatingPointValues", "allowSpecialFloatingPointValues", "l", "getUseAlternativeNames", "setUseAlternativeNames", "useAlternativeNames", "Lbo/d;", "m", "Lbo/d;", "()Lbo/d;", "(Lbo/d;)V", "serializersModule", "Lzn/a;", "json", "<init>", "(Lzn/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f47144a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f47145b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47146c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f47147d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f47148e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f47149f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private String f47150g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f47151h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f47152i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private String f47153j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f47154k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f47155l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private bo.d f47156m;

    public d(@NotNull a aVar) {
        this.f47144a = aVar.f().e();
        this.f47145b = aVar.f().f();
        this.f47146c = aVar.f().g();
        this.f47147d = aVar.f().l();
        this.f47148e = aVar.f().b();
        this.f47149f = aVar.f().h();
        this.f47150g = aVar.f().i();
        this.f47151h = aVar.f().d();
        this.f47152i = aVar.f().k();
        this.f47153j = aVar.f().c();
        this.f47154k = aVar.f().a();
        this.f47155l = aVar.f().j();
        this.f47156m = aVar.a();
    }

    @NotNull
    public final f a() {
        if (!this.f47152i || Intrinsics.a(this.f47153j, SessionDescription.ATTR_TYPE)) {
            if (!this.f47149f) {
                if (!Intrinsics.a(this.f47150g, "    ")) {
                    throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
                }
            } else if (!Intrinsics.a(this.f47150g, "    ")) {
                String str = this.f47150g;
                boolean z10 = false;
                int i10 = 0;
                while (true) {
                    boolean z11 = true;
                    if (i10 >= str.length()) {
                        z10 = true;
                        break;
                    }
                    char charAt = str.charAt(i10);
                    if (!(charAt == ' ' || charAt == 9 || charAt == 13 || charAt == 10)) {
                        z11 = false;
                    }
                    if (!z11) {
                        break;
                    }
                    i10++;
                }
                if (!z10) {
                    throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f47150g).toString());
                }
            }
            return new f(this.f47144a, this.f47146c, this.f47147d, this.f47148e, this.f47149f, this.f47145b, this.f47150g, this.f47151h, this.f47152i, this.f47153j, this.f47154k, this.f47155l);
        }
        throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
    }

    @NotNull
    public final bo.d b() {
        return this.f47156m;
    }

    public final void c(boolean z10) {
        this.f47148e = z10;
    }

    public final void d(boolean z10) {
        this.f47151h = z10;
    }

    public final void e(boolean z10) {
        this.f47146c = z10;
    }

    public final void f(@NotNull bo.d dVar) {
        this.f47156m = dVar;
    }
}
