package com.sumsub.sns.core.theme;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/theme/b;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "g", "Lcom/sumsub/sns/core/theme/b$a;", "Lcom/sumsub/sns/core/theme/b$b;", "Lcom/sumsub/sns/core/theme/b$c;", "Lcom/sumsub/sns/core/theme/b$d;", "Lcom/sumsub/sns/core/theme/b$e;", "Lcom/sumsub/sns/core/theme/b$f;", "Lcom/sumsub/sns/core/theme/b$g;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class b {

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/theme/b$a;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "dark", "b", "d", "light", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final Integer f34773a;

        /* renamed from: b  reason: collision with root package name */
        private final Integer f34774b;

        public final Integer c() {
            return this.f34773a;
        }

        public final Integer d() {
            return this.f34774b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f34773a, aVar.f34773a) && Intrinsics.a(this.f34774b, aVar.f34774b);
        }

        public int hashCode() {
            Integer num = this.f34773a;
            int i10 = 0;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.f34774b;
            if (num2 != null) {
                i10 = num2.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "Color(dark=" + this.f34773a + ", light=" + this.f34774b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/theme/b$b;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "value", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.theme.b$b  reason: collision with other inner class name */
    public static final class C0586b extends b {

        /* renamed from: a  reason: collision with root package name */
        private final Float f34775a;

        public final Float b() {
            return this.f34775a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0586b) && Intrinsics.a(this.f34775a, ((C0586b) obj).f34775a);
        }

        public int hashCode() {
            Float f10 = this.f34775a;
            if (f10 == null) {
                return 0;
            }
            return f10.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dimension(value=" + this.f34775a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\rR$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\n\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/theme/b$c;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "image", "b", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "scale", "c", "g", "rendering", "Landroid/graphics/Bitmap;", "d", "Landroid/graphics/Bitmap;", "e", "()Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "bitmap", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final String f34776a;

        /* renamed from: b  reason: collision with root package name */
        private final Integer f34777b;

        /* renamed from: c  reason: collision with root package name */
        private final String f34778c;

        /* renamed from: d  reason: collision with root package name */
        private Bitmap f34779d;

        public final void a(Bitmap bitmap) {
            this.f34779d = bitmap;
        }

        public final Bitmap e() {
            return this.f34779d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f34776a, cVar.f34776a) && Intrinsics.a(this.f34777b, cVar.f34777b) && Intrinsics.a(this.f34778c, cVar.f34778c) && Intrinsics.a(this.f34779d, cVar.f34779d);
        }

        public final String f() {
            return this.f34776a;
        }

        public final Integer h() {
            return this.f34777b;
        }

        public int hashCode() {
            String str = this.f34776a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.f34777b;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.f34778c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Bitmap bitmap = this.f34779d;
            if (bitmap != null) {
                i10 = bitmap.hashCode();
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            return "Image(image=" + this.f34776a + ", scale=" + this.f34777b + ", rendering=" + this.f34778c + ", bitmap=" + this.f34779d + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/theme/b$d;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lcom/sumsub/sns/core/theme/b$c;", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "images", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, c> f34780a;

        @NotNull
        public final Map<String, c> b() {
            return this.f34780a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.a(this.f34780a, ((d) obj).f34780a);
        }

        public int hashCode() {
            return this.f34780a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageList(images=" + this.f34780a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/theme/b$e;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/Float;", "d", "()Ljava/lang/Float;", "width", "b", "c", "height", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends b {

        /* renamed from: a  reason: collision with root package name */
        private final Float f34781a;

        /* renamed from: b  reason: collision with root package name */
        private final Float f34782b;

        public final Float c() {
            return this.f34782b;
        }

        public final Float d() {
            return this.f34781a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.a(this.f34781a, eVar.f34781a) && Intrinsics.a(this.f34782b, eVar.f34782b);
        }

        public int hashCode() {
            Float f10 = this.f34781a;
            int i10 = 0;
            int hashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
            Float f11 = this.f34782b;
            if (f11 != null) {
                i10 = f11.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "Size(width=" + this.f34781a + ", height=" + this.f34782b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/theme/b$f;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "value", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f34783a;

        @NotNull
        public final String b() {
            return this.f34783a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.a(this.f34783a, ((f) obj).f34783a);
        }

        public int hashCode() {
            return this.f34783a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Style(value=" + this.f34783a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\rR$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\n\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/theme/b$g;", "Lcom/sumsub/sns/core/theme/b;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "face", "b", "I", "g", "()I", "size", "c", "f", "filename", "Landroid/graphics/Typeface;", "d", "Landroid/graphics/Typeface;", "h", "()Landroid/graphics/Typeface;", "(Landroid/graphics/Typeface;)V", "typeface", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f34784a;

        /* renamed from: b  reason: collision with root package name */
        private final int f34785b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f34786c;

        /* renamed from: d  reason: collision with root package name */
        private Typeface f34787d;

        public final void a(Typeface typeface) {
            this.f34787d = typeface;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.a(this.f34784a, gVar.f34784a) && this.f34785b == gVar.f34785b && Intrinsics.a(this.f34786c, gVar.f34786c) && Intrinsics.a(this.f34787d, gVar.f34787d);
        }

        @NotNull
        public final String f() {
            return this.f34786c;
        }

        public final int g() {
            return this.f34785b;
        }

        public final Typeface h() {
            return this.f34787d;
        }

        public int hashCode() {
            int hashCode = ((((this.f34784a.hashCode() * 31) + this.f34785b) * 31) + this.f34786c.hashCode()) * 31;
            Typeface typeface = this.f34787d;
            return hashCode + (typeface == null ? 0 : typeface.hashCode());
        }

        @NotNull
        public String toString() {
            return "Typography(face=" + this.f34784a + ", size=" + this.f34785b + ", filename=" + this.f34786c + ", typeface=" + this.f34787d + ')';
        }
    }

    private b() {
    }
}
