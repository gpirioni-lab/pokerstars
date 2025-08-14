package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.urbanairship.analytics.CustomEvent;
import java.math.BigDecimal;

public class MediaEventTemplate {
    @NonNull
    public static final String BROWSED_CONTENT_EVENT = "browsed_content";
    @NonNull
    public static final String CONSUMED_CONTENT_EVENT = "consumed_content";
    @NonNull
    public static final String MEDIA_EVENT_TEMPLATE = "media";
    @NonNull
    public static final String SHARED_CONTENT_EVENT = "shared_content";
    @NonNull
    public static final String STARRED_CONTENT_EVENT = "starred_content";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36461a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private BigDecimal f36462b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f36463c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f36464d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f36465e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f36466f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f36467g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f36468h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f36469i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f36470j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f36471k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f36472l;

    private MediaEventTemplate(@NonNull String str, @Nullable BigDecimal bigDecimal) {
        this.f36461a = str;
        this.f36462b = bigDecimal;
    }

    @NonNull
    public static MediaEventTemplate newBrowsedTemplate() {
        return new MediaEventTemplate(BROWSED_CONTENT_EVENT, (BigDecimal) null);
    }

    @NonNull
    public static MediaEventTemplate newConsumedTemplate() {
        return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, (BigDecimal) null);
    }

    @NonNull
    public static MediaEventTemplate newSharedTemplate() {
        return new MediaEventTemplate(SHARED_CONTENT_EVENT, (BigDecimal) null);
    }

    @NonNull
    public static MediaEventTemplate newStarredTemplate() {
        return new MediaEventTemplate(STARRED_CONTENT_EVENT, (BigDecimal) null);
    }

    @NonNull
    public CustomEvent createEvent() {
        CustomEvent.Builder newBuilder = CustomEvent.newBuilder(this.f36461a);
        BigDecimal bigDecimal = this.f36462b;
        if (bigDecimal != null) {
            newBuilder.setEventValue(bigDecimal);
            newBuilder.addProperty("ltv", true);
        } else {
            newBuilder.addProperty("ltv", false);
        }
        String str = this.f36463c;
        if (str != null) {
            newBuilder.addProperty(TtmlNode.ATTR_ID, str);
        }
        String str2 = this.f36464d;
        if (str2 != null) {
            newBuilder.addProperty("category", str2);
        }
        String str3 = this.f36465e;
        if (str3 != null) {
            newBuilder.addProperty(OTUXParamsKeys.OT_UX_DESCRIPTION, str3);
        }
        String str4 = this.f36466f;
        if (str4 != null) {
            newBuilder.addProperty(SessionDescription.ATTR_TYPE, str4);
        }
        if (this.f36470j) {
            newBuilder.addProperty("feature", this.f36469i);
        }
        String str5 = this.f36467g;
        if (str5 != null) {
            newBuilder.addProperty("author", str5);
        }
        String str6 = this.f36468h;
        if (str6 != null) {
            newBuilder.addProperty("published_date", str6);
        }
        String str7 = this.f36471k;
        if (str7 != null) {
            newBuilder.addProperty("source", str7);
        }
        String str8 = this.f36472l;
        if (str8 != null) {
            newBuilder.addProperty("medium", str8);
        }
        newBuilder.i(MEDIA_EVENT_TEMPLATE);
        return newBuilder.build();
    }

    @NonNull
    public MediaEventTemplate setAuthor(@Nullable String str) {
        this.f36467g = str;
        return this;
    }

    @NonNull
    public MediaEventTemplate setCategory(@Nullable String str) {
        this.f36464d = str;
        return this;
    }

    @NonNull
    public MediaEventTemplate setDescription(@Nullable String str) {
        this.f36465e = str;
        return this;
    }

    @NonNull
    public MediaEventTemplate setFeature(boolean z10) {
        this.f36469i = z10;
        this.f36470j = true;
        return this;
    }

    @NonNull
    public MediaEventTemplate setId(@Nullable String str) {
        this.f36463c = str;
        return this;
    }

    @NonNull
    public MediaEventTemplate setPublishedDate(@Nullable String str) {
        this.f36468h = str;
        return this;
    }

    @NonNull
    public MediaEventTemplate setType(@Nullable String str) {
        this.f36466f = str;
        return this;
    }

    @NonNull
    public static MediaEventTemplate newConsumedTemplate(@Nullable BigDecimal bigDecimal) {
        return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, bigDecimal);
    }

    @NonNull
    public static MediaEventTemplate newSharedTemplate(@Nullable String str, @Nullable String str2) {
        return new MediaEventTemplate(SHARED_CONTENT_EVENT, str, str2);
    }

    @NonNull
    public static MediaEventTemplate newConsumedTemplate(double d10) {
        return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, BigDecimal.valueOf(d10));
    }

    private MediaEventTemplate(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f36461a = str;
        this.f36471k = str2;
        this.f36472l = str3;
    }

    @NonNull
    public static MediaEventTemplate newConsumedTemplate(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, (BigDecimal) null);
        }
        return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, new BigDecimal(str));
    }

    @NonNull
    public static MediaEventTemplate newConsumedTemplate(int i10) {
        return new MediaEventTemplate(CONSUMED_CONTENT_EVENT, new BigDecimal(i10));
    }
}
