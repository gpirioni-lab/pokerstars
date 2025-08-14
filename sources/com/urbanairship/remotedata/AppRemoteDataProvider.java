package com.urbanairship.remotedata;

import android.content.Context;
import android.net.Uri;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestResult;
import com.urbanairship.remotedata.RemoteDataApiClient;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\bH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/urbanairship/remotedata/AppRemoteDataProvider;", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "Ljava/util/Locale;", "locale", "", "randomValue", "Landroid/net/Uri;", "e", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "", "isRemoteDataInfoUpToDate", "lastRemoteDataInfo", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "fetchRemoteData", "(Ljava/util/Locale;ILcom/urbanairship/remotedata/RemoteDataInfo;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/remotedata/RemoteDataApiClient;", "h", "Lcom/urbanairship/remotedata/RemoteDataApiClient;", "apiClient", "Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "i", "Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "urlFactory", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/remotedata/RemoteDataApiClient;Lcom/urbanairship/remotedata/RemoteDataUrlFactory;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AppRemoteDataProvider extends RemoteDataProvider {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String LAST_REFRESH_METADATA = "com.urbanairship.remotedata.LAST_REFRESH_METADATA";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final RemoteDataApiClient f37836h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final RemoteDataUrlFactory f37837i;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/remotedata/AppRemoteDataProvider$Companion;", "", "()V", "LAST_REFRESH_METADATA", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "b", "(Ljava/lang/String;)Lcom/urbanairship/remotedata/RemoteDataInfo;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<String, RemoteDataInfo> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Uri f37838l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Uri uri) {
            super(1);
            this.f37838l = uri;
        }

        @NotNull
        /* renamed from: b */
        public final RemoteDataInfo invoke(String str) {
            return new RemoteDataInfo(String.valueOf(this.f37838l), str, RemoteDataSource.APP, (String) null, 8, (DefaultConstructorMarker) null);
        }
    }

    public AppRemoteDataProvider(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull RemoteDataApiClient remoteDataApiClient, @NotNull RemoteDataUrlFactory remoteDataUrlFactory) {
        super(RemoteDataSource.APP, new RemoteDataStore(context, airshipRuntimeConfig.getConfigOptions().appKey, "ua_remotedata.db"), preferenceDataStore, true);
        this.f37836h = remoteDataApiClient;
        this.f37837i = remoteDataUrlFactory;
        if (preferenceDataStore.isSet(LAST_REFRESH_METADATA)) {
            preferenceDataStore.remove(LAST_REFRESH_METADATA);
            a();
        }
    }

    private final Uri e(Locale locale, int i10) {
        return this.f37837i.createAppUrl(locale, i10);
    }

    public Object fetchRemoteData(@NotNull Locale locale, int i10, RemoteDataInfo remoteDataInfo, @NotNull d<? super RequestResult<RemoteDataApiClient.Result>> dVar) {
        String str;
        Uri e10 = e(locale, i10);
        String str2 = null;
        if (remoteDataInfo != null) {
            str = remoteDataInfo.getUrl();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, String.valueOf(e10))) {
            str2 = remoteDataInfo.getLastModified();
        }
        return this.f37836h.fetch$urbanairship_core_release(e10, RequestAuth.GeneratedAppToken.INSTANCE, str2, new a(e10), dVar);
    }

    public boolean isRemoteDataInfoUpToDate(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Locale locale, int i10) {
        Uri e10 = e(locale, i10);
        if (e10 != null && RemoteDataSource.APP == remoteDataInfo.getSource() && Intrinsics.a(e10.toString(), remoteDataInfo.getUrl())) {
            return true;
        }
        return false;
    }
}
