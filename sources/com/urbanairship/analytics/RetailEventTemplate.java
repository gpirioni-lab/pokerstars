package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.urbanairship.analytics.CustomEvent;
import java.math.BigDecimal;

public class RetailEventTemplate {
    @NonNull
    public static final String ADDED_TO_CART_EVENT = "added_to_cart";
    @NonNull
    public static final String BROWSED_PRODUCT_EVENT = "browsed";
    @NonNull
    public static final String PURCHASED_EVENT = "purchased";
    @NonNull
    public static final String RETAIL_EVENT_TEMPLATE = "retail";
    @NonNull
    public static final String SHARED_PRODUCT_EVENT = "shared_product";
    @NonNull
    public static final String STARRED_PRODUCT_EVENT = "starred_product";
    @NonNull
    public static final String WISHLIST_EVENT = "wishlist";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36475a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private BigDecimal f36476b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f36477c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f36478d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f36479e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f36480f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f36481g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f36482h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f36483i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f36484j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f36485k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f36486l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f36487m;

    private RetailEventTemplate(@NonNull String str) {
        this.f36475a = str;
    }

    @NonNull
    public static RetailEventTemplate newAddedToCartTemplate() {
        return new RetailEventTemplate(ADDED_TO_CART_EVENT);
    }

    @NonNull
    public static RetailEventTemplate newBrowsedTemplate() {
        return new RetailEventTemplate(BROWSED_PRODUCT_EVENT);
    }

    @NonNull
    public static RetailEventTemplate newPurchasedTemplate() {
        return new RetailEventTemplate(PURCHASED_EVENT);
    }

    @NonNull
    public static RetailEventTemplate newSharedProductTemplate() {
        return new RetailEventTemplate(SHARED_PRODUCT_EVENT);
    }

    @NonNull
    public static RetailEventTemplate newStarredProductTemplate() {
        return new RetailEventTemplate(STARRED_PRODUCT_EVENT);
    }

    @NonNull
    @Deprecated
    public static RetailEventTemplate newWishlishTemplate() {
        return new RetailEventTemplate(WISHLIST_EVENT);
    }

    @NonNull
    public static RetailEventTemplate newWishlistTemplate() {
        return new RetailEventTemplate(WISHLIST_EVENT);
    }

    @NonNull
    public CustomEvent createEvent() {
        CustomEvent.Builder newBuilder = CustomEvent.newBuilder(this.f36475a);
        BigDecimal bigDecimal = this.f36476b;
        if (bigDecimal != null) {
            newBuilder.setEventValue(bigDecimal);
        }
        if (!PURCHASED_EVENT.equals(this.f36475a) || this.f36476b == null) {
            newBuilder.addProperty("ltv", false);
        } else {
            newBuilder.addProperty("ltv", true);
        }
        String str = this.f36477c;
        if (str != null) {
            newBuilder.setTransactionId(str);
        }
        String str2 = this.f36478d;
        if (str2 != null) {
            newBuilder.addProperty(TtmlNode.ATTR_ID, str2);
        }
        String str3 = this.f36479e;
        if (str3 != null) {
            newBuilder.addProperty("category", str3);
        }
        String str4 = this.f36480f;
        if (str4 != null) {
            newBuilder.addProperty(OTUXParamsKeys.OT_UX_DESCRIPTION, str4);
        }
        String str5 = this.f36481g;
        if (str5 != null) {
            newBuilder.addProperty("brand", str5);
        }
        if (this.f36487m) {
            newBuilder.addProperty("new_item", this.f36486l);
        }
        String str6 = this.f36482h;
        if (str6 != null) {
            newBuilder.addProperty("source", str6);
        }
        String str7 = this.f36483i;
        if (str7 != null) {
            newBuilder.addProperty("medium", str7);
        }
        String str8 = this.f36484j;
        if (str8 != null) {
            newBuilder.addProperty("wishlist_name", str8);
        }
        String str9 = this.f36485k;
        if (str9 != null) {
            newBuilder.addProperty("wishlist_id", str9);
        }
        newBuilder.i(RETAIL_EVENT_TEMPLATE);
        return newBuilder.build();
    }

    @NonNull
    public RetailEventTemplate setBrand(@Nullable String str) {
        this.f36481g = str;
        return this;
    }

    @NonNull
    public RetailEventTemplate setCategory(@Nullable String str) {
        this.f36479e = str;
        return this;
    }

    @NonNull
    public RetailEventTemplate setDescription(@Nullable String str) {
        this.f36480f = str;
        return this;
    }

    @NonNull
    public RetailEventTemplate setId(@Nullable String str) {
        this.f36478d = str;
        return this;
    }

    @NonNull
    public RetailEventTemplate setNewItem(boolean z10) {
        this.f36486l = z10;
        this.f36487m = true;
        return this;
    }

    @NonNull
    public RetailEventTemplate setTransactionId(@Nullable String str) {
        this.f36477c = str;
        return this;
    }

    @NonNull
    public RetailEventTemplate setValue(@Nullable BigDecimal bigDecimal) {
        this.f36476b = bigDecimal;
        return this;
    }

    @NonNull
    public static RetailEventTemplate newSharedProductTemplate(@Nullable String str, @Nullable String str2) {
        return new RetailEventTemplate(SHARED_PRODUCT_EVENT, str, str2, (String) null, (String) null);
    }

    @NonNull
    @Deprecated
    public static RetailEventTemplate newWishlishTemplate(@Nullable String str, @Nullable String str2) {
        return new RetailEventTemplate(WISHLIST_EVENT, (String) null, (String) null, str, str2);
    }

    @NonNull
    public static RetailEventTemplate newWishlistTemplate(@Nullable String str, @Nullable String str2) {
        return new RetailEventTemplate(WISHLIST_EVENT, (String) null, (String) null, str, str2);
    }

    @NonNull
    public RetailEventTemplate setValue(double d10) {
        return setValue(BigDecimal.valueOf(d10));
    }

    private RetailEventTemplate(@NonNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f36475a = str;
        this.f36482h = str2;
        this.f36483i = str3;
        this.f36484j = str4;
        this.f36485k = str5;
    }

    @NonNull
    public RetailEventTemplate setValue(@Nullable String str) {
        if (str != null && str.length() != 0) {
            return setValue(new BigDecimal(str));
        }
        this.f36476b = null;
        return this;
    }

    @NonNull
    public RetailEventTemplate setValue(int i10) {
        return setValue(new BigDecimal(i10));
    }
}
