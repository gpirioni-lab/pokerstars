package k4;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.j;
import d4.u;
import d4.w;
import f4.i;
import f4.l;
import g4.f;
import h4.c;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.r;
import z3.b;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u0018\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000\u001a\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b*\u0004\u0018\u00010\u000bH\u0000\u001a\u000e\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000eH\u0000\u001a\b\u0010\u0011\u001a\u00020\u0010H\u0000\"\"\u0010\u0015\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00168@X\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001e\u001a\u00020\b*\u00020\u001b8@X\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0018\u0010#\u001a\u00020 *\u00020\u001f8@X\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0018\u0010%\u001a\u00020 *\u00020\u001f8@X\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"\"\u0018\u0010(\u001a\u00020\u0010*\u00020\u001f8@X\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010-\u001a\u00020**\u00020)8@X\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u001a\u00101\u001a\u0004\u0018\u00010\b*\u00020.8@X\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0018\u00105\u001a\u00020 *\u0002028@X\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\",\u0010=\u001a\u0004\u0018\u000107*\u0002062\b\u00108\u001a\u0004\u0018\u0001078@@@X\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Ljava/io/Closeable;", "", "a", "Lkotlin/Function0;", "Lokhttp3/Call$Factory;", "initializer", "l", "Landroid/webkit/MimeTypeMap;", "", "url", "e", "Lokhttp3/Headers;", "kotlin.jvm.PlatformType", "n", "Lf4/l;", "m", "", "j", "Lokhttp3/Headers;", "getEMPTY_HEADERS", "()Lokhttp3/Headers;", "EMPTY_HEADERS", "Landroid/view/View;", "Ld4/w;", "g", "(Landroid/view/View;)Ld4/w;", "requestManager", "Lz3/b;", "b", "(Lz3/b;)Ljava/lang/String;", "emoji", "Landroid/graphics/drawable/Drawable;", "", "i", "(Landroid/graphics/drawable/Drawable;)I", "width", "d", "height", "k", "(Landroid/graphics/drawable/Drawable;)Z", "isVector", "Landroid/widget/ImageView;", "Lg4/f;", "h", "(Landroid/widget/ImageView;)Lg4/f;", "scale", "Landroid/net/Uri;", "c", "(Landroid/net/Uri;)Ljava/lang/String;", "firstPathSegment", "Landroid/content/res/Configuration;", "f", "(Landroid/content/res/Configuration;)I", "nightMode", "Ld4/u;", "Lf4/i$a;", "value", "getMetadata", "(Ld4/u;)Lf4/i$a;", "o", "(Ld4/u;Lf4/i$a;)V", "metadata", "coil-base_release"}, k = 2, mv = {1, 4, 0})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Headers f11852a = new Headers.Builder().build();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lokhttp3/Call;", "kotlin.jvm.PlatformType", "it", "Lokhttp3/Request;", "newCall"}, k = 3, mv = {1, 4, 0})
    static final class a implements Call.Factory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f11853a;

        a(m mVar) {
            this.f11853a = mVar;
        }

        public final Call newCall(Request request) {
            return ((Call.Factory) this.f11853a.getValue()).newCall(request);
        }
    }

    public static final void a(@NotNull Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public static final String b(@NotNull b bVar) {
        int i10 = d.f11850a[bVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "🧠";
        }
        if (i10 == 3) {
            return "💾";
        }
        if (i10 == 4) {
            return "☁️ ";
        }
        throw new r();
    }

    public static final String c(@NotNull Uri uri) {
        return (String) z.j0(uri.getPathSegments());
    }

    public static final int d(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) (!(drawable instanceof BitmapDrawable) ? null : drawable);
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    public static final String e(@NotNull MimeTypeMap mimeTypeMap, String str) {
        boolean z10;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        return mimeTypeMap.getMimeTypeFromExtension(s.b1(s.d1(s.l1(s.l1(str, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null), '.', ""));
    }

    public static final int f(@NotNull Configuration configuration) {
        return configuration.uiMode & 48;
    }

    @NotNull
    public static final w g(@NotNull View view) {
        int i10 = w3.a.coil_request_manager;
        Object tag = view.getTag(i10);
        Object obj = null;
        if (!(tag instanceof w)) {
            tag = null;
        }
        w wVar = (w) tag;
        if (wVar == null) {
            synchronized (view) {
                Object tag2 = view.getTag(i10);
                if (tag2 instanceof w) {
                    obj = tag2;
                }
                w wVar2 = (w) obj;
                if (wVar2 != null) {
                    wVar = wVar2;
                } else {
                    wVar = new w();
                    view.addOnAttachStateChangeListener(wVar);
                    view.setTag(i10, wVar);
                }
            }
        }
        return wVar;
    }

    @NotNull
    public static final f h(@NotNull ImageView imageView) {
        int i10;
        ImageView.ScaleType scaleType = imageView.getScaleType();
        if (scaleType != null && ((i10 = d.f11851b[scaleType.ordinal()]) == 1 || i10 == 2 || i10 == 3 || i10 == 4)) {
            return f.FIT;
        }
        return f.FILL;
    }

    public static final int i(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) (!(drawable instanceof BitmapDrawable) ? null : drawable);
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    public static final boolean j() {
        return Intrinsics.a(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean k(@NotNull Drawable drawable) {
        return (drawable instanceof j) || (Build.VERSION.SDK_INT > 21 && (drawable instanceof VectorDrawable));
    }

    @NotNull
    public static final Call.Factory l(@NotNull Function0<? extends Call.Factory> function0) {
        return new a(o.a(function0));
    }

    @NotNull
    public static final l m(l lVar) {
        return lVar != null ? lVar : l.f11248b;
    }

    public static final Headers n(Headers headers) {
        return headers != null ? headers : f11852a;
    }

    public static final void o(@NotNull u uVar, i.a aVar) {
        View view;
        w g10;
        h4.b d10 = uVar.d();
        if (!(d10 instanceof c)) {
            d10 = null;
        }
        c cVar = (c) d10;
        if (cVar != null && (view = cVar.getView()) != null && (g10 = g(view)) != null) {
            g10.g(aVar);
        }
    }
}
