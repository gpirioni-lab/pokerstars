package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.i;
import java.util.concurrent.Executor;

public class g {

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f4591a;

        /* renamed from: b  reason: collision with root package name */
        private final b[] f4592b;

        @Deprecated
        public a(int i10, @Nullable b[] bVarArr) {
            this.f4591a = i10;
            this.f4592b = bVarArr;
        }

        static a a(int i10, @Nullable b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] b() {
            return this.f4592b;
        }

        public int c() {
            return this.f4591a;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f4593a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4594b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4595c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f4596d;

        /* renamed from: e  reason: collision with root package name */
        private final int f4597e;

        @Deprecated
        public b(@NonNull Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f4593a = (Uri) i.g(uri);
            this.f4594b = i10;
            this.f4595c = i11;
            this.f4596d = z10;
            this.f4597e = i12;
        }

        static b a(@NonNull Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f4597e;
        }

        public int c() {
            return this.f4594b;
        }

        @NonNull
        public Uri d() {
            return this.f4593a;
        }

        public int e() {
            return this.f4595c;
        }

        public boolean f() {
            return this.f4596d;
        }
    }

    public static class c {
        public void a(int i10) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    @Nullable
    public static Typeface a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull b[] bVarArr) {
        return androidx.core.graphics.i.b(context, cancellationSignal, bVarArr, 0);
    }

    @NonNull
    public static a b(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull e eVar) throws PackageManager.NameNotFoundException {
        return d.e(context, eVar, cancellationSignal);
    }

    @Nullable
    public static Typeface c(@NonNull Context context, @NonNull e eVar, int i10, boolean z10, int i11, @NonNull Handler handler, @NonNull c cVar) {
        a aVar = new a(cVar, handler);
        if (z10) {
            return f.e(context, eVar, aVar, i10, i11);
        }
        return f.d(context, eVar, i10, (Executor) null, aVar);
    }
}
