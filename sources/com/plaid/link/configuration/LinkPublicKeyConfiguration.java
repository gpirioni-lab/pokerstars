package com.plaid.link.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.link.exception.InvalidLinkConfigurationException;
import com.plaid.link.exception.LinkConfigurationInvalidCountryCodeException;
import com.plaid.link.exception.LinkConfigurationInvalidLanguageException;
import com.plaid.link.exception.LinkConfigurationMissingKeyException;
import com.plaid.link.exception.LinkConfigurationNoClientNameException;
import com.plaid.link.exception.LinkConfigurationNoProductException;
import com.plaid.link.result.LinkAccountSubtype;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001;BÍ\u0001\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0002\u0010\u0018J\u0006\u0010-\u001a\u00020.J\t\u0010/\u001a\u000200HÖ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H\u0002J\b\u00105\u001a\u000200H\u0016J\b\u00106\u001a\u00020\u0003H\u0016J\u0019\u00107\u001a\u00020.2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000200HÖ\u0001R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001c¨\u0006<"}, d2 = {"Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;", "Landroid/os/Parcelable;", "token", "", "publicKey", "clientName", "environment", "Lcom/plaid/link/configuration/PlaidEnvironment;", "products", "", "Lcom/plaid/link/configuration/PlaidProduct;", "language", "countryCodes", "webhook", "userLegalName", "userEmailAddress", "userPhoneNumber", "linkCustomizationName", "accountSubtypes", "Lcom/plaid/link/result/LinkAccountSubtype;", "logLevel", "Lcom/plaid/link/configuration/LinkLogLevel;", "extraParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/plaid/link/configuration/PlaidEnvironment;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/plaid/link/configuration/LinkLogLevel;Ljava/util/Map;)V", "getAccountSubtypes", "()Ljava/util/List;", "getClientName", "()Ljava/lang/String;", "getCountryCodes", "getEnvironment", "()Lcom/plaid/link/configuration/PlaidEnvironment;", "getExtraParams", "()Ljava/util/Map;", "getLanguage", "getLinkCustomizationName", "getLogLevel", "()Lcom/plaid/link/configuration/LinkLogLevel;", "getProducts", "getPublicKey", "getToken", "getUserEmailAddress", "getUserLegalName", "getUserPhoneNumber", "getWebhook", "copy", "", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkPublicKeyConfiguration implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkPublicKeyConfiguration> CREATOR = new Creator();
    private final List<LinkAccountSubtype> accountSubtypes;
    private final String clientName;
    @NotNull
    private final List<String> countryCodes;
    @NotNull
    private final PlaidEnvironment environment;
    @NotNull
    private final Map<String, String> extraParams;
    @NotNull
    private final String language;
    private final String linkCustomizationName;
    @NotNull
    private final LinkLogLevel logLevel;
    @NotNull
    private final List<PlaidProduct> products;
    private final String publicKey;
    private final String token;
    private final String userEmailAddress;
    private final String userLegalName;
    private final String userPhoneNumber;
    private final String webhook;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010C\u001a\u00020DJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\u0011\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u001a\u0010\u001b\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001aJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u000bJ\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&J\u0014\u0010-\u001a\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0004J\u0012\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u000bJ\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010:\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010=\u001a\u00020\u00002\b\u0010=\u001a\u0004\u0018\u00010\u000bJ\n\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u0010\u0010@\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010\u000bR4\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0014@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R<\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001a@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R(\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R$\u0010'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020&@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020,0\u0004@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\b\"\u0004\b/\u0010\nR0\u00100\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u0010\u0010R(\u00104\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u0010\u0010R(\u00107\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u000e\"\u0004\b9\u0010\u0010R(\u0010:\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000e\"\u0004\b<\u0010\u0010R(\u0010=\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u000e\"\u0004\b?\u0010\u0010R(\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u000e\"\u0004\bB\u0010\u0010¨\u0006G"}, d2 = {"Lcom/plaid/link/configuration/LinkPublicKeyConfiguration$Builder;", "", "()V", "<set-?>", "", "Lcom/plaid/link/result/LinkAccountSubtype;", "accountSubtypes", "getAccountSubtypes", "()Ljava/util/List;", "setAccountSubtypes", "(Ljava/util/List;)V", "", "clientName", "getClientName", "()Ljava/lang/String;", "setClientName", "(Ljava/lang/String;)V", "countryCodes", "getCountryCodes", "setCountryCodes", "Lcom/plaid/link/configuration/PlaidEnvironment;", "environment", "getEnvironment", "()Lcom/plaid/link/configuration/PlaidEnvironment;", "setEnvironment", "(Lcom/plaid/link/configuration/PlaidEnvironment;)V", "", "extraParams", "getExtraParams", "()Ljava/util/Map;", "setExtraParams", "(Ljava/util/Map;)V", "language", "getLanguage", "setLanguage", "linkCustomizationName", "getLinkCustomizationName", "setLinkCustomizationName", "Lcom/plaid/link/configuration/LinkLogLevel;", "logLevel", "getLogLevel", "()Lcom/plaid/link/configuration/LinkLogLevel;", "setLogLevel", "(Lcom/plaid/link/configuration/LinkLogLevel;)V", "Lcom/plaid/link/configuration/PlaidProduct;", "products", "getProducts", "setProducts", "publicKey", "getPublicKey$annotations", "getPublicKey", "setPublicKey", "token", "getToken", "setToken", "userEmailAddress", "getUserEmailAddress", "setUserEmailAddress", "userLegalName", "getUserLegalName", "setUserLegalName", "userPhoneNumber", "getUserPhoneNumber", "setUserPhoneNumber", "webhook", "getWebhook", "setWebhook", "build", "Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;", "validateConfiguration", "Lcom/plaid/link/exception/InvalidLinkConfigurationException;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
        private List<? extends LinkAccountSubtype> accountSubtypes;
        private String clientName;
        @NotNull
        private List<String> countryCodes = q.e(Locale.US.getCountry());
        @NotNull
        private PlaidEnvironment environment = PlaidEnvironment.SANDBOX;
        @NotNull
        private Map<String, String> extraParams = n0.i();
        @NotNull
        private String language = Locale.ENGLISH.getLanguage();
        private String linkCustomizationName;
        @NotNull
        private LinkLogLevel logLevel = LinkLogLevel.ASSERT;
        @NotNull
        private List<? extends PlaidProduct> products = r.j();
        private String publicKey;
        private String token;
        private String userEmailAddress;
        private String userLegalName;
        private String userPhoneNumber;
        private String webhook;

        public static /* synthetic */ void getPublicKey$annotations() {
        }

        private final InvalidLinkConfigurationException validateConfiguration() {
            boolean z10;
            boolean z11;
            boolean z12;
            if (this.token == null && this.publicKey == null) {
                return LinkConfigurationMissingKeyException.INSTANCE;
            }
            if (this.publicKey == null) {
                return null;
            }
            String str = this.clientName;
            boolean z13 = false;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return LinkConfigurationNoClientNameException.INSTANCE;
            }
            List<? extends PlaidProduct> list = this.products;
            if (list == null || list.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return LinkConfigurationNoProductException.INSTANCE;
            }
            List<String> list2 = this.countryCodes;
            if (list2 == null || list2.isEmpty()) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                return LinkConfigurationInvalidCountryCodeException.INSTANCE;
            }
            List<String> list3 = this.countryCodes;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!m.z(Locale.getISOCountries(), (String) it.next())) {
                        z13 = true;
                        break;
                    }
                }
            }
            if (z13) {
                return LinkConfigurationInvalidCountryCodeException.INSTANCE;
            }
            if (!m.z(Locale.getISOLanguages(), this.language)) {
                return LinkConfigurationInvalidLanguageException.INSTANCE;
            }
            return null;
        }

        @NotNull
        public final Builder accountSubtypes(@NotNull List<? extends LinkAccountSubtype> list) {
            setAccountSubtypes(z.T0(list));
            return this;
        }

        @NotNull
        public final LinkPublicKeyConfiguration build() {
            InvalidLinkConfigurationException validateConfiguration = validateConfiguration();
            if (validateConfiguration == null) {
                LinkPublicKeyConfiguration linkPublicKeyConfiguration = r2;
                LinkPublicKeyConfiguration linkPublicKeyConfiguration2 = new LinkPublicKeyConfiguration(this.token, this.publicKey, this.clientName, this.environment, this.products, this.language, this.countryCodes, this.webhook, this.userLegalName, this.userEmailAddress, this.userPhoneNumber, this.linkCustomizationName, this.accountSubtypes, this.logLevel, n0.v(this.extraParams), (DefaultConstructorMarker) null);
                return linkPublicKeyConfiguration;
            }
            throw validateConfiguration;
        }

        @NotNull
        public final Builder clientName(@NotNull String str) {
            setClientName(str);
            return this;
        }

        @NotNull
        public final Builder countryCodes(@NotNull List<String> list) {
            setCountryCodes(list);
            return this;
        }

        @NotNull
        public final Builder environment(@NotNull PlaidEnvironment plaidEnvironment) {
            setEnvironment(plaidEnvironment);
            return this;
        }

        @NotNull
        public final Builder extraParams(@NotNull Map<String, String> map) {
            setExtraParams(n0.v(map));
            return this;
        }

        public final List<LinkAccountSubtype> getAccountSubtypes() {
            return this.accountSubtypes;
        }

        public final String getClientName() {
            return this.clientName;
        }

        @NotNull
        public final List<String> getCountryCodes() {
            return this.countryCodes;
        }

        @NotNull
        public final PlaidEnvironment getEnvironment() {
            return this.environment;
        }

        @NotNull
        public final Map<String, String> getExtraParams() {
            return this.extraParams;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        public final String getLinkCustomizationName() {
            return this.linkCustomizationName;
        }

        @NotNull
        public final LinkLogLevel getLogLevel() {
            return this.logLevel;
        }

        @NotNull
        public final List<PlaidProduct> getProducts() {
            return this.products;
        }

        public final String getPublicKey() {
            return this.publicKey;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getUserEmailAddress() {
            return this.userEmailAddress;
        }

        public final String getUserLegalName() {
            return this.userLegalName;
        }

        public final String getUserPhoneNumber() {
            return this.userPhoneNumber;
        }

        public final String getWebhook() {
            return this.webhook;
        }

        @NotNull
        public final Builder language(@NotNull String str) {
            setLanguage(str);
            return this;
        }

        @NotNull
        public final Builder linkCustomizationName(String str) {
            setLinkCustomizationName(str);
            return this;
        }

        @NotNull
        public final Builder logLevel(@NotNull LinkLogLevel linkLogLevel) {
            setLogLevel(linkLogLevel);
            return this;
        }

        @NotNull
        public final Builder products(@NotNull List<? extends PlaidProduct> list) {
            setProducts(z.T0(list));
            return this;
        }

        @NotNull
        public final Builder publicKey(String str) {
            setPublicKey(str);
            return this;
        }

        public final /* synthetic */ void setAccountSubtypes(List list) {
            this.accountSubtypes = list;
        }

        public final /* synthetic */ void setClientName(String str) {
            this.clientName = str;
        }

        public final /* synthetic */ void setCountryCodes(List list) {
            this.countryCodes = list;
        }

        public final /* synthetic */ void setEnvironment(PlaidEnvironment plaidEnvironment) {
            this.environment = plaidEnvironment;
        }

        public final /* synthetic */ void setExtraParams(Map map) {
            this.extraParams = map;
        }

        public final /* synthetic */ void setLanguage(String str) {
            this.language = str;
        }

        public final /* synthetic */ void setLinkCustomizationName(String str) {
            this.linkCustomizationName = str;
        }

        public final /* synthetic */ void setLogLevel(LinkLogLevel linkLogLevel) {
            this.logLevel = linkLogLevel;
        }

        public final /* synthetic */ void setProducts(List list) {
            this.products = list;
        }

        public final /* synthetic */ void setPublicKey(String str) {
            this.publicKey = str;
        }

        public final /* synthetic */ void setToken(String str) {
            this.token = str;
        }

        public final /* synthetic */ void setUserEmailAddress(String str) {
            this.userEmailAddress = str;
        }

        public final /* synthetic */ void setUserLegalName(String str) {
            this.userLegalName = str;
        }

        public final /* synthetic */ void setUserPhoneNumber(String str) {
            this.userPhoneNumber = str;
        }

        public final /* synthetic */ void setWebhook(String str) {
            this.webhook = str;
        }

        @NotNull
        public final Builder token(String str) {
            setToken(str);
            return this;
        }

        @NotNull
        public final Builder userEmailAddress(String str) {
            setUserEmailAddress(str);
            return this;
        }

        @NotNull
        public final Builder userLegalName(String str) {
            setUserLegalName(str);
            return this;
        }

        @NotNull
        public final Builder userPhoneNumber(String str) {
            setUserPhoneNumber(str);
            return this;
        }

        @NotNull
        public final Builder webhook(String str) {
            setWebhook(str);
            return this;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkPublicKeyConfiguration> {
        @NotNull
        public final LinkPublicKeyConfiguration createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Parcel parcel2 = parcel;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            PlaidEnvironment createFromParcel = PlaidEnvironment.CREATOR.createFromParcel(parcel2);
            int readInt = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                arrayList2.add(PlaidProduct.CREATOR.createFromParcel(parcel2));
            }
            String readString4 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList = new ArrayList(readInt2);
                int i11 = 0;
                while (i11 != readInt2) {
                    arrayList.add(parcel2.readParcelable(LinkPublicKeyConfiguration.class.getClassLoader()));
                    i11++;
                    readInt2 = readInt2;
                }
            }
            LinkLogLevel valueOf = LinkLogLevel.valueOf(parcel.readString());
            int readInt3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt3);
            int i12 = 0;
            while (i12 != readInt3) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
                i12++;
                readInt3 = readInt3;
                arrayList = arrayList;
            }
            return new LinkPublicKeyConfiguration(readString, readString2, readString3, createFromParcel, arrayList2, readString4, createStringArrayList, readString5, readString6, readString7, readString8, readString9, arrayList, valueOf, linkedHashMap, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final LinkPublicKeyConfiguration[] newArray(int i10) {
            return new LinkPublicKeyConfiguration[i10];
        }
    }

    private LinkPublicKeyConfiguration(String str, String str2, String str3, PlaidEnvironment plaidEnvironment, List<? extends PlaidProduct> list, String str4, List<String> list2, String str5, String str6, String str7, String str8, String str9, List<? extends LinkAccountSubtype> list3, LinkLogLevel linkLogLevel, Map<String, String> map) {
        this.token = str;
        this.publicKey = str2;
        this.clientName = str3;
        this.environment = plaidEnvironment;
        this.products = list;
        this.language = str4;
        this.countryCodes = list2;
        this.webhook = str5;
        this.userLegalName = str6;
        this.userEmailAddress = str7;
        this.userPhoneNumber = str8;
        this.linkCustomizationName = str9;
        this.accountSubtypes = list3;
        this.logLevel = linkLogLevel;
        this.extraParams = map;
    }

    public /* synthetic */ LinkPublicKeyConfiguration(String str, String str2, String str3, PlaidEnvironment plaidEnvironment, List list, String str4, List list2, String str5, String str6, String str7, String str8, String str9, List list3, LinkLogLevel linkLogLevel, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, plaidEnvironment, list, str4, list2, str5, str6, str7, str8, str9, list3, linkLogLevel, map);
    }

    public final void copy() {
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<LinkPublicKeyConfiguration> cls2 = LinkPublicKeyConfiguration.class;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        if (obj != null) {
            LinkPublicKeyConfiguration linkPublicKeyConfiguration = (LinkPublicKeyConfiguration) obj;
            if (Intrinsics.a(this.clientName, linkPublicKeyConfiguration.clientName) && Intrinsics.a(this.countryCodes, linkPublicKeyConfiguration.countryCodes) && this.environment == linkPublicKeyConfiguration.environment && Intrinsics.a(this.language, linkPublicKeyConfiguration.language) && Intrinsics.a(this.products, linkPublicKeyConfiguration.products) && Intrinsics.a(this.linkCustomizationName, linkPublicKeyConfiguration.linkCustomizationName) && this.logLevel == linkPublicKeyConfiguration.logLevel && Intrinsics.a(this.publicKey, linkPublicKeyConfiguration.publicKey) && Intrinsics.a(this.token, linkPublicKeyConfiguration.token) && Intrinsics.a(this.userEmailAddress, linkPublicKeyConfiguration.userEmailAddress) && Intrinsics.a(this.userLegalName, linkPublicKeyConfiguration.userLegalName) && Intrinsics.a(this.userPhoneNumber, linkPublicKeyConfiguration.userPhoneNumber) && Intrinsics.a(this.webhook, linkPublicKeyConfiguration.webhook) && Intrinsics.a(this.extraParams, linkPublicKeyConfiguration.extraParams)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.link.configuration.LinkPublicKeyConfiguration");
    }

    public final List<LinkAccountSubtype> getAccountSubtypes() {
        return this.accountSubtypes;
    }

    public final String getClientName() {
        return this.clientName;
    }

    @NotNull
    public final List<String> getCountryCodes() {
        return this.countryCodes;
    }

    @NotNull
    public final PlaidEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    public final String getLinkCustomizationName() {
        return this.linkCustomizationName;
    }

    @NotNull
    public final LinkLogLevel getLogLevel() {
        return this.logLevel;
    }

    @NotNull
    public final List<PlaidProduct> getProducts() {
        return this.products;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUserEmailAddress() {
        return this.userEmailAddress;
    }

    public final String getUserLegalName() {
        return this.userLegalName;
    }

    public final String getUserPhoneNumber() {
        return this.userPhoneNumber;
    }

    public final String getWebhook() {
        return this.webhook;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.clientName, this.countryCodes, this.environment, this.language, this.products, this.linkCustomizationName, this.logLevel, this.publicKey, this.token, this.userEmailAddress, this.userLegalName, this.userPhoneNumber, this.webhook, this.extraParams});
    }

    @NotNull
    public String toString() {
        return "LinkConfiguration(clientName='" + this.clientName + "', countryCodes=" + this.countryCodes + ", environment=" + this.environment + ", language='" + this.language + "', products=" + this.products + ", linkCustomizationName=" + this.linkCustomizationName + ", logLevel=" + this.logLevel + ", publicKey=" + this.publicKey + ", token=" + this.token + ", userEmailAddress=" + this.userEmailAddress + ", userLegalName=" + this.userLegalName + ", userPhoneNumber=" + this.userPhoneNumber + ", webhook=" + this.webhook + ", extraParams=" + this.extraParams + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.token);
        parcel.writeString(this.publicKey);
        parcel.writeString(this.clientName);
        this.environment.writeToParcel(parcel, i10);
        List<PlaidProduct> list = this.products;
        parcel.writeInt(list.size());
        for (PlaidProduct writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.language);
        parcel.writeStringList(this.countryCodes);
        parcel.writeString(this.webhook);
        parcel.writeString(this.userLegalName);
        parcel.writeString(this.userEmailAddress);
        parcel.writeString(this.userPhoneNumber);
        parcel.writeString(this.linkCustomizationName);
        List<LinkAccountSubtype> list2 = this.accountSubtypes;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (LinkAccountSubtype writeParcelable : list2) {
                parcel.writeParcelable(writeParcelable, i10);
            }
        }
        parcel.writeString(this.logLevel.name());
        Map<String, String> map = this.extraParams;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LinkPublicKeyConfiguration(java.lang.String r16, java.lang.String r17, java.lang.String r18, com.plaid.link.configuration.PlaidEnvironment r19, java.util.List r20, java.lang.String r21, java.util.List r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.List r28, com.plaid.link.configuration.LinkLogLevel r29, java.util.Map r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
        /*
            r15 = this;
            r0 = r31
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r16
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r17
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r18
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0022
            com.plaid.link.configuration.PlaidEnvironment r5 = com.plaid.link.configuration.PlaidEnvironment.SANDBOX
            goto L_0x0024
        L_0x0022:
            r5 = r19
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002d
            java.util.List r6 = kotlin.collections.r.j()
            goto L_0x002f
        L_0x002d:
            r6 = r20
        L_0x002f:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x003a
            java.util.Locale r7 = java.util.Locale.ENGLISH
            java.lang.String r7 = r7.getLanguage()
            goto L_0x003c
        L_0x003a:
            r7 = r21
        L_0x003c:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x004b
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = r8.getCountry()
            java.util.List r8 = kotlin.collections.q.e(r8)
            goto L_0x004d
        L_0x004b:
            r8 = r22
        L_0x004d:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0053
            r9 = r2
            goto L_0x0055
        L_0x0053:
            r9 = r23
        L_0x0055:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x005b
            r10 = r2
            goto L_0x005d
        L_0x005b:
            r10 = r24
        L_0x005d:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0063
            r11 = r2
            goto L_0x0065
        L_0x0063:
            r11 = r25
        L_0x0065:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x006b
            r12 = r2
            goto L_0x006d
        L_0x006b:
            r12 = r26
        L_0x006d:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0073
            r13 = r2
            goto L_0x0075
        L_0x0073:
            r13 = r27
        L_0x0075:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r2 = r28
        L_0x007c:
            r14 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r14 == 0) goto L_0x0083
            com.plaid.link.configuration.LinkLogLevel r14 = com.plaid.link.configuration.LinkLogLevel.ASSERT
            goto L_0x0085
        L_0x0083:
            r14 = r29
        L_0x0085:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x008e
            java.util.Map r0 = kotlin.collections.n0.i()
            goto L_0x0090
        L_0x008e:
            r0 = r30
        L_0x0090:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r2
            r30 = r14
            r31 = r0
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.link.configuration.LinkPublicKeyConfiguration.<init>(java.lang.String, java.lang.String, java.lang.String, com.plaid.link.configuration.PlaidEnvironment, java.util.List, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.plaid.link.configuration.LinkLogLevel, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
