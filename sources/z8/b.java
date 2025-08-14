package z8;

import a9.a;
import android.os.Build;
import b9.h;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.random.c;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002J\"\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010'¨\u0006+"}, d2 = {"Lz8/b;", "", "", "accountId", "", "i", "Lb9/b;", "j", "e", "d", "otelFullUrl", "l", "Lz8/f;", "dataType", "Lz8/c;", "k", "f", "", "Lb9/a;", "attributes", "b", "traceType", "h", "g", "", "I", "RANDOM_SAMPLING_RATE", "Lz8/d;", "c", "Lz8/d;", "defaultCollector", "parentCollector", "activeCollector", "La9/a;", "Ljava/util/List;", "exporters", "Lb9/b;", "mOtlpResource", "", "Z", "isEnable", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f18967a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final int f18968b = c.f39167a.e(1, 100);

    /* renamed from: c  reason: collision with root package name */
    private static d f18969c;

    /* renamed from: d  reason: collision with root package name */
    private static d f18970d;

    /* renamed from: e  reason: collision with root package name */
    private static d f18971e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static List<? extends a> f18972f = r.j();

    /* renamed from: g  reason: collision with root package name */
    private static b9.b f18973g;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f18974h = true;

    static {
        d dVar = f18970d;
        if (dVar == null) {
            dVar = f18969c;
        }
        f18971e = dVar;
    }

    private b() {
    }

    public static /* synthetic */ c c(b bVar, f fVar, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = r.j();
        }
        return bVar.b(fVar, list);
    }

    private final void d() {
        f18974h = false;
        f18969c = null;
        f18970d = null;
    }

    private final void e() {
        f18974h = true;
    }

    public static final void i(@NotNull String str) {
        f18973g = f18967a.j(str);
        f18969c = new d((List) null, 5, 1, (DefaultConstructorMarker) null);
    }

    private final b9.b j(String str) {
        String value = a.DEVICE_MODEL_IDENTIFIER.getValue();
        return new b9.b(r.m(new b9.a(a.SERVICE_NAME.getValue(), new h.a("android.com.liveperson.lpmessagingsdk")), new b9.a(a.TELEMETRY_SDK_LANGUAGE.getValue(), new h.a("Kotlin")), new b9.a(a.TELEMETRY_SDK_NAME.getValue(), new h.a("android.mobile.traces")), new b9.a(a.OS_TYPE.getValue(), new h.a("Android")), new b9.a(a.OS_VERSION.getValue(), new h.a(Build.VERSION.RELEASE)), new b9.a(a.TELEMETRY_SDK_VERSION.getValue(), new h.a("5.20.1")), new b9.a(value, new h.a(Build.MANUFACTURER + ',' + Build.MODEL)), new b9.a(a.LP_ACCOUNT_ID.getValue(), new h.a(str))));
    }

    private final void l(String str) {
        boolean z10;
        g gVar = g.f18991a;
        String b10 = gVar.b(str);
        if (f18968b > gVar.c(str)) {
            d();
        } else {
            e();
        }
        if (f18974h) {
            if (b10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && !r.B(b10, "empty.liveperson.net", true) && f18973g != null) {
                s0 s0Var = s0.f39155a;
                String format = String.format("https://%s/v1/traces", Arrays.copyOf(new Object[]{b10}, 1));
                b9.b bVar = f18973g;
                if (bVar == null) {
                    bVar = null;
                }
                a9.b bVar2 = new a9.b(format, bVar);
                d dVar = f18969c;
                if (dVar != null) {
                    dVar.j(q.e(bVar2));
                }
                d dVar2 = f18970d;
                if (dVar2 != null) {
                    dVar2.j(q.e(bVar2));
                }
            }
        }
    }

    public final c a(@NotNull f fVar) {
        return c(this, fVar, (List) null, 2, (Object) null);
    }

    public final c b(@NotNull f fVar, @NotNull List<b9.a> list) {
        if (f.NOT_TRACKING == fVar) {
            return null;
        }
        d dVar = f18970d;
        if (dVar == null) {
            dVar = f18969c;
        }
        f18971e = dVar;
        if (dVar != null) {
            return dVar.c(fVar, list);
        }
        return null;
    }

    public final void f(@NotNull String str) {
        l(str);
        d dVar = f18970d;
        if (dVar != null) {
            dVar.e();
        }
        d dVar2 = f18970d;
        if (dVar2 != null) {
            dVar2.f();
        }
        f18970d = null;
    }

    public final void g(@NotNull String str) {
        l(str);
        if (f18974h) {
            d dVar = f18969c;
            if (dVar != null) {
                dVar.f();
            }
            d dVar2 = f18970d;
            if (dVar2 != null) {
                dVar2.e();
            }
            d dVar3 = f18970d;
            if (dVar3 != null) {
                dVar3.f();
            }
            d dVar4 = f18969c;
            if (dVar4 != null) {
                dVar4.g();
            }
            d dVar5 = f18970d;
            if (dVar5 != null) {
                dVar5.g();
            }
        }
    }

    public final c h(@NotNull f fVar) {
        d dVar = f18971e;
        if (dVar != null) {
            return dVar.h(fVar);
        }
        return null;
    }

    @NotNull
    public final c k(@NotNull f fVar) {
        d dVar = new d(f18972f, 0, 2, (DefaultConstructorMarker) null);
        c d10 = d.d(dVar, fVar, (List) null, 2, (Object) null);
        dVar.i(d10);
        f18970d = dVar;
        return d10;
    }
}
