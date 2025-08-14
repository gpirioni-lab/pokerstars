package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.u;

class m extends a<ImageView> {

    /* renamed from: m  reason: collision with root package name */
    e f32299m;

    m(u uVar, ImageView imageView, x xVar, int i10, int i11, int i12, Drawable drawable, String str, Object obj, e eVar, boolean z10) {
        super(uVar, imageView, xVar, i10, i11, i12, drawable, str, obj, z10);
        this.f32299m = eVar;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        super.a();
        if (this.f32299m != null) {
            this.f32299m = null;
        }
    }

    public void b(Bitmap bitmap, u.e eVar) {
        if (bitmap != null) {
            ImageView imageView = (ImageView) this.f32195c.get();
            if (imageView != null) {
                u uVar = this.f32193a;
                Bitmap bitmap2 = bitmap;
                u.e eVar2 = eVar;
                v.c(imageView, uVar.f32325e, bitmap2, eVar2, this.f32196d, uVar.f32333m);
                e eVar3 = this.f32299m;
                if (eVar3 != null) {
                    eVar3.onSuccess();
                    return;
                }
                return;
            }
            return;
        }
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }

    public void c(Exception exc) {
        ImageView imageView = (ImageView) this.f32195c.get();
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).stop();
            }
            int i10 = this.f32199g;
            if (i10 != 0) {
                imageView.setImageResource(i10);
            } else {
                Drawable drawable2 = this.f32200h;
                if (drawable2 != null) {
                    imageView.setImageDrawable(drawable2);
                }
            }
            e eVar = this.f32299m;
            if (eVar != null) {
                eVar.onError(exc);
            }
        }
    }
}
