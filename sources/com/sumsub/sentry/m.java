package com.sumsub.sentry;

import bo.d;
import com.google.android.gms.ads.RequestConfiguration;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.log.c;
import com.sumsub.sns.core.common.u;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import wn.n;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0005\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\b¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0007\u001a\u00020\u0004H\b¢\u0006\u0004\b\u0005\u0010\bJ\u0016\u0010\u0005\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sentry/m;", "", "T", "obj", "", "a", "(Ljava/lang/Object;)Ljava/lang/String;", "data", "(Ljava/lang/String;)Ljava/lang/Object;", "Lcom/sumsub/sentry/v;", "envelope", "Ljava/io/OutputStream;", "outputStream", "", "Lzn/a;", "b", "Lzn/a;", "json", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f32910a = new m();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f32911b = u.a();

    private m() {
    }

    public final void a(@NotNull v vVar, @NotNull OutputStream outputStream) {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), WebComponentsConstants.UTF_8));
        try {
            w a10 = vVar.a();
            a a11 = f32911b;
            bufferedWriter.write(a11.c(n.c(a11.a(), n0.n(w.class)), a10));
            bufferedWriter.write("\n");
            for (x xVar : vVar.b()) {
                y b10 = xVar.b();
                a a12 = f32911b;
                bufferedWriter.write(a12.c(n.c(a12.a(), n0.n(y.class)), b10));
                bufferedWriter.write("\n");
                bufferedWriter.flush();
                outputStream.write(xVar.a());
                bufferedWriter.write("\n");
            }
            bufferedWriter.flush();
        } catch (Exception e10) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a13 = c.a(f32910a);
            wg.a.b(aVar, a13, "Failed to serialize item: " + xVar + 10 + e10, (Throwable) null, 4, (Object) null);
        } catch (Throwable th2) {
            bufferedWriter.flush();
            throw th2;
        }
    }

    public final /* synthetic */ <T> String a(T t10) {
        a a10 = f32911b;
        d a11 = a10.a();
        Intrinsics.f(6, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return a10.c(n.c(a11, (p) null), t10);
    }

    public final /* synthetic */ <T> T a(String str) {
        a a10 = f32911b;
        d a11 = a10.a();
        Intrinsics.f(6, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return a10.b(n.c(a11, (p) null), str);
    }
}
