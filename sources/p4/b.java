package p4;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;
import l4.c;
import l4.k0;
import x4.f;
import x4.l;

public class b {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f13537e = new Object();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Context f13538a;

    /* renamed from: b  reason: collision with root package name */
    private final String f13539b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private c f13540c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, k0> f13541d;

    public b(Drawable.Callback callback, String str, c cVar, Map<String, k0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f13539b = str;
        } else {
            this.f13539b = str + '/';
        }
        this.f13541d = map;
        d(cVar);
        if (!(callback instanceof View)) {
            this.f13538a = null;
        } else {
            this.f13538a = ((View) callback).getContext().getApplicationContext();
        }
    }

    private Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (f13537e) {
            this.f13541d.get(str).f(bitmap);
        }
        return bitmap;
    }

    @Nullable
    public Bitmap a(String str) {
        k0 k0Var = this.f13541d.get(str);
        if (k0Var == null) {
            return null;
        }
        Bitmap a10 = k0Var.a();
        if (a10 != null) {
            return a10;
        }
        c cVar = this.f13540c;
        if (cVar != null) {
            Bitmap a11 = cVar.a(k0Var);
            if (a11 != null) {
                c(str, a11);
            }
            return a11;
        }
        Context context = this.f13538a;
        if (context == null) {
            return null;
        }
        String b10 = k0Var.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!b10.startsWith("data:") || b10.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.f13539b)) {
                    AssetManager assets = context.getAssets();
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(this.f13539b + b10), (Rect) null, options);
                        if (decodeStream != null) {
                            return c(str, l.l(decodeStream, k0Var.e(), k0Var.c()));
                        }
                        f.c("Decoded image `" + str + "` is null.");
                        return null;
                    } catch (IllegalArgumentException e10) {
                        f.d("Unable to decode image `" + str + "`.", e10);
                        return null;
                    }
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException e11) {
                f.d("Unable to open asset.", e11);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(b10.substring(b10.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e12) {
                f.d("data URL did not have correct base64 format.", e12);
                return null;
            }
        }
    }

    public boolean b(Context context) {
        if (this.f13538a instanceof Application) {
            context = context.getApplicationContext();
        }
        if (context == this.f13538a) {
            return true;
        }
        return false;
    }

    public void d(@Nullable c cVar) {
        this.f13540c = cVar;
    }
}
