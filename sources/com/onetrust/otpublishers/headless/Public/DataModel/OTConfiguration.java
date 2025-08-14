package com.onetrust.otpublishers.headless.Public.DataModel;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.onetrust.otpublishers.headless.Public.OTBackButtonMode;
import com.onetrust.otpublishers.headless.Public.OTVendorListDismissMode;
import java.util.HashMap;

public class OTConfiguration {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, Typeface> f21354a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21355b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21356c;

    /* renamed from: d  reason: collision with root package name */
    public final String f21357d;

    /* renamed from: e  reason: collision with root package name */
    public final View f21358e;

    /* renamed from: f  reason: collision with root package name */
    public final Drawable f21359f;

    /* renamed from: g  reason: collision with root package name */
    public final Drawable f21360g;

    public static class OTConfigurationBuilder {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<String, Typeface> f21361a = new HashMap<>();

        /* renamed from: b  reason: collision with root package name */
        public String f21362b;

        /* renamed from: c  reason: collision with root package name */
        public String f21363c;

        /* renamed from: d  reason: collision with root package name */
        public String f21364d;

        /* renamed from: e  reason: collision with root package name */
        public View f21365e;

        /* renamed from: f  reason: collision with root package name */
        public Drawable f21366f;

        /* renamed from: g  reason: collision with root package name */
        public Drawable f21367g;

        @NonNull
        public static OTConfigurationBuilder newInstance() {
            return new OTConfigurationBuilder();
        }

        @NonNull
        public OTConfigurationBuilder addOTTypeFace(@NonNull String str, @NonNull Typeface typeface) {
            this.f21361a.put(str, typeface);
            return this;
        }

        @NonNull
        public OTConfiguration build() {
            return new OTConfiguration(this);
        }

        @NonNull
        public OTConfigurationBuilder setBackButton(@NonNull String str) {
            this.f21362b = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setBannerLogo(@NonNull Drawable drawable) {
            this.f21366f = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setPCLogo(@NonNull Drawable drawable) {
            this.f21367g = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setSyncNotificationView(@NonNull View view) {
            this.f21365e = view;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setVendorListJourney(@NonNull String str) {
            this.f21363c = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder shouldEnableDarkMode(@NonNull String str) {
            this.f21364d = str;
            return this;
        }
    }

    public OTConfiguration(@NonNull OTConfigurationBuilder oTConfigurationBuilder) {
        this.f21354a = oTConfigurationBuilder.f21361a;
        this.f21355b = oTConfigurationBuilder.f21362b;
        this.f21356c = oTConfigurationBuilder.f21363c;
        this.f21357d = oTConfigurationBuilder.f21364d;
        this.f21358e = oTConfigurationBuilder.f21365e;
        this.f21359f = oTConfigurationBuilder.f21366f;
        this.f21360g = oTConfigurationBuilder.f21367g;
    }

    @Nullable
    public Drawable getBannerLogo() {
        return this.f21359f;
    }

    @Nullable
    public String getDarkModeThemeValue() {
        return this.f21357d;
    }

    @Nullable
    public Typeface getOtTypeFaceMap(@NonNull String str) {
        if (this.f21354a.containsKey(str)) {
            return this.f21354a.get(str);
        }
        return null;
    }

    @NonNull
    public HashMap<String, Typeface> getOtTypeFaceMap() {
        return this.f21354a;
    }

    @Nullable
    public Drawable getPcLogo() {
        return this.f21360g;
    }

    @Nullable
    public View getView() {
        return this.f21358e;
    }

    public boolean isBannerBackButtonCloseBanner() {
        if (c.o(this.f21355b)) {
            return false;
        }
        return OTBackButtonMode.DEFAULT_CONSENT_AND_CLOSE_BANNER.equalsIgnoreCase(this.f21355b);
    }

    public boolean isBannerBackButtonDisMissUI() {
        if (c.o(this.f21355b)) {
            return false;
        }
        return OTBackButtonMode.DISMISS_BANNER.equalsIgnoreCase(this.f21355b);
    }

    public boolean isBannerBackButtonDisabled() {
        return !isBannerBackButtonDisMissUI() && !isBannerBackButtonCloseBanner();
    }

    public boolean isShowConfirmMyChoice() {
        if (c.o(this.f21356c)) {
            return false;
        }
        return OTVendorListDismissMode.SHOW_CONFIRM_MY_CHOICE.equalsIgnoreCase(this.f21356c);
    }

    @NonNull
    public String toString() {
        return "OTConfig{otTypeFaceMap=" + this.f21354a + "bannerBackButton=" + this.f21355b + "vendorListMode=" + this.f21356c + "darkMode=" + this.f21357d + '}';
    }
}
