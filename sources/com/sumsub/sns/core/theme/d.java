package com.sumsub.sns.core.theme;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import androidx.core.content.res.h;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.log.c;
import com.sumsub.sns.core.theme.b;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\u0007J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR@\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017RD\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0007\u0010\u0017RD\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R@\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00112\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/theme/d;", "Lcom/sumsub/sns/core/theme/SNSCustomizationTheme;", "Landroid/content/Context;", "context", "Lcom/sumsub/sns/core/theme/b$c;", "element", "Landroid/graphics/Bitmap;", "a", "", "name", "Landroid/content/res/AssetManager;", "assetManager", "file", "", "Lcom/sumsub/sns/core/theme/SNSCustomizationFileFormat;", "Lcom/sumsub/sns/core/theme/SNSCustomizationFileFormat;", "format", "", "Lcom/sumsub/sns/core/theme/b$g;", "<set-?>", "b", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "typography", "Lcom/sumsub/sns/core/theme/b$a;", "c", "colors", "Lcom/sumsub/sns/core/theme/b;", "metrics", "e", "images", "f", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class d implements SNSCustomizationTheme {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f34788f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SNSCustomizationFileFormat f34789a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, b.g> f34790b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, b.a> f34791c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, ? extends b> f34792d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, ? extends b> f34793e;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/theme/d$a;", "", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f34794a;

        static {
            int[] iArr = new int[SNSCustomizationFileFormat.values().length];
            iArr[SNSCustomizationFileFormat.CORDOVA.ordinal()] = 1;
            iArr[SNSCustomizationFileFormat.REACT_NATIVE.ordinal()] = 2;
            iArr[SNSCustomizationFileFormat.FLUTTER.ordinal()] = 3;
            iArr[SNSCustomizationFileFormat.NATIVE.ordinal()] = 4;
            f34794a = iArr;
        }
    }

    public final Map<String, b.a> a() {
        return this.f34791c;
    }

    public final Map<String, b> b() {
        return this.f34793e;
    }

    public final Map<String, b> c() {
        return this.f34792d;
    }

    public final Map<String, b.g> d() {
        return this.f34790b;
    }

    @SuppressLint({"DiscouragedApi"})
    public final void a(@NotNull Context context) {
        String str;
        Collection<? extends b> values;
        Bitmap bitmap;
        Collection<b.g> values2;
        Collection<? extends b> values3;
        Collection<b.g> values4;
        int i10 = b.f34794a[this.f34789a.ordinal()];
        if (i10 == 1 || i10 == 2) {
            str = "";
        } else if (i10 == 3) {
            str = "flutter_assets/";
        } else if (i10 != 4) {
            throw new r();
        } else {
            return;
        }
        SNSCustomizationFileFormat sNSCustomizationFileFormat = this.f34789a;
        if (sNSCustomizationFileFormat == SNSCustomizationFileFormat.CORDOVA || sNSCustomizationFileFormat == SNSCustomizationFileFormat.FLUTTER) {
            Map<String, b.g> map = this.f34790b;
            if (!(map == null || (values2 = map.values()) == null)) {
                for (b.g gVar : values2) {
                    try {
                        wg.a.a(com.sumsub.log.a.f32454a, c.a(this), "Loading typeface " + gVar.f(), (Throwable) null, 4, (Object) null);
                        gVar.a(Typeface.createFromAsset(context.getResources().getAssets(), str + gVar.f()));
                    } catch (Exception e10) {
                        com.sumsub.log.a.f32454a.e(c.a(this), "", e10);
                    }
                }
            }
            Map<String, ? extends b> map2 = this.f34793e;
            if (map2 != null && (values = map2.values()) != null) {
                for (b bVar : values) {
                    Bitmap bitmap2 = null;
                    if (bVar instanceof b.c) {
                        b.c cVar = (b.c) bVar;
                        String f10 = cVar.f();
                        if (f10 != null) {
                            bitmap2 = a(context.getResources().getAssets(), f10);
                        }
                        cVar.a(bitmap2);
                    } else if (bVar instanceof b.d) {
                        for (b.c cVar2 : ((b.d) bVar).b().values()) {
                            String f11 = cVar2.f();
                            if (f11 != null) {
                                bitmap = a(context.getResources().getAssets(), f11);
                                Integer h10 = cVar2.h();
                                if ((h10 != null ? h10.intValue() : 1) > 1 && bitmap != null) {
                                    Integer h11 = cVar2.h();
                                    int intValue = h11 != null ? h11.intValue() : 1;
                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() * intValue, bitmap.getHeight() * intValue, true);
                                    bitmap.recycle();
                                    bitmap = createScaledBitmap;
                                }
                            } else {
                                bitmap = null;
                            }
                            cVar2.a(bitmap);
                        }
                    } else {
                        wg.a.a(com.sumsub.log.a.f32454a, c.a(this), "Theme: Invalid element in images: " + bVar, (Throwable) null, 4, (Object) null);
                    }
                }
            }
        } else if (sNSCustomizationFileFormat == SNSCustomizationFileFormat.REACT_NATIVE) {
            Map<String, b.g> map3 = this.f34790b;
            if (!(map3 == null || (values4 = map3.values()) == null)) {
                for (b.g gVar2 : values4) {
                    try {
                        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                        wg.a.a(aVar, c.a(this), "Loading typeface " + gVar2.f(), (Throwable) null, 4, (Object) null);
                        String a10 = a(gVar2.f());
                        wg.a.a(aVar, c.a(this), "filename=" + a10, (Throwable) null, 4, (Object) null);
                        int identifier = context.getResources().getIdentifier(a10, "raw", context.getPackageName());
                        wg.a.a(aVar, c.a(this), "resId=" + identifier, (Throwable) null, 4, (Object) null);
                        gVar2.a(h.h(context, identifier));
                    } catch (Exception e11) {
                        com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                        String a11 = c.a(this);
                        String message = e11.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        aVar2.e(a11, message, e11);
                    }
                }
            }
            Map<String, ? extends b> map4 = this.f34793e;
            if (map4 != null && (values3 = map4.values()) != null) {
                for (b bVar2 : values3) {
                    if (bVar2 instanceof b.c) {
                        b.c cVar3 = (b.c) bVar2;
                        cVar3.a(a(context, cVar3));
                    } else if (bVar2 instanceof b.d) {
                        for (b.c cVar4 : ((b.d) bVar2).b().values()) {
                            cVar4.a(a(context, cVar4));
                        }
                    } else {
                        wg.a.a(com.sumsub.log.a.f32454a, c.a(this), "Theme: Invalid element in images: " + bVar2, (Throwable) null, 4, (Object) null);
                    }
                }
            }
        }
    }

    @SuppressLint({"DiscouragedApi"})
    private final Bitmap a(Context context, b.c cVar) {
        String a10;
        Integer num = null;
        if (cVar.f() == null || (a10 = a(cVar.f())) == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(a10, "drawable", context.getPackageName());
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), identifier);
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a11 = c.a(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadRNImage: ");
        sb2.append(cVar);
        sb2.append(", filename: ");
        sb2.append(a10);
        sb2.append(", resId: ");
        sb2.append(identifier);
        sb2.append(", result=");
        sb2.append(decodeResource != null ? Integer.valueOf(decodeResource.getWidth()) : null);
        sb2.append('x');
        if (decodeResource != null) {
            num = Integer.valueOf(decodeResource.getHeight());
        }
        sb2.append(num);
        wg.a.a(aVar, a11, sb2.toString(), (Throwable) null, 4, (Object) null);
        return decodeResource;
    }

    private final String a(String str) {
        return s.l1(r.L(r.L(r.L(str, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, "", false, 4, (Object) null), "/", "_", false, 4, (Object) null), "-", "", false, 4, (Object) null), '.', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
    }

    private final Bitmap a(AssetManager assetManager, String str) {
        try {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.a(aVar, a10, "Loading image " + str, (Throwable) null, 4, (Object) null);
            return BitmapFactory.decodeStream(assetManager.open(str));
        } catch (Exception e10) {
            com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
            String a11 = c.a(this);
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            aVar2.d(a11, message, e10);
            return null;
        }
    }
}
