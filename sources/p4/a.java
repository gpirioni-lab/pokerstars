package p4;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import l4.b;
import q4.c;
import q4.i;
import x4.f;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final i<String> f13532a = new i<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<i<String>, Typeface> f13533b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Typeface> f13534c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final AssetManager f13535d;

    /* renamed from: e  reason: collision with root package name */
    private String f13536e = ".ttf";

    public a(Drawable.Callback callback, @Nullable b bVar) {
        if (!(callback instanceof View)) {
            f.c("LottieDrawable must be inside of a view for images to work.");
            this.f13535d = null;
            return;
        }
        this.f13535d = ((View) callback).getContext().getAssets();
    }

    private Typeface a(c cVar) {
        String a10 = cVar.a();
        Typeface typeface = this.f13534c.get(a10);
        if (typeface != null) {
            return typeface;
        }
        cVar.c();
        cVar.b();
        if (cVar.d() != null) {
            return cVar.d();
        }
        Typeface createFromAsset = Typeface.createFromAsset(this.f13535d, "fonts/" + a10 + this.f13536e);
        this.f13534c.put(a10, createFromAsset);
        return createFromAsset;
    }

    private Typeface e(Typeface typeface, String str) {
        int i10;
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        if (contains && contains2) {
            i10 = 3;
        } else if (contains) {
            i10 = 2;
        } else if (contains2) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (typeface.getStyle() == i10) {
            return typeface;
        }
        return Typeface.create(typeface, i10);
    }

    public Typeface b(c cVar) {
        this.f13532a.b(cVar.a(), cVar.c());
        Typeface typeface = this.f13533b.get(this.f13532a);
        if (typeface != null) {
            return typeface;
        }
        Typeface e10 = e(a(cVar), cVar.c());
        this.f13533b.put(this.f13532a, e10);
        return e10;
    }

    public void c(String str) {
        this.f13536e = str;
    }

    public void d(@Nullable b bVar) {
    }
}
