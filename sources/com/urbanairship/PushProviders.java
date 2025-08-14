package com.urbanairship;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.base.Supplier;
import com.urbanairship.push.PushProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PushProviders {

    /* renamed from: a  reason: collision with root package name */
    private final List<PushProvider> f36286a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<PushProvider> f36287b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final AirshipConfigOptions f36288c;

    private static class a implements Supplier<PushProviders> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f36289a;

        /* renamed from: b  reason: collision with root package name */
        private final AirshipConfigOptions f36290b;

        /* renamed from: c  reason: collision with root package name */
        PushProviders f36291c = null;

        public a(Context context, AirshipConfigOptions airshipConfigOptions) {
            this.f36289a = context;
            this.f36290b = airshipConfigOptions;
        }

        @Nullable
        /* renamed from: a */
        public synchronized PushProviders get() {
            if (this.f36291c == null) {
                this.f36291c = PushProviders.g(this.f36289a, this.f36290b);
            }
            return this.f36291c;
        }
    }

    @VisibleForTesting
    protected PushProviders(@NonNull AirshipConfigOptions airshipConfigOptions) {
        this.f36288c = airshipConfigOptions;
    }

    private List<String> a() {
        ArrayList arrayList = new ArrayList();
        if (this.f36288c.allowedTransports.contains("FCM")) {
            arrayList.add("com.urbanairship.push.fcm.FcmPushProvider");
        }
        if (this.f36288c.allowedTransports.contains(AirshipConfigOptions.ADM_TRANSPORT)) {
            arrayList.add("com.urbanairship.push.adm.AdmPushProvider");
        }
        if (this.f36288c.allowedTransports.contains(AirshipConfigOptions.HMS_TRANSPORT)) {
            arrayList.add("com.urbanairship.push.hms.HmsPushProvider");
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0041, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        r9 = r7;
        r7 = null;
        r4 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004e, code lost:
        r9 = r7;
        r7 = null;
        r4 = r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[ExcHandler: ClassNotFoundException (unused java.lang.ClassNotFoundException), SYNTHETIC, Splitter:B:7:0x0027] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0018 A[SYNTHETIC] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.urbanairship.push.PushProvider> b() {
        /*
            r10 = this;
            java.lang.String r0 = "Unable to create provider %s"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.urbanairship.AirshipConfigOptions r2 = r10.f36288c
            com.urbanairship.push.PushProvider r2 = r2.customPushProvider
            if (r2 == 0) goto L_0x0010
            r1.add(r2)
        L_0x0010:
            java.util.List r2 = r10.a()
            java.util.Iterator r2 = r2.iterator()
        L_0x0018:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x005f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            r5 = 0
            r6 = 1
            java.lang.Class r7 = java.lang.Class.forName(r3)     // Catch:{ InstantiationException -> 0x004d, IllegalAccessException -> 0x0041, ClassNotFoundException -> 0x003f }
            java.lang.Object r7 = r7.newInstance()     // Catch:{ InstantiationException -> 0x004d, IllegalAccessException -> 0x0041, ClassNotFoundException -> 0x003f }
            com.urbanairship.push.PushProvider r7 = (com.urbanairship.push.PushProvider) r7     // Catch:{ InstantiationException -> 0x004d, IllegalAccessException -> 0x0041, ClassNotFoundException -> 0x003f }
            java.lang.String r4 = "Found provider: %s"
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ InstantiationException -> 0x003d, IllegalAccessException -> 0x003b, ClassNotFoundException -> 0x003f }
            r8[r5] = r7     // Catch:{ InstantiationException -> 0x003d, IllegalAccessException -> 0x003b, ClassNotFoundException -> 0x003f }
            com.urbanairship.UALog.v((java.lang.String) r4, (java.lang.Object[]) r8)     // Catch:{ InstantiationException -> 0x003d, IllegalAccessException -> 0x003b, ClassNotFoundException -> 0x003f }
            goto L_0x0058
        L_0x003b:
            r4 = move-exception
            goto L_0x0045
        L_0x003d:
            r4 = move-exception
            goto L_0x0051
        L_0x003f:
            goto L_0x0018
        L_0x0041:
            r7 = move-exception
            r9 = r7
            r7 = r4
            r4 = r9
        L_0x0045:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r5] = r3
            com.urbanairship.UALog.e(r4, r0, r6)
            goto L_0x0058
        L_0x004d:
            r7 = move-exception
            r9 = r7
            r7 = r4
            r4 = r9
        L_0x0051:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r5] = r3
            com.urbanairship.UALog.e(r4, r0, r6)
        L_0x0058:
            if (r7 != 0) goto L_0x005b
            goto L_0x0018
        L_0x005b:
            r1.add(r7)
            goto L_0x0018
        L_0x005f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.PushProviders.b():java.util.List");
    }

    private void d(@NonNull Context context) {
        List<PushProvider> b10 = b();
        if (b10.isEmpty()) {
            UALog.w("No push providers found!. Make sure to install either `urbanairship-fcm` or `urbanairship-adm`.", new Object[0]);
            return;
        }
        for (PushProvider next : b10) {
            if (e(next) && next.isSupported(context)) {
                this.f36286a.add(next);
                if (next.isAvailable(context)) {
                    this.f36287b.add(next);
                }
            }
        }
    }

    private boolean e(PushProvider pushProvider) {
        if (pushProvider instanceof AirshipVersionInfo) {
            AirshipVersionInfo airshipVersionInfo = (AirshipVersionInfo) pushProvider;
            if (!UAirship.getVersion().equals(airshipVersionInfo.getAirshipVersion())) {
                UALog.e("Provider: %s version %s does not match the SDK version %s. Make sure all Airship dependencies are the same version.", pushProvider, airshipVersionInfo.getAirshipVersion(), UAirship.getVersion());
                return false;
            }
        }
        String deliveryType = pushProvider.getDeliveryType();
        deliveryType.hashCode();
        char c10 = 65535;
        switch (deliveryType.hashCode()) {
            case 96426:
                if (deliveryType.equals(PushProvider.ADM_DELIVERY_TYPE)) {
                    c10 = 0;
                    break;
                }
                break;
            case 101200:
                if (deliveryType.equals("fcm")) {
                    c10 = 1;
                    break;
                }
                break;
            case 103438:
                if (deliveryType.equals(PushProvider.HMS_DELIVERY_TYPE)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (pushProvider.getPlatform() != 1) {
                    UALog.e("Invalid Provider: %s. ADM delivery is only available for Amazon platforms.", pushProvider);
                    return false;
                }
                break;
            case 1:
            case 2:
                if (pushProvider.getPlatform() != 2) {
                    UALog.e("Invalid Provider: %s. %s delivery is only available for Android platforms.", pushProvider.getDeliveryType(), pushProvider);
                    return false;
                }
                break;
        }
        return true;
    }

    static Supplier<PushProviders> f(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        return new a(context, airshipConfigOptions);
    }

    @NonNull
    static PushProviders g(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        PushProviders pushProviders = new PushProviders(airshipConfigOptions);
        pushProviders.d(context);
        return pushProviders;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PushProvider c() {
        if (!this.f36287b.isEmpty()) {
            return this.f36287b.get(0);
        }
        if (!this.f36286a.isEmpty()) {
            return this.f36286a.get(0);
        }
        return null;
    }

    @NonNull
    public List<PushProvider> getAvailableProviders() {
        return Collections.unmodifiableList(this.f36287b);
    }

    @Nullable
    public PushProvider getBestProvider(int i10) {
        for (PushProvider next : this.f36287b) {
            if (next.getPlatform() == i10) {
                return next;
            }
        }
        for (PushProvider next2 : this.f36286a) {
            if (next2.getPlatform() == i10) {
                return next2;
            }
        }
        return null;
    }

    @Nullable
    public PushProvider getProvider(int i10, @NonNull String str) {
        for (PushProvider next : this.f36286a) {
            if (i10 == next.getPlatform() && str.equals(next.getClass().toString())) {
                return next;
            }
        }
        return null;
    }
}
