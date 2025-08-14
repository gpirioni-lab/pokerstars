package u4;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import l4.k;
import l4.p0;
import l4.t;
import x4.f;

public class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final g f15392a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f f15393b;

    public h(@Nullable g gVar, @NonNull f fVar) {
        this.f15392a = gVar;
        this.f15393b = fVar;
    }

    @Nullable
    private k a(Context context, @NonNull String str, @Nullable String str2) {
        g gVar;
        Pair<c, InputStream> a10;
        p0<k> p0Var;
        if (str2 == null || (gVar = this.f15392a) == null || (a10 = gVar.a(str)) == null) {
            return null;
        }
        c cVar = (c) a10.first;
        InputStream inputStream = (InputStream) a10.second;
        if (cVar == c.ZIP) {
            p0Var = t.z(context, new ZipInputStream(inputStream), str2);
        } else {
            p0Var = t.p(inputStream, str2);
        }
        if (p0Var.b() != null) {
            return p0Var.b();
        }
        return null;
    }

    @NonNull
    private p0<k> b(Context context, @NonNull String str, @Nullable String str2) {
        boolean z10;
        f.a("Fetching " + str);
        d dVar = null;
        try {
            dVar = this.f15393b.a(str);
            if (dVar.isSuccessful()) {
                p0<k> d10 = d(context, str, dVar.R(), dVar.N(), str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                if (d10.b() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                sb2.append(z10);
                f.a(sb2.toString());
                try {
                    dVar.close();
                } catch (IOException e10) {
                    f.d("LottieFetchResult close failed ", e10);
                }
                return d10;
            }
            p0<k> p0Var = new p0<>((Throwable) new IllegalArgumentException(dVar.A0()));
            try {
                dVar.close();
            } catch (IOException e11) {
                f.d("LottieFetchResult close failed ", e11);
            }
            return p0Var;
        } catch (Exception e12) {
            p0<k> p0Var2 = new p0<>((Throwable) e12);
            if (dVar != null) {
                try {
                    dVar.close();
                } catch (IOException e13) {
                    f.d("LottieFetchResult close failed ", e13);
                }
            }
            return p0Var2;
        } catch (Throwable th2) {
            if (dVar != null) {
                try {
                    dVar.close();
                } catch (IOException e14) {
                    f.d("LottieFetchResult close failed ", e14);
                }
            }
            throw th2;
        }
    }

    @NonNull
    private p0<k> d(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        p0<k> p0Var;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            f.a("Handling zip response.");
            c cVar2 = c.ZIP;
            p0Var = f(context, str, inputStream, str3);
            cVar = cVar2;
        } else {
            f.a("Received json response.");
            cVar = c.JSON;
            p0Var = e(str, inputStream, str3);
        }
        if (!(str3 == null || p0Var.b() == null || (gVar = this.f15392a) == null)) {
            gVar.f(str, cVar);
        }
        return p0Var;
    }

    @NonNull
    private p0<k> e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        g gVar;
        if (str2 == null || (gVar = this.f15392a) == null) {
            return t.p(inputStream, (String) null);
        }
        return t.p(new FileInputStream(gVar.g(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    @NonNull
    private p0<k> f(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        g gVar;
        if (str2 == null || (gVar = this.f15392a) == null) {
            return t.z(context, new ZipInputStream(inputStream), (String) null);
        }
        return t.z(context, new ZipInputStream(new FileInputStream(gVar.g(str, inputStream, c.ZIP))), str);
    }

    @NonNull
    public p0<k> c(Context context, @NonNull String str, @Nullable String str2) {
        k a10 = a(context, str, str2);
        if (a10 != null) {
            return new p0<>(a10);
        }
        f.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}
