package com.urbanairship.remotedata;

import android.net.Uri;
import android.os.Build;
import com.urbanairship.PushProviders;
import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.push.PushProvider;
import com.urbanairship.util.Attributes;
import com.urbanairship.util.UAStringUtil;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u001d\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "", "", "path", "Ljava/util/Locale;", "locale", "", "randomValue", "Landroid/net/Uri;", "a", "contactID", "createContactUrl", "createAppUrl", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/base/Supplier;", "Lcom/urbanairship/PushProviders;", "b", "Lcom/urbanairship/base/Supplier;", "pushProvidersSupplier", "c", "()Ljava/lang/String;", "platform", "manufacturer", "d", "pushProviders", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/base/Supplier;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteDataUrlFactory {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f37991c = new a((DefaultConstructorMarker) null);
    @NotNull
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    private static final List<String> f37992d = q.e("huawei");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f37993a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Supplier<PushProviders> f37994b;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataUrlFactory$a;", "", "", "AMAZON", "Ljava/lang/String;", "ANDROID", "COUNTRY_QUERY_PARAM", "LANGUAGE_QUERY_PARAM", "", "MANUFACTURERS_ALLOWED", "Ljava/util/List;", "MANUFACTURER_QUERY_PARAM", "PUSH_PROVIDER_QUERY_PARAM", "RANDOM_VALUE_QUERY_PARAM", "SDK_VERSION_QUERY_PARAM", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RemoteDataUrlFactory(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull Supplier<PushProviders> supplier) {
        this.f37993a = airshipRuntimeConfig;
        this.f37994b = supplier;
    }

    private final Uri a(String str, Locale locale, int i10) {
        UrlBuilder appendQueryParameter = this.f37993a.getUrlConfig().remoteDataUrl().appendEncodedPath(str).appendQueryParameter("sdk_version", UAirship.getVersion()).appendQueryParameter("random_value", String.valueOf(i10));
        if (f37992d.contains(b())) {
            appendQueryParameter.appendQueryParameter("manufacturer", b());
        }
        String d10 = d();
        if (d10 != null) {
            appendQueryParameter.appendQueryParameter("push_providers", d10);
        }
        if (!UAStringUtil.isEmpty(locale.getLanguage())) {
            appendQueryParameter.appendQueryParameter("language", locale.getLanguage());
        }
        if (!UAStringUtil.isEmpty(locale.getCountry())) {
            appendQueryParameter.appendQueryParameter(Attributes.COUNTRY, locale.getCountry());
        }
        return appendQueryParameter.build();
    }

    private final String b() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        return str.toLowerCase(Locale.ROOT);
    }

    private final String c() {
        return this.f37993a.getPlatform() == 1 ? "amazon" : "android";
    }

    private final String d() {
        HashSet hashSet = new HashSet();
        PushProviders pushProviders = this.f37994b.get();
        if (pushProviders == null) {
            return null;
        }
        for (PushProvider deliveryType : pushProviders.getAvailableProviders()) {
            hashSet.add(deliveryType.getDeliveryType());
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        return UAStringUtil.join(hashSet, ",");
    }

    public final Uri createAppUrl(@NotNull Locale locale, int i10) {
        return a("api/remote-data/app/" + this.f37993a.getConfigOptions().appKey + '/' + c(), locale, i10);
    }

    public final Uri createContactUrl(@NotNull String str, @NotNull Locale locale, int i10) {
        return a("api/remote-data-contact/" + c() + '/' + str, locale, i10);
    }
}
