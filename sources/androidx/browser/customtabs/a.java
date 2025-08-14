package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final Integer f1621a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Integer f1622b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final Integer f1623c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final Integer f1624d;

    /* renamed from: androidx.browser.customtabs.a$a  reason: collision with other inner class name */
    public static final class C0022a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Integer f1625a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Integer f1626b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Integer f1627c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Integer f1628d;

        @NonNull
        public a a() {
            return new a(this.f1625a, this.f1626b, this.f1627c, this.f1628d);
        }

        @NonNull
        public C0022a b(int i10) {
            this.f1625a = Integer.valueOf(i10 | -16777216);
            return this;
        }
    }

    a(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.f1621a = num;
        this.f1622b = num2;
        this.f1623c = num3;
        this.f1624d = num4;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f1621a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f1622b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f1623c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f1624d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
