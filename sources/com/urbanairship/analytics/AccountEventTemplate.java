package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.analytics.CustomEvent;
import java.math.BigDecimal;

public class AccountEventTemplate {
    @NonNull
    public static final String ACCOUNT_EVENT_TEMPLATE = "account";
    @NonNull
    public static final String LOGGED_IN = "logged_in";
    @NonNull
    public static final String LOGGED_OUT = "logged_out";
    @NonNull
    public static final String REGISTERED_ACCOUNT_EVENT = "registered_account";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36398a;

    /* renamed from: b  reason: collision with root package name */
    private BigDecimal f36399b;

    /* renamed from: c  reason: collision with root package name */
    private String f36400c;

    /* renamed from: d  reason: collision with root package name */
    private String f36401d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f36402e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f36403f;

    private AccountEventTemplate(@NonNull String str) {
        this.f36398a = str;
    }

    @NonNull
    public static AccountEventTemplate newLoggedInTemplate() {
        return new AccountEventTemplate(LOGGED_IN);
    }

    @NonNull
    public static AccountEventTemplate newLoggedOutTemplate() {
        return new AccountEventTemplate(LOGGED_OUT);
    }

    @NonNull
    public static AccountEventTemplate newRegisteredTemplate() {
        return new AccountEventTemplate(REGISTERED_ACCOUNT_EVENT);
    }

    @NonNull
    public CustomEvent createEvent() {
        CustomEvent.Builder newBuilder = CustomEvent.newBuilder(this.f36398a);
        BigDecimal bigDecimal = this.f36399b;
        if (bigDecimal != null) {
            newBuilder.setEventValue(bigDecimal);
            newBuilder.addProperty("ltv", true);
        } else {
            newBuilder.addProperty("ltv", false);
        }
        String str = this.f36401d;
        if (str != null) {
            newBuilder.setTransactionId(str);
        }
        String str2 = this.f36400c;
        if (str2 != null) {
            newBuilder.addProperty("category", str2);
        }
        String str3 = this.f36402e;
        if (str3 != null) {
            newBuilder.addProperty("user_id", str3);
        }
        String str4 = this.f36403f;
        if (str4 != null) {
            newBuilder.addProperty(SessionDescription.ATTR_TYPE, str4);
        }
        newBuilder.i(ACCOUNT_EVENT_TEMPLATE);
        return newBuilder.build();
    }

    @NonNull
    public AccountEventTemplate setCategory(@Nullable String str) {
        this.f36400c = str;
        return this;
    }

    @NonNull
    public AccountEventTemplate setTransactionId(@Nullable String str) {
        this.f36401d = str;
        return this;
    }

    @NonNull
    public AccountEventTemplate setType(String str) {
        this.f36403f = str;
        return this;
    }

    @NonNull
    public AccountEventTemplate setUserId(String str) {
        this.f36402e = str;
        return this;
    }

    @NonNull
    public AccountEventTemplate setValue(@Nullable BigDecimal bigDecimal) {
        this.f36399b = bigDecimal;
        return this;
    }

    @NonNull
    public AccountEventTemplate setValue(double d10) {
        return setValue(BigDecimal.valueOf(d10));
    }

    @NonNull
    public AccountEventTemplate setValue(@Nullable String str) {
        if (str != null && str.length() != 0) {
            return setValue(new BigDecimal(str));
        }
        this.f36399b = null;
        return this;
    }

    @NonNull
    public AccountEventTemplate setValue(int i10) {
        return setValue(new BigDecimal(i10));
    }
}
