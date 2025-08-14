package d2;

import a2.k;
import c2.f;
import c2.g;
import c2.h;
import d2.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u001b\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00078\u0006XD¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Ld2/h;", "La2/k;", "Ld2/d;", "", "value", "Lc2/h;", "f", "", "name", "Ld2/a;", "mutablePreferences", "", "c", "Ljava/io/InputStream;", "input", "b", "(Ljava/io/InputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "g", "(Ld2/d;Ljava/io/OutputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "fileExtension", "d", "()Ld2/d;", "defaultValue", "<init>", "()V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class h implements k<d> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f10855a = new h();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f10856b = "preferences_pb";

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10857a;

        static {
            int[] iArr = new int[h.b.values().length];
            iArr[h.b.BOOLEAN.ordinal()] = 1;
            iArr[h.b.FLOAT.ordinal()] = 2;
            iArr[h.b.DOUBLE.ordinal()] = 3;
            iArr[h.b.INTEGER.ordinal()] = 4;
            iArr[h.b.LONG.ordinal()] = 5;
            iArr[h.b.STRING.ordinal()] = 6;
            iArr[h.b.STRING_SET.ordinal()] = 7;
            iArr[h.b.VALUE_NOT_SET.ordinal()] = 8;
            f10857a = iArr;
        }
    }

    private h() {
    }

    private final void c(String str, c2.h hVar, a aVar) {
        int i10;
        h.b S = hVar.S();
        if (S == null) {
            i10 = -1;
        } else {
            i10 = a.f10857a[S.ordinal()];
        }
        switch (i10) {
            case -1:
                throw new a2.a("Value case is null.", (Throwable) null, 2, (DefaultConstructorMarker) null);
            case 1:
                aVar.j(f.a(str), Boolean.valueOf(hVar.K()));
                return;
            case 2:
                aVar.j(f.c(str), Float.valueOf(hVar.N()));
                return;
            case 3:
                aVar.j(f.b(str), Double.valueOf(hVar.M()));
                return;
            case 4:
                aVar.j(f.d(str), Integer.valueOf(hVar.O()));
                return;
            case 5:
                aVar.j(f.e(str), Long.valueOf(hVar.P()));
                return;
            case 6:
                aVar.j(f.f(str), hVar.Q());
                return;
            case 7:
                aVar.j(f.g(str), z.X0(hVar.R().H()));
                return;
            case 8:
                throw new a2.a("Value not set.", (Throwable) null, 2, (DefaultConstructorMarker) null);
            default:
                throw new r();
        }
    }

    private final c2.h f(Object obj) {
        if (obj instanceof Boolean) {
            return (c2.h) c2.h.T().q(((Boolean) obj).booleanValue()).build();
        }
        if (obj instanceof Float) {
            return (c2.h) c2.h.T().s(((Number) obj).floatValue()).build();
        }
        if (obj instanceof Double) {
            return (c2.h) c2.h.T().r(((Number) obj).doubleValue()).build();
        }
        if (obj instanceof Integer) {
            return (c2.h) c2.h.T().t(((Number) obj).intValue()).build();
        }
        if (obj instanceof Long) {
            return (c2.h) c2.h.T().u(((Number) obj).longValue()).build();
        }
        if (obj instanceof String) {
            return (c2.h) c2.h.T().v((String) obj).build();
        }
        if (obj instanceof Set) {
            return (c2.h) c2.h.T().w(g.I().q((Set) obj)).build();
        }
        throw new IllegalStateException(Intrinsics.i("PreferencesSerializer does not support type: ", obj.getClass().getName()));
    }

    public Object b(@NotNull InputStream inputStream, @NotNull d<? super d> dVar) throws IOException, a2.a {
        f a10 = c2.d.f8491a.a(inputStream);
        a b10 = e.b(new d.b[0]);
        for (Map.Entry next : a10.F().entrySet()) {
            f10855a.c((String) next.getKey(), (c2.h) next.getValue(), b10);
        }
        return b10.d();
    }

    @NotNull
    /* renamed from: d */
    public d getDefaultValue() {
        return e.a();
    }

    @NotNull
    public final String e() {
        return f10856b;
    }

    /* renamed from: g */
    public Object a(@NotNull d dVar, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.d<? super Unit> dVar2) throws IOException, a2.a {
        Map<d.a<?>, Object> a10 = dVar.a();
        f.a I = f.I();
        for (Map.Entry next : a10.entrySet()) {
            I.q(((d.a) next.getKey()).a(), f(next.getValue()));
        }
        ((f) I.build()).i(outputStream);
        return Unit.f39065a;
    }
}
