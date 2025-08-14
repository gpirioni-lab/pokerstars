package com.urbanairship.remotedata;

import android.content.Context;
import android.net.Uri;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.contacts.Contact;
import com.urbanairship.contacts.ContactIdUpdate;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b%\u0010&J\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\nH@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/urbanairship/remotedata/ContactRemoteDataProvider;", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "", "contactId", "Ljava/util/Locale;", "locale", "", "randomValue", "Landroid/net/Uri;", "e", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "", "isRemoteDataInfoUpToDate", "lastRemoteDataInfo", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "fetchRemoteData", "(Ljava/util/Locale;ILcom/urbanairship/remotedata/RemoteDataInfo;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/Contact;", "h", "Lcom/urbanairship/contacts/Contact;", "contact", "Lcom/urbanairship/remotedata/RemoteDataApiClient;", "i", "Lcom/urbanairship/remotedata/RemoteDataApiClient;", "apiClient", "Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "j", "Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "urlFactory", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/contacts/Contact;Lcom/urbanairship/remotedata/RemoteDataApiClient;Lcom/urbanairship/remotedata/RemoteDataUrlFactory;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ContactRemoteDataProvider extends RemoteDataProvider {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Contact f37839h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final RemoteDataApiClient f37840i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final RemoteDataUrlFactory f37841j;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.remotedata.ContactRemoteDataProvider", f = "ContactRemoteDataProvider.kt", l = {51, 58}, m = "fetchRemoteData")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f37842q;

        /* renamed from: r  reason: collision with root package name */
        Object f37843r;

        /* renamed from: s  reason: collision with root package name */
        Object f37844s;

        /* renamed from: t  reason: collision with root package name */
        int f37845t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f37846u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ ContactRemoteDataProvider f37847v;

        /* renamed from: w  reason: collision with root package name */
        int f37848w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ContactRemoteDataProvider contactRemoteDataProvider, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f37847v = contactRemoteDataProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37846u = obj;
            this.f37848w |= Integer.MIN_VALUE;
            return this.f37847v.fetchRemoteData((Locale) null, 0, (RemoteDataInfo) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "b", "(Ljava/lang/String;)Lcom/urbanairship/remotedata/RemoteDataInfo;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<String, RemoteDataInfo> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Uri f37849l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f37850m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Uri uri, String str) {
            super(1);
            this.f37849l = uri;
            this.f37850m = str;
        }

        @NotNull
        /* renamed from: b */
        public final RemoteDataInfo invoke(String str) {
            return new RemoteDataInfo(String.valueOf(this.f37849l), str, RemoteDataSource.CONTACT, this.f37850m);
        }
    }

    public ContactRemoteDataProvider(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull Contact contact, @NotNull RemoteDataApiClient remoteDataApiClient, @NotNull RemoteDataUrlFactory remoteDataUrlFactory) {
        super(RemoteDataSource.CONTACT, new RemoteDataStore(context, airshipRuntimeConfig.getConfigOptions().appKey, "ua_remotedata_contact.db"), preferenceDataStore, false);
        this.f37839h = contact;
        this.f37840i = remoteDataApiClient;
        this.f37841j = remoteDataUrlFactory;
    }

    private final Uri e(String str, Locale locale, int i10) {
        return this.f37841j.createContactUrl(str, locale, i10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: com.urbanairship.remotedata.RemoteDataInfo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009c A[PHI: r11 
      PHI: (r11v2 java.lang.Object) = (r11v5 java.lang.Object), (r11v1 java.lang.Object) binds: [B:27:0x0099, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object fetchRemoteData(@org.jetbrains.annotations.NotNull java.util.Locale r8, int r9, com.urbanairship.remotedata.RemoteDataInfo r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<com.urbanairship.remotedata.RemoteDataApiClient.Result>> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.urbanairship.remotedata.ContactRemoteDataProvider.a
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.remotedata.ContactRemoteDataProvider$a r0 = (com.urbanairship.remotedata.ContactRemoteDataProvider.a) r0
            int r1 = r0.f37848w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37848w = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.remotedata.ContactRemoteDataProvider$a r0 = new com.urbanairship.remotedata.ContactRemoteDataProvider$a
            r0.<init>(r7, r11)
        L_0x0018:
            r6 = r0
            java.lang.Object r11 = r6.f37846u
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f37848w
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0049
            if (r1 == r3) goto L_0x0036
            if (r1 != r2) goto L_0x002e
            sk.u.b(r11)
            goto L_0x009c
        L_0x002e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0036:
            int r9 = r6.f37845t
            java.lang.Object r8 = r6.f37844s
            r10 = r8
            com.urbanairship.remotedata.RemoteDataInfo r10 = (com.urbanairship.remotedata.RemoteDataInfo) r10
            java.lang.Object r8 = r6.f37843r
            java.util.Locale r8 = (java.util.Locale) r8
            java.lang.Object r1 = r6.f37842q
            com.urbanairship.remotedata.ContactRemoteDataProvider r1 = (com.urbanairship.remotedata.ContactRemoteDataProvider) r1
            sk.u.b(r11)
            goto L_0x0060
        L_0x0049:
            sk.u.b(r11)
            com.urbanairship.contacts.Contact r11 = r7.f37839h
            r6.f37842q = r7
            r6.f37843r = r8
            r6.f37844s = r10
            r6.f37845t = r9
            r6.f37848w = r3
            java.lang.Object r11 = r11.stableContactId$urbanairship_core_release(r6)
            if (r11 != r0) goto L_0x005f
            return r0
        L_0x005f:
            r1 = r7
        L_0x0060:
            java.lang.String r11 = (java.lang.String) r11
            android.net.Uri r8 = r1.e(r11, r8, r9)
            r9 = 0
            if (r10 == 0) goto L_0x006e
            java.lang.String r3 = r10.getUrl()
            goto L_0x006f
        L_0x006e:
            r3 = r9
        L_0x006f:
            java.lang.String r4 = java.lang.String.valueOf(r8)
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r4)
            if (r3 == 0) goto L_0x007f
            java.lang.String r10 = r10.getLastModified()
            r4 = r10
            goto L_0x0080
        L_0x007f:
            r4 = r9
        L_0x0080:
            com.urbanairship.remotedata.RemoteDataApiClient r1 = r1.f37840i
            com.urbanairship.http.RequestAuth$ContactTokenAuth r3 = new com.urbanairship.http.RequestAuth$ContactTokenAuth
            r3.<init>(r11)
            com.urbanairship.remotedata.ContactRemoteDataProvider$b r5 = new com.urbanairship.remotedata.ContactRemoteDataProvider$b
            r5.<init>(r8, r11)
            r6.f37842q = r9
            r6.f37843r = r9
            r6.f37844s = r9
            r6.f37848w = r2
            r2 = r8
            java.lang.Object r11 = r1.fetch$urbanairship_core_release(r2, r3, r4, r5, r6)
            if (r11 != r0) goto L_0x009c
            return r0
        L_0x009c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.ContactRemoteDataProvider.fetchRemoteData(java.util.Locale, int, com.urbanairship.remotedata.RemoteDataInfo, kotlin.coroutines.d):java.lang.Object");
    }

    public boolean isRemoteDataInfoUpToDate(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Locale locale, int i10) {
        ContactIdUpdate currentContactIdUpdate$urbanairship_core_release;
        Uri e10;
        if (remoteDataInfo.getSource() == RemoteDataSource.CONTACT && (currentContactIdUpdate$urbanairship_core_release = this.f37839h.getCurrentContactIdUpdate$urbanairship_core_release()) != null && currentContactIdUpdate$urbanairship_core_release.isStable() && Intrinsics.a(currentContactIdUpdate$urbanairship_core_release.getContactId(), remoteDataInfo.getContactId()) && (e10 = e(currentContactIdUpdate$urbanairship_core_release.getContactId(), locale, i10)) != null) {
            return Intrinsics.a(e10.toString(), remoteDataInfo.getUrl());
        }
        return false;
    }
}
