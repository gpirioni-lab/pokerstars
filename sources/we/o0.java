package we;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.l1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.squareup.picasso.e;
import com.squareup.picasso.u;
import com.squareup.picasso.y;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import tf.z;

public final class o0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o0 f28741a = new o0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f28742b = {k1.gi_loader_poker_01, k1.gi_loader_poker_02, k1.gi_loader_poker_03, k1.gi_loader_poker_04, k1.gi_loader_poker_05};
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f28743c = {k1.gi_loader_poker_wide_01, k1.gi_loader_poker_wide_02, k1.gi_loader_poker_wide_03, k1.gi_loader_poker_wide_04, k1.gi_loader_poker_wide_05};
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Random f28744d = new Random();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Integer> f28745e = new HashMap();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Integer> f28746f = new HashMap();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Map<String, Integer> f28747g = new HashMap();

    public static final class a extends e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28748a;

        a(String str) {
            this.f28748a = str;
        }

        public void onError(Exception exc) {
            o0.k(exc, this.f28748a);
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28749l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f28749l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28749l;
            return "MPUI " + str;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28750l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f28750l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28750l;
            return "MPUI - " + str;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m0<String> f28751l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(m0<String> m0Var) {
            super(0);
            this.f28751l = m0Var;
        }

        @NotNull
        public final String invoke() {
            T t10 = this.f28751l.f39149a;
            return "Mf - resolveIcon: unable to find: " + t10;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f28752l = new e();

        e() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Mf - Invalid URL value. Can not be used with Picasso. Fix your code";
        }
    }

    public static final class f extends e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f28753a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28754b;

        f(Function1<? super Boolean, Unit> function1, String str) {
            this.f28753a = function1;
            this.f28754b = str;
        }

        public void onError(Exception exc) {
            Function1<Boolean, Unit> function1 = this.f28753a;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            String str = this.f28754b;
            d1.g(exc, "MPUI - failed to load image: " + str);
        }

        public void onSuccess() {
            Function1<Boolean, Unit> function1 = this.f28753a;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        }
    }

    private o0() {
    }

    public static final int b() {
        return c((Long) null);
    }

    public static final int c(Long l10) {
        long j10;
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = f28744d.nextLong();
        }
        int abs = Math.abs((int) j10);
        int[] iArr = f28742b;
        return iArr[abs % iArr.length];
    }

    public static final int d(String str) {
        boolean z10;
        int i10;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = f28744d.nextInt();
        } else {
            i10 = str.hashCode();
        }
        int abs = Math.abs(i10);
        int[] iArr = f28742b;
        return iArr[abs % iArr.length];
    }

    @NotNull
    public static e.a e(@NotNull String str) {
        return new a(str);
    }

    @NotNull
    public static final y h(String str) {
        o0 o0Var = f28741a;
        return u.i().p(o0Var.t(o0Var.q(str)));
    }

    public static final void i(ImageView imageView, String str, int i10) {
        if (imageView == null) {
            return;
        }
        if (str == null) {
            imageView.setImageResource(i10);
        } else if (r.R(str, "&", false, 2, (Object) null)) {
            imageView.setImageResource(m(str));
        } else if (r.R(str, "http", false, 2, (Object) null)) {
            y h10 = h(str);
            if (!(i10 == 0 || i10 == -1)) {
                h10.r(i10);
            }
            h10.l(imageView, e(str));
        } else {
            imageView.setImageResource(i10);
        }
    }

    public static /* synthetic */ void j(ImageView imageView, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        i(imageView, str, i10);
    }

    public static final void k(Throwable th2, String str) {
        String str2;
        if (th2 != null) {
            str2 = "\nError: " + th2.getClass() + " - " + th2.getMessage();
        } else {
            str2 = "";
        }
        String str3 = "failed to load image: " + str + str2;
        a3 a3Var = a3.f30956a;
        o0 o0Var = f28741a;
        a3.R(a3Var, o0Var, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(str3), 7, (Object) null);
        a3.J(a3Var, o0Var, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(str3), 7, (Object) null);
        if (b2.h("logImageFailedLoading")) {
            d1.g(th2, str);
        }
    }

    @NotNull
    public static final y l(String str) {
        o0 o0Var = f28741a;
        String t10 = o0Var.t(o0Var.q(str));
        u i10 = u.i();
        i10.l(t10);
        return i10.p(t10).v(t10);
    }

    public static final int m(@NotNull String str) {
        return n(str);
    }

    public static final int n(@NotNull String str) {
        m0 m0Var = new m0();
        m0Var.f39149a = str;
        if (r.R(str, "&", false, 2, (Object) null)) {
            m0Var.f39149a = ((String) m0Var.f39149a).substring(1);
        }
        if (r.A((String) m0Var.f39149a, ".jpg", false, 2, (Object) null)) {
            T t10 = m0Var.f39149a;
            m0Var.f39149a = u.B1((String) t10, ((String) t10).length() - 4);
        }
        Context y02 = f0.y0();
        Resources resources = y02.getResources();
        String packageName = y02.getPackageName();
        Map<String, Integer> map = f28745e;
        T t11 = m0Var.f39149a;
        Integer num = map.get(t11);
        if (num == null) {
            num = Integer.valueOf(resources.getIdentifier((String) m0Var.f39149a, "drawable", packageName));
            map.put(t11, num);
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            Map<String, Integer> map2 = f28746f;
            T t12 = m0Var.f39149a;
            Integer num2 = map2.get(t12);
            if (num2 == null) {
                num2 = Integer.valueOf(resources.getIdentifier((String) m0Var.f39149a, "mipmap", packageName));
                map2.put(t12, num2);
            }
            intValue = num2.intValue();
        }
        if (intValue != 0) {
            return intValue;
        }
        a3.F(a3.f30956a, f28741a, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(m0Var), 7, (Object) null);
        return k1.ic_casino;
    }

    public static final int o(@NotNull String str) {
        if (!(q.f39874p0.c() instanceof z) || !l1.h()) {
            return m(str);
        }
        return n("&logo_psc_compacted_us");
    }

    public static final int p(@NotNull String str) {
        if (MfRAMService.R1().a7()) {
            if (Intrinsics.a(str, "&intro_animation_landscape")) {
                str = "&intro_animation_landscape_vegas";
            } else if (Intrinsics.a(str, "&intro_animation_portrait")) {
                str = "&intro_animation_portrait_vegas";
            }
        }
        if (r.R(str, "&", false, 2, (Object) null)) {
            str = str.substring(1);
        }
        if (r.A(str, ".mp4", false, 2, (Object) null)) {
            str = u.B1(str, str.length() - 4);
        }
        Context y02 = f0.y0();
        Resources resources = y02.getResources();
        String packageName = y02.getPackageName();
        Map<String, Integer> map = f28747g;
        Integer num = map.get(str);
        if (num == null) {
            num = Integer.valueOf(resources.getIdentifier(str, "raw", packageName));
            map.put(str, num);
        }
        return num.intValue();
    }

    public static /* synthetic */ void s(o0 o0Var, ImageView imageView, String str, int i10, Function1 function1, int i11, boolean z10, boolean z11, int i12, Object obj) {
        o0Var.r(imageView, str, i10, (i12 & 8) != 0 ? null : function1, (i12 & 16) != 0 ? 17 : i11, (i12 & 32) != 0 ? false : z10, (i12 & 64) != 0 ? true : z11);
    }

    private final String t(String str) {
        return UrlUtils.safeParseUri("IconUtils", str).buildUpon().appendQueryParameter("ng_cbn", MfLobbyService.n1().W0()).build().toString();
    }

    @NotNull
    public final Bitmap a(@NotNull Bitmap bitmap) {
        Bitmap bitmap2;
        int i10;
        if (bitmap.getWidth() > bitmap.getHeight()) {
            bitmap2 = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        } else {
            bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getWidth(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (bitmap.getWidth() > bitmap.getHeight()) {
            i10 = bitmap.getHeight();
        } else {
            i10 = bitmap.getWidth();
        }
        float f10 = ((float) i10) / 2.0f;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawCircle(f10, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmap2;
    }

    public final int f(Long l10) {
        long j10;
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = f28744d.nextLong();
        }
        int abs = Math.abs((int) j10);
        int[] iArr = f28743c;
        return iArr[abs % iArr.length];
    }

    public final int g(String str) {
        int i10;
        if (str == null || !p1.u(str)) {
            i10 = f28744d.nextInt();
        } else {
            i10 = str.hashCode();
        }
        int abs = Math.abs(i10);
        int[] iArr = f28743c;
        return iArr[abs % iArr.length];
    }

    @NotNull
    @VisibleForTesting
    public final String q(String str) {
        boolean z10;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return str;
        }
        a3.F(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, e.f28752l, 7, (Object) null);
        return "https://hope.98FE4C00B45F4B3FB2062DFC0A59F03E/mak.png";
    }

    public final void r(ImageView imageView, String str, int i10, Function1<? super Boolean, Unit> function1, int i11, boolean z10, boolean z11) {
        y yVar;
        if (imageView == null) {
            return;
        }
        if (str != null && Intrinsics.a(str, imageView.getTag()) && !z10) {
            return;
        }
        if (p1.u(str)) {
            Drawable drawable = imageView.getDrawable();
            if (z10) {
                yVar = l(str);
            } else {
                yVar = h(str);
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width <= 0 || height <= 0) {
                yVar.g();
            } else {
                yVar.t(width, height);
            }
            f fVar = new f(function1, str);
            if (z11) {
                yVar.b(i11).r(i10).l(imageView, fVar);
            } else if (drawable == null || !z10) {
                yVar.r(i10).l(imageView, fVar);
            } else {
                yVar.s(drawable).l(imageView, fVar);
            }
            imageView.setTag(str);
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(i10);
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
