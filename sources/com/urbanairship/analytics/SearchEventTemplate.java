package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.urbanairship.analytics.CustomEvent;
import java.math.BigDecimal;

public class SearchEventTemplate {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36488a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private BigDecimal f36489b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f36490c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f36491d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f36492e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f36493f;

    /* renamed from: g  reason: collision with root package name */
    private long f36494g;

    private SearchEventTemplate(@NonNull String str) {
        this.f36488a = str;
    }

    public static SearchEventTemplate newSearchTemplate() {
        return new SearchEventTemplate(FirebaseAnalytics.Event.SEARCH);
    }

    @NonNull
    public CustomEvent createEvent() {
        CustomEvent.Builder newBuilder = CustomEvent.newBuilder(this.f36488a);
        BigDecimal bigDecimal = this.f36489b;
        if (bigDecimal != null) {
            newBuilder.setEventValue(bigDecimal);
            newBuilder.addProperty("ltv", true);
        } else {
            newBuilder.addProperty("ltv", false);
        }
        String str = this.f36490c;
        if (str != null) {
            newBuilder.addProperty(SessionDescription.ATTR_TYPE, str);
        }
        String str2 = this.f36491d;
        if (str2 != null) {
            newBuilder.addProperty(SearchIntents.EXTRA_QUERY, str2);
        }
        String str3 = this.f36492e;
        if (str3 != null) {
            newBuilder.addProperty("category", str3);
        }
        String str4 = this.f36493f;
        if (str4 != null) {
            newBuilder.addProperty(TtmlNode.ATTR_ID, str4);
        }
        newBuilder.addProperty("total_results", this.f36494g);
        newBuilder.i(FirebaseAnalytics.Event.SEARCH);
        return newBuilder.build();
    }

    @NonNull
    public SearchEventTemplate setCategory(String str) {
        this.f36492e = str;
        return this;
    }

    @NonNull
    public SearchEventTemplate setId(String str) {
        this.f36493f = str;
        return this;
    }

    @NonNull
    public SearchEventTemplate setQuery(String str) {
        this.f36491d = str;
        return this;
    }

    @NonNull
    public SearchEventTemplate setTotalResults(long j10) {
        this.f36494g = j10;
        return this;
    }

    @NonNull
    public SearchEventTemplate setType(String str) {
        this.f36490c = str;
        return this;
    }

    @NonNull
    public SearchEventTemplate setValue(@Nullable BigDecimal bigDecimal) {
        this.f36489b = bigDecimal;
        return this;
    }

    @NonNull
    public SearchEventTemplate setValue(double d10) {
        return setValue(BigDecimal.valueOf(d10));
    }

    @NonNull
    public SearchEventTemplate setValue(@Nullable String str) {
        if (str != null && str.length() != 0) {
            return setValue(new BigDecimal(str));
        }
        this.f36489b = null;
        return this;
    }

    @NonNull
    public SearchEventTemplate setValue(int i10) {
        return setValue(new BigDecimal(i10));
    }
}
