package l4;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import q4.e;
import x4.f;
import x4.l;

public class j extends AppCompatImageView {

    /* renamed from: o  reason: collision with root package name */
    private static final String f11949o = j.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static final l0<Throwable> f11950p = new g();

    /* renamed from: a  reason: collision with root package name */
    private final l0<k> f11951a = new d(this);

    /* renamed from: b  reason: collision with root package name */
    private final l0<Throwable> f11952b = new c(this);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public l0<Throwable> f11953c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f11954d = 0;

    /* renamed from: e  reason: collision with root package name */
    private final j0 f11955e = new j0();

    /* renamed from: f  reason: collision with root package name */
    private String f11956f;

    /* renamed from: g  reason: collision with root package name */
    private int f11957g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11958h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f11959i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11960j = true;

    /* renamed from: k  reason: collision with root package name */
    private final Set<b> f11961k = new HashSet();

    /* renamed from: l  reason: collision with root package name */
    private final Set<n0> f11962l = new HashSet();
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private r0<k> f11963m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private k f11964n;

    private static class a extends View.BaseSavedState {
        public static final Parcelable.Creator<a> CREATOR = new C0160a();

        /* renamed from: a  reason: collision with root package name */
        String f11965a;

        /* renamed from: b  reason: collision with root package name */
        int f11966b;

        /* renamed from: c  reason: collision with root package name */
        float f11967c;

        /* renamed from: d  reason: collision with root package name */
        boolean f11968d;

        /* renamed from: e  reason: collision with root package name */
        String f11969e;

        /* renamed from: f  reason: collision with root package name */
        int f11970f;

        /* renamed from: g  reason: collision with root package name */
        int f11971g;

        /* renamed from: l4.j$a$a  reason: collision with other inner class name */
        class C0160a implements Parcelable.Creator<a> {
            C0160a() {
            }

            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel, (i) null);
            }

            /* renamed from: b */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        /* synthetic */ a(Parcel parcel, i iVar) {
            this(parcel);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f11965a);
            parcel.writeFloat(this.f11967c);
            parcel.writeInt(this.f11968d ? 1 : 0);
            parcel.writeString(this.f11969e);
            parcel.writeInt(this.f11970f);
            parcel.writeInt(this.f11971g);
        }

        a(Parcelable parcelable) {
            super(parcelable);
        }

        private a(Parcel parcel) {
            super(parcel);
            this.f11965a = parcel.readString();
            this.f11967c = parcel.readFloat();
            this.f11968d = parcel.readInt() != 1 ? false : true;
            this.f11969e = parcel.readString();
            this.f11970f = parcel.readInt();
            this.f11971g = parcel.readInt();
        }
    }

    private enum b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    private static class c implements l0<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<j> f11972a;

        public c(j jVar) {
            this.f11972a = new WeakReference<>(jVar);
        }

        /* renamed from: a */
        public void onResult(Throwable th2) {
            l0 l0Var;
            j jVar = this.f11972a.get();
            if (jVar != null) {
                if (jVar.f11954d != 0) {
                    jVar.setImageResource(jVar.f11954d);
                }
                if (jVar.f11953c == null) {
                    l0Var = j.f11950p;
                } else {
                    l0Var = jVar.f11953c;
                }
                l0Var.onResult(th2);
            }
        }
    }

    private static class d implements l0<k> {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<j> f11973a;

        public d(j jVar) {
            this.f11973a = new WeakReference<>(jVar);
        }

        /* renamed from: a */
        public void onResult(k kVar) {
            j jVar = this.f11973a.get();
            if (jVar != null) {
                jVar.setComposition(kVar);
            }
        }
    }

    public j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        q(attributeSet, u0.lottieAnimationViewStyle);
    }

    private void A() {
        boolean r10 = r();
        setImageDrawable((Drawable) null);
        setImageDrawable(this.f11955e);
        if (r10) {
            this.f11955e.x0();
        }
    }

    private void C(float f10, boolean z10) {
        if (z10) {
            this.f11961k.add(b.SET_PROGRESS);
        }
        this.f11955e.V0(f10);
    }

    private void l() {
        r0<k> r0Var = this.f11963m;
        if (r0Var != null) {
            r0Var.j(this.f11951a);
            this.f11963m.i(this.f11952b);
        }
    }

    private void m() {
        this.f11964n = null;
        this.f11955e.u();
    }

    private r0<k> o(String str) {
        if (isInEditMode()) {
            return new r0<>(new h(this, str), true);
        }
        if (this.f11960j) {
            return t.k(getContext(), str);
        }
        return t.l(getContext(), str, (String) null);
    }

    private r0<k> p(int i10) {
        if (isInEditMode()) {
            return new r0<>(new f(this, i10), true);
        }
        if (this.f11960j) {
            return t.t(getContext(), i10);
        }
        return t.u(getContext(), i10, (String) null);
    }

    private void q(@Nullable AttributeSet attributeSet, int i10) {
        String string;
        boolean z10 = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, v0.f12085a, i10, 0);
        this.f11960j = obtainStyledAttributes.getBoolean(v0.f12088d, true);
        int i11 = v0.f12099o;
        boolean hasValue = obtainStyledAttributes.hasValue(i11);
        int i12 = v0.f12094j;
        boolean hasValue2 = obtainStyledAttributes.hasValue(i12);
        int i13 = v0.f12104t;
        boolean hasValue3 = obtainStyledAttributes.hasValue(i13);
        if (!hasValue || !hasValue2) {
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(i11, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(i12);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(i13)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(v0.f12093i, 0));
            if (obtainStyledAttributes.getBoolean(v0.f12087c, false)) {
                this.f11959i = true;
            }
            if (obtainStyledAttributes.getBoolean(v0.f12097m, false)) {
                this.f11955e.X0(-1);
            }
            int i14 = v0.f12102r;
            if (obtainStyledAttributes.hasValue(i14)) {
                setRepeatMode(obtainStyledAttributes.getInt(i14, 1));
            }
            int i15 = v0.f12101q;
            if (obtainStyledAttributes.hasValue(i15)) {
                setRepeatCount(obtainStyledAttributes.getInt(i15, -1));
            }
            int i16 = v0.f12103s;
            if (obtainStyledAttributes.hasValue(i16)) {
                setSpeed(obtainStyledAttributes.getFloat(i16, 1.0f));
            }
            int i17 = v0.f12089e;
            if (obtainStyledAttributes.hasValue(i17)) {
                setClipToCompositionBounds(obtainStyledAttributes.getBoolean(i17, true));
            }
            int i18 = v0.f12091g;
            if (obtainStyledAttributes.hasValue(i18)) {
                setDefaultFontFileExtension(obtainStyledAttributes.getString(i18));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(v0.f12096l));
            int i19 = v0.f12098n;
            C(obtainStyledAttributes.getFloat(i19, 0.0f), obtainStyledAttributes.hasValue(i19));
            n(obtainStyledAttributes.getBoolean(v0.f12092h, false));
            int i20 = v0.f12090f;
            if (obtainStyledAttributes.hasValue(i20)) {
                x0 x0Var = new x0(d0.a.a(getContext(), obtainStyledAttributes.getResourceId(i20, -1)).getDefaultColor());
                j(new e("**"), o0.K, new y4.c(x0Var));
            }
            int i21 = v0.f12100p;
            if (obtainStyledAttributes.hasValue(i21)) {
                w0 w0Var = w0.AUTOMATIC;
                int i22 = obtainStyledAttributes.getInt(i21, w0Var.ordinal());
                if (i22 >= w0.values().length) {
                    i22 = w0Var.ordinal();
                }
                setRenderMode(w0.values()[i22]);
            }
            int i23 = v0.f12086b;
            if (obtainStyledAttributes.hasValue(i23)) {
                a aVar = a.AUTOMATIC;
                int i24 = obtainStyledAttributes.getInt(i23, aVar.ordinal());
                if (i24 >= w0.values().length) {
                    i24 = aVar.ordinal();
                }
                setAsyncUpdates(a.values()[i24]);
            }
            setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(v0.f12095k, false));
            int i25 = v0.f12105u;
            if (obtainStyledAttributes.hasValue(i25)) {
                setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(i25, false));
            }
            obtainStyledAttributes.recycle();
            j0 j0Var = this.f11955e;
            if (l.f(getContext()) != 0.0f) {
                z10 = true;
            }
            j0Var.b1(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ p0 s(String str) throws Exception {
        if (this.f11960j) {
            return t.m(getContext(), str);
        }
        return t.n(getContext(), str, (String) null);
    }

    private void setCompositionTask(r0<k> r0Var) {
        this.f11961k.add(b.SET_ANIMATION);
        m();
        l();
        this.f11963m = r0Var.d(this.f11951a).c(this.f11952b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ p0 t(int i10) throws Exception {
        if (this.f11960j) {
            return t.v(getContext(), i10);
        }
        return t.w(getContext(), i10, (String) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u(Throwable th2) {
        if (l.k(th2)) {
            f.d("Unable to load composition.", th2);
            return;
        }
        throw new IllegalStateException("Unable to parse composition", th2);
    }

    public void B(int i10, int i11) {
        this.f11955e.O0(i10, i11);
    }

    public a getAsyncUpdates() {
        return this.f11955e.E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f11955e.F();
    }

    public boolean getClipToCompositionBounds() {
        return this.f11955e.H();
    }

    @Nullable
    public k getComposition() {
        return this.f11964n;
    }

    public long getDuration() {
        k kVar = this.f11964n;
        if (kVar != null) {
            return (long) kVar.d();
        }
        return 0;
    }

    public int getFrame() {
        return this.f11955e.L();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f11955e.N();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f11955e.P();
    }

    public float getMaxFrame() {
        return this.f11955e.Q();
    }

    public float getMinFrame() {
        return this.f11955e.R();
    }

    @Nullable
    public t0 getPerformanceTracker() {
        return this.f11955e.S();
    }

    public float getProgress() {
        return this.f11955e.T();
    }

    public w0 getRenderMode() {
        return this.f11955e.U();
    }

    public int getRepeatCount() {
        return this.f11955e.V();
    }

    public int getRepeatMode() {
        return this.f11955e.W();
    }

    public float getSpeed() {
        return this.f11955e.X();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.f11955e.p(animatorListener);
    }

    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof j0) && ((j0) drawable).U() == w0.SOFTWARE) {
            this.f11955e.invalidateSelf();
        }
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        j0 j0Var = this.f11955e;
        if (drawable2 == j0Var) {
            super.invalidateDrawable(j0Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public <T> void j(e eVar, T t10, y4.c<T> cVar) {
        this.f11955e.q(eVar, t10, cVar);
    }

    public void k() {
        this.f11961k.add(b.PLAY_OPTION);
        this.f11955e.t();
    }

    public void n(boolean z10) {
        this.f11955e.z(z10);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.f11959i) {
            this.f11955e.u0();
        }
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f11956f = aVar.f11965a;
        Set<b> set = this.f11961k;
        b bVar = b.SET_ANIMATION;
        if (!set.contains(bVar) && !TextUtils.isEmpty(this.f11956f)) {
            setAnimation(this.f11956f);
        }
        this.f11957g = aVar.f11966b;
        if (!this.f11961k.contains(bVar) && (i10 = this.f11957g) != 0) {
            setAnimation(i10);
        }
        if (!this.f11961k.contains(b.SET_PROGRESS)) {
            C(aVar.f11967c, false);
        }
        if (!this.f11961k.contains(b.PLAY_OPTION) && aVar.f11968d) {
            w();
        }
        if (!this.f11961k.contains(b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(aVar.f11969e);
        }
        if (!this.f11961k.contains(b.SET_REPEAT_MODE)) {
            setRepeatMode(aVar.f11970f);
        }
        if (!this.f11961k.contains(b.SET_REPEAT_COUNT)) {
            setRepeatCount(aVar.f11971g);
        }
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f11965a = this.f11956f;
        aVar.f11966b = this.f11957g;
        aVar.f11967c = this.f11955e.T();
        aVar.f11968d = this.f11955e.c0();
        aVar.f11969e = this.f11955e.N();
        aVar.f11970f = this.f11955e.W();
        aVar.f11971g = this.f11955e.V();
        return aVar;
    }

    public boolean r() {
        return this.f11955e.b0();
    }

    public void setAnimation(int i10) {
        this.f11957g = i10;
        this.f11956f = null;
        setCompositionTask(p(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        z(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        r0<k> r0Var;
        if (this.f11960j) {
            r0Var = t.x(getContext(), str);
        } else {
            r0Var = t.y(getContext(), str, (String) null);
        }
        setCompositionTask(r0Var);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f11955e.z0(z10);
    }

    public void setAsyncUpdates(a aVar) {
        this.f11955e.A0(aVar);
    }

    public void setCacheComposition(boolean z10) {
        this.f11960j = z10;
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f11955e.B0(z10);
    }

    public void setComposition(@NonNull k kVar) {
        if (e.f11925a) {
            String str = f11949o;
            Log.v(str, "Set Composition \n" + kVar);
        }
        this.f11955e.setCallback(this);
        this.f11964n = kVar;
        this.f11958h = true;
        boolean C0 = this.f11955e.C0(kVar);
        this.f11958h = false;
        if (getDrawable() != this.f11955e || C0) {
            if (!C0) {
                A();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            for (n0 a10 : this.f11962l) {
                a10.a(kVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f11955e.D0(str);
    }

    public void setFailureListener(@Nullable l0<Throwable> l0Var) {
        this.f11953c = l0Var;
    }

    public void setFallbackResource(int i10) {
        this.f11954d = i10;
    }

    public void setFontAssetDelegate(b bVar) {
        this.f11955e.E0(bVar);
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        this.f11955e.F0(map);
    }

    public void setFrame(int i10) {
        this.f11955e.G0(i10);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f11955e.H0(z10);
    }

    public void setImageAssetDelegate(c cVar) {
        this.f11955e.I0(cVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f11955e.J0(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        l();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        l();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i10) {
        l();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f11955e.K0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f11955e.L0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f11955e.N0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f11955e.P0(str);
    }

    public void setMinFrame(int i10) {
        this.f11955e.Q0(i10);
    }

    public void setMinProgress(float f10) {
        this.f11955e.S0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f11955e.T0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f11955e.U0(z10);
    }

    public void setProgress(float f10) {
        C(f10, true);
    }

    public void setRenderMode(w0 w0Var) {
        this.f11955e.W0(w0Var);
    }

    public void setRepeatCount(int i10) {
        this.f11961k.add(b.SET_REPEAT_COUNT);
        this.f11955e.X0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f11961k.add(b.SET_REPEAT_MODE);
        this.f11955e.Y0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f11955e.Z0(z10);
    }

    public void setSpeed(float f10) {
        this.f11955e.a1(f10);
    }

    public void setTextDelegate(y0 y0Var) {
        this.f11955e.c1(y0Var);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f11955e.d1(z10);
    }

    public void unscheduleDrawable(Drawable drawable) {
        j0 j0Var;
        if (!this.f11958h && drawable == (j0Var = this.f11955e) && j0Var.b0()) {
            v();
        } else if (!this.f11958h && (drawable instanceof j0)) {
            j0 j0Var2 = (j0) drawable;
            if (j0Var2.b0()) {
                j0Var2.t0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void v() {
        this.f11959i = false;
        this.f11955e.t0();
    }

    public void w() {
        this.f11961k.add(b.PLAY_OPTION);
        this.f11955e.u0();
    }

    public void x() {
        this.f11961k.add(b.PLAY_OPTION);
        this.f11955e.x0();
    }

    public void y(InputStream inputStream, @Nullable String str) {
        setCompositionTask(t.o(inputStream, str));
    }

    public void z(String str, @Nullable String str2) {
        y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f11955e.M0(str);
    }

    public void setMinFrame(String str) {
        this.f11955e.R0(str);
    }

    public void setAnimation(String str) {
        this.f11956f = str;
        this.f11957g = 0;
        setCompositionTask(o(str));
    }
}
