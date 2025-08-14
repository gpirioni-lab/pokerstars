package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@VisibleForTesting
public final class zzpg extends zzjy {
    private static final String zza = zza.UNIVERSAL_ANALYTICS.toString();
    private static final List zzb = Arrays.asList(new String[]{ProductAction.ACTION_DETAIL, ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, "remove", "purchase", "refund"});
    private static final Pattern zzc = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzd = Pattern.compile("metric(\\d+)");
    private static final zzsx zze = zzsx.zzi("", SessionDescription.SUPPORTED_SDP_VERSION, mpsrvConstants.PYRC2LFalse);
    private static final zzsw zzf = zzsw.zzc("transactionId", "&ti", "transactionAffiliation", "&ta", "transactionTax", "&tt", "transactionShipping", "&ts", "transactionTotal", "&tr", "transactionCurrency", "&cu");
    private static final zzsw zzg = zzsw.zzc(AppMeasurementSdk.ConditionalUserProperty.NAME, "&in", WebComponentsConstants.SKU, "&ic", "category", "&iv", "price", "&ip", FirebaseAnalytics.Param.QUANTITY, "&iq", "currency", "&cu");
    private final zzjs zzh;
    private final zzib zzi;
    private Map zzj;

    public zzpg(Context context, zzib zzib) {
        zzjs zzjs = new zzjs(context);
        this.zzi = zzib;
        this.zzh = zzjs;
    }

    private static final Map zzb(zzqz zzqz) {
        Preconditions.checkNotNull(zzqz);
        Preconditions.checkArgument(zzqz instanceof zzrh);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzrl.zze(zzqz);
        Object zzg2 = zzrl.zzg(zzqz);
        Preconditions.checkState(zzg2 instanceof Map);
        for (Map.Entry entry : ((Map) zzg2).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private static final Double zzc(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                throw new RuntimeException("Cannot convert the object to Double: ".concat(String.valueOf(e10.getMessage())));
            }
        } else if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        } else {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            throw new RuntimeException("Cannot convert the object to Double: ".concat(String.valueOf(obj.toString())));
        }
    }

    private static final Integer zze(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                throw new RuntimeException("Cannot convert the object to Integer: ".concat(String.valueOf(e10.getMessage())));
            }
        } else if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        } else {
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            throw new RuntimeException("Cannot convert the object to Integer: ".concat(String.valueOf(obj.toString())));
        }
    }

    private static final Map zzf(zzqz zzqz) {
        Map zzb2 = zzb(zzqz);
        String str = (String) zzb2.get("&aip");
        if (str != null && zze.contains(str.toLowerCase())) {
            zzb2.remove("&aip");
        }
        return zzb2;
    }

    private static final Product zzg(Map map) {
        Product product = new Product();
        Object obj = map.get(TtmlNode.ATTR_ID);
        if (obj != null) {
            product.setId(obj.toString());
        }
        Object obj2 = map.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
        if (obj2 != null) {
            product.setName(obj2.toString());
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(obj3.toString());
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(obj4.toString());
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(obj5.toString());
        }
        Object obj6 = map.get(FirebaseAnalytics.Param.COUPON);
        if (obj6 != null) {
            product.setCouponCode(obj6.toString());
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zze(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzc(obj8).doubleValue());
        }
        Object obj9 = map.get(FirebaseAnalytics.Param.QUANTITY);
        if (obj9 != null) {
            product.setQuantity(zze(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzc.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    zzho.zze("illegal number in custom dimension value: ".concat(String.valueOf(str)));
                }
            } else {
                Matcher matcher2 = zzd.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zze(map.get(str)).intValue());
                    } catch (NumberFormatException unused2) {
                        zzho.zze("illegal number in custom metric value: ".concat(String.valueOf(str)));
                    }
                }
            }
        }
        return product;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0203, code lost:
        r6 = (java.util.Map) r9.get(r4);
        r0 = (java.util.List) r6.get("products");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0212, code lost:
        if (r0 == null) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0214, code lost:
        r7 = r0.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x021c, code lost:
        if (r7.hasNext() == false) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:?, code lost:
        r5.addProduct(zzg((java.util.Map) r7.next()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x022c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:?, code lost:
        com.google.android.gms.internal.gtm.zzho.zza("Failed to extract a product from event data. ".concat(java.lang.String.valueOf(r0.getMessage())));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0241, code lost:
        if (r6.containsKey("actionField") == false) goto L_0x02e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0243, code lost:
        r0 = (java.util.Map) r6.get("actionField");
        r2 = new com.google.android.gms.analytics.ecommerce.ProductAction(r4);
        r3 = r0.get(com.google.android.exoplayer2.text.ttml.TtmlNode.ATTR_ID);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0252, code lost:
        if (r3 == null) goto L_0x025b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0254, code lost:
        r2.setTransactionId(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x025b, code lost:
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.AFFILIATION);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0261, code lost:
        if (r3 == null) goto L_0x026a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0263, code lost:
        r2.setTransactionAffiliation(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x026a, code lost:
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.COUPON);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0270, code lost:
        if (r3 == null) goto L_0x0279;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0272, code lost:
        r2.setTransactionCouponCode(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0279, code lost:
        r3 = r0.get("list");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x027d, code lost:
        if (r3 == null) goto L_0x0286;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x027f, code lost:
        r2.setProductActionList(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0286, code lost:
        r3 = r0.get("option");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x028c, code lost:
        if (r3 == null) goto L_0x0295;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x028e, code lost:
        r2.setCheckoutOptions(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0295, code lost:
        r3 = r0.get("revenue");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x029b, code lost:
        if (r3 == null) goto L_0x02a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x029d, code lost:
        r2.setTransactionRevenue(zzc(r3).doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x02a8, code lost:
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.TAX);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x02ae, code lost:
        if (r3 == null) goto L_0x02bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x02b0, code lost:
        r2.setTransactionTax(zzc(r3).doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x02bb, code lost:
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.SHIPPING);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x02c1, code lost:
        if (r3 == null) goto L_0x02ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x02c3, code lost:
        r2.setTransactionShipping(zzc(r3).doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x02ce, code lost:
        r0 = r0.get("step");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x02d4, code lost:
        if (r0 == null) goto L_0x02e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x02d6, code lost:
        r2.setCheckoutStep(zze(r0).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x02e2, code lost:
        r2 = new com.google.android.gms.analytics.ecommerce.ProductAction(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x02e7, code lost:
        r5.setProductAction(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x02eb, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:?, code lost:
        com.google.android.gms.internal.gtm.zzho.zza("Failed to extract a product action from event data. ".concat(java.lang.String.valueOf(r0.getMessage())));
     */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0305 A[Catch:{ RuntimeException -> 0x013d, all -> 0x043e }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009f A[Catch:{ RuntimeException -> 0x013d, all -> 0x043e }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ac A[Catch:{ RuntimeException -> 0x013d, all -> 0x043e }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d2 A[SYNTHETIC, Splitter:B:62:0x00d2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.gtm.zzqz zza(com.google.android.gms.internal.gtm.zzie r19, com.google.android.gms.internal.gtm.zzqz... r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            java.lang.String r2 = "actionField"
            java.lang.String r3 = "promoView"
            java.lang.String r4 = "&cu"
            java.lang.String r5 = "&t"
            java.lang.String r6 = "promoClick"
            r7 = 1
            com.google.android.gms.common.internal.Preconditions.checkArgument(r7)
            int r8 = r0.length
            r9 = 0
            if (r8 <= 0) goto L_0x0018
            r10 = 1
            goto L_0x0019
        L_0x0018:
            r10 = 0
        L_0x0019:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r10)
            com.google.android.gms.internal.gtm.zzib r11 = r1.zzi     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzgz r11 = r11.zza()     // Catch:{ all -> 0x043e }
            android.os.Bundle r11 = r11.zza()     // Catch:{ all -> 0x043e }
            java.util.Map r11 = com.google.android.gms.internal.gtm.zzrl.zzh(r11)     // Catch:{ all -> 0x043e }
            r1.zzj = r11     // Catch:{ all -> 0x043e }
            r11 = r0[r9]     // Catch:{ all -> 0x043e }
            if (r8 <= r7) goto L_0x0033
            r12 = r0[r7]     // Catch:{ all -> 0x043e }
            goto L_0x003a
        L_0x0033:
            com.google.android.gms.internal.gtm.zzra r12 = new com.google.android.gms.internal.gtm.zzra     // Catch:{ all -> 0x043e }
            java.lang.Boolean r13 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x043e }
            r12.<init>(r13)     // Catch:{ all -> 0x043e }
        L_0x003a:
            r13 = 2
            if (r8 <= r13) goto L_0x0040
            r13 = r0[r13]     // Catch:{ all -> 0x043e }
            goto L_0x0047
        L_0x0040:
            com.google.android.gms.internal.gtm.zzra r13 = new com.google.android.gms.internal.gtm.zzra     // Catch:{ all -> 0x043e }
            java.lang.Boolean r14 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x043e }
            r13.<init>(r14)     // Catch:{ all -> 0x043e }
        L_0x0047:
            r14 = 3
            if (r8 <= r14) goto L_0x004d
            r14 = r0[r14]     // Catch:{ all -> 0x043e }
            goto L_0x004f
        L_0x004d:
            com.google.android.gms.internal.gtm.zzrd r14 = com.google.android.gms.internal.gtm.zzrd.zze     // Catch:{ all -> 0x043e }
        L_0x004f:
            r15 = 4
            if (r8 <= r15) goto L_0x0055
            r15 = r0[r15]     // Catch:{ all -> 0x043e }
            goto L_0x0057
        L_0x0055:
            com.google.android.gms.internal.gtm.zzrd r15 = com.google.android.gms.internal.gtm.zzrd.zze     // Catch:{ all -> 0x043e }
        L_0x0057:
            r7 = 5
            if (r8 <= r7) goto L_0x005d
            r7 = r0[r7]     // Catch:{ all -> 0x043e }
            goto L_0x0064
        L_0x005d:
            com.google.android.gms.internal.gtm.zzra r7 = new com.google.android.gms.internal.gtm.zzra     // Catch:{ all -> 0x043e }
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x043e }
            r7.<init>(r9)     // Catch:{ all -> 0x043e }
        L_0x0064:
            r9 = 6
            if (r8 <= r9) goto L_0x006a
            r9 = r0[r9]     // Catch:{ all -> 0x043e }
            goto L_0x0071
        L_0x006a:
            com.google.android.gms.internal.gtm.zzra r9 = new com.google.android.gms.internal.gtm.zzra     // Catch:{ all -> 0x043e }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x043e }
            r9.<init>(r10)     // Catch:{ all -> 0x043e }
        L_0x0071:
            r10 = 7
            if (r8 <= r10) goto L_0x0077
            r10 = r0[r10]     // Catch:{ all -> 0x043e }
            goto L_0x0079
        L_0x0077:
            com.google.android.gms.internal.gtm.zzrd r10 = com.google.android.gms.internal.gtm.zzrd.zze     // Catch:{ all -> 0x043e }
        L_0x0079:
            r17 = r5
            r5 = 8
            if (r8 <= r5) goto L_0x0082
            r0 = r0[r5]     // Catch:{ all -> 0x043e }
            goto L_0x0089
        L_0x0082:
            com.google.android.gms.internal.gtm.zzra r0 = new com.google.android.gms.internal.gtm.zzra     // Catch:{ all -> 0x043e }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x043e }
            r0.<init>(r5)     // Catch:{ all -> 0x043e }
        L_0x0089:
            boolean r5 = r11 instanceof com.google.android.gms.internal.gtm.zzrh     // Catch:{ all -> 0x043e }
            com.google.android.gms.common.internal.Preconditions.checkArgument(r5)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzrd r5 = com.google.android.gms.internal.gtm.zzrd.zze     // Catch:{ all -> 0x043e }
            if (r14 == r5) goto L_0x0099
            boolean r8 = r14 instanceof com.google.android.gms.internal.gtm.zzrh     // Catch:{ all -> 0x043e }
            if (r8 == 0) goto L_0x0097
            goto L_0x0099
        L_0x0097:
            r8 = 0
            goto L_0x009a
        L_0x0099:
            r8 = 1
        L_0x009a:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r8)     // Catch:{ all -> 0x043e }
            if (r15 == r5) goto L_0x00a6
            boolean r8 = r15 instanceof com.google.android.gms.internal.gtm.zzrh     // Catch:{ all -> 0x043e }
            if (r8 == 0) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r8 = 0
            goto L_0x00a7
        L_0x00a6:
            r8 = 1
        L_0x00a7:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r8)     // Catch:{ all -> 0x043e }
            if (r10 == r5) goto L_0x00b4
            boolean r8 = r10 instanceof com.google.android.gms.internal.gtm.zzrh     // Catch:{ all -> 0x043e }
            if (r8 == 0) goto L_0x00b1
            goto L_0x00b4
        L_0x00b1:
            r16 = 0
            goto L_0x00b6
        L_0x00b4:
            r16 = 1
        L_0x00b6:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r16)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzjs r8 = r1.zzh     // Catch:{ all -> 0x043e }
            r16 = r15
            java.lang.String r15 = "_GTM_DEFAULT_TRACKER_"
            com.google.android.gms.analytics.Tracker r8 = r8.zza(r15)     // Catch:{ all -> 0x043e }
            boolean r0 = com.google.android.gms.internal.gtm.zzjx.zzg(r0)     // Catch:{ all -> 0x043e }
            r8.enableAdvertisingIdCollection(r0)     // Catch:{ all -> 0x043e }
            boolean r0 = com.google.android.gms.internal.gtm.zzjx.zzg(r7)     // Catch:{ all -> 0x043e }
            java.lang.String r7 = "name"
            if (r0 == 0) goto L_0x0305
            com.google.android.gms.analytics.HitBuilders$ScreenViewBuilder r5 = new com.google.android.gms.analytics.HitBuilders$ScreenViewBuilder     // Catch:{ all -> 0x043e }
            r5.<init>()     // Catch:{ all -> 0x043e }
            java.util.Map r0 = zzf(r11)     // Catch:{ all -> 0x043e }
            r5.setAll(r0)     // Catch:{ all -> 0x043e }
            boolean r9 = com.google.android.gms.internal.gtm.zzjx.zzg(r9)     // Catch:{ all -> 0x043e }
            if (r9 == 0) goto L_0x00ed
            java.util.Map r9 = r1.zzj     // Catch:{ all -> 0x043e }
            java.lang.String r10 = "ecommerce"
            java.lang.Object r9 = r9.get(r10)     // Catch:{ all -> 0x043e }
            goto L_0x00f4
        L_0x00ed:
            com.google.android.gms.internal.gtm.zzrl.zze(r10)     // Catch:{ all -> 0x043e }
            java.lang.Object r9 = com.google.android.gms.internal.gtm.zzrl.zzg(r10)     // Catch:{ all -> 0x043e }
        L_0x00f4:
            boolean r10 = r9 instanceof java.util.Map     // Catch:{ all -> 0x043e }
            if (r10 == 0) goto L_0x02fd
            java.util.Map r9 = (java.util.Map) r9     // Catch:{ all -> 0x043e }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x043e }
            if (r0 != 0) goto L_0x010a
            java.lang.String r0 = "currencyCode"
            java.lang.Object r0 = r9.get(r0)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x043e }
        L_0x010a:
            if (r0 == 0) goto L_0x010f
            r5.set(r4, r0)     // Catch:{ all -> 0x043e }
        L_0x010f:
            java.lang.String r0 = "impressions"
            java.lang.Object r0 = r9.get(r0)     // Catch:{ all -> 0x043e }
            boolean r4 = r0 instanceof java.util.List     // Catch:{ all -> 0x043e }
            java.lang.String r10 = "Failed to extract a product from event data. "
            java.lang.String r11 = "list"
            if (r4 == 0) goto L_0x014e
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x043e }
            java.util.Iterator r4 = r0.iterator()     // Catch:{ all -> 0x043e }
        L_0x0123:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x014e
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x043e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x043e }
            com.google.android.gms.analytics.ecommerce.Product r12 = zzg(r0)     // Catch:{ RuntimeException -> 0x013d }
            java.lang.Object r0 = r0.get(r11)     // Catch:{ RuntimeException -> 0x013d }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ RuntimeException -> 0x013d }
            r5.addImpression(r12, r0)     // Catch:{ RuntimeException -> 0x013d }
            goto L_0x0123
        L_0x013d:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x043e }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = r10.concat(r0)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x043e }
            goto L_0x0123
        L_0x014e:
            boolean r0 = r9.containsKey(r6)     // Catch:{ all -> 0x043e }
            java.lang.String r4 = "promotions"
            if (r0 == 0) goto L_0x0163
            java.lang.Object r0 = r9.get(r6)     // Catch:{ all -> 0x043e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x043e }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x043e }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x043e }
            goto L_0x0177
        L_0x0163:
            boolean r0 = r9.containsKey(r3)     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x0176
            java.lang.Object r0 = r9.get(r3)     // Catch:{ all -> 0x043e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x043e }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x043e }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x043e }
            goto L_0x0177
        L_0x0176:
            r0 = 0
        L_0x0177:
            java.lang.String r3 = "id"
            if (r0 == 0) goto L_0x01eb
            java.util.Iterator r4 = r0.iterator()     // Catch:{ all -> 0x043e }
        L_0x017f:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x01d7
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x043e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x043e }
            com.google.android.gms.analytics.ecommerce.Promotion r12 = new com.google.android.gms.analytics.ecommerce.Promotion     // Catch:{ RuntimeException -> 0x01c4 }
            r12.<init>()     // Catch:{ RuntimeException -> 0x01c4 }
            java.lang.Object r13 = r0.get(r3)     // Catch:{ RuntimeException -> 0x01c4 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ RuntimeException -> 0x01c4 }
            if (r13 == 0) goto L_0x019b
            r12.setId(r13)     // Catch:{ RuntimeException -> 0x01c4 }
        L_0x019b:
            java.lang.Object r13 = r0.get(r7)     // Catch:{ RuntimeException -> 0x01c4 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ RuntimeException -> 0x01c4 }
            if (r13 == 0) goto L_0x01a6
            r12.setName(r13)     // Catch:{ RuntimeException -> 0x01c4 }
        L_0x01a6:
            java.lang.String r13 = "creative"
            java.lang.Object r13 = r0.get(r13)     // Catch:{ RuntimeException -> 0x01c4 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ RuntimeException -> 0x01c4 }
            if (r13 == 0) goto L_0x01b3
            r12.setCreative(r13)     // Catch:{ RuntimeException -> 0x01c4 }
        L_0x01b3:
            java.lang.String r13 = "position"
            java.lang.Object r0 = r0.get(r13)     // Catch:{ RuntimeException -> 0x01c4 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ RuntimeException -> 0x01c4 }
            if (r0 == 0) goto L_0x01c0
            r12.setPosition(r0)     // Catch:{ RuntimeException -> 0x01c4 }
        L_0x01c0:
            r5.addPromotion(r12)     // Catch:{ RuntimeException -> 0x01c4 }
            goto L_0x017f
        L_0x01c4:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x043e }
            java.lang.String r12 = "Failed to extract a promotion from event data. "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = r12.concat(r0)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x043e }
            goto L_0x017f
        L_0x01d7:
            boolean r0 = r9.containsKey(r6)     // Catch:{ all -> 0x043e }
            java.lang.String r4 = "&promoa"
            if (r0 == 0) goto L_0x01e6
            java.lang.String r0 = "click"
            r5.set(r4, r0)     // Catch:{ all -> 0x043e }
            goto L_0x02fd
        L_0x01e6:
            java.lang.String r0 = "view"
            r5.set(r4, r0)     // Catch:{ all -> 0x043e }
        L_0x01eb:
            java.util.List r0 = zzb     // Catch:{ all -> 0x043e }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x043e }
        L_0x01f1:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x043e }
            if (r4 == 0) goto L_0x02fd
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x043e }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x043e }
            boolean r6 = r9.containsKey(r4)     // Catch:{ all -> 0x043e }
            if (r6 == 0) goto L_0x01f1
            java.lang.Object r0 = r9.get(r4)     // Catch:{ all -> 0x043e }
            r6 = r0
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ all -> 0x043e }
            java.lang.String r0 = "products"
            java.lang.Object r0 = r6.get(r0)     // Catch:{ all -> 0x043e }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x023d
            java.util.Iterator r7 = r0.iterator()     // Catch:{ all -> 0x043e }
        L_0x0218:
            boolean r0 = r7.hasNext()     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x023d
            java.lang.Object r0 = r7.next()     // Catch:{ all -> 0x043e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x043e }
            com.google.android.gms.analytics.ecommerce.Product r0 = zzg(r0)     // Catch:{ RuntimeException -> 0x022c }
            r5.addProduct(r0)     // Catch:{ RuntimeException -> 0x022c }
            goto L_0x0218
        L_0x022c:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x043e }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = r10.concat(r0)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x043e }
            goto L_0x0218
        L_0x023d:
            boolean r0 = r6.containsKey(r2)     // Catch:{ RuntimeException -> 0x02eb }
            if (r0 == 0) goto L_0x02e2
            java.lang.Object r0 = r6.get(r2)     // Catch:{ RuntimeException -> 0x02eb }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ RuntimeException -> 0x02eb }
            com.google.android.gms.analytics.ecommerce.ProductAction r2 = new com.google.android.gms.analytics.ecommerce.ProductAction     // Catch:{ RuntimeException -> 0x02eb }
            r2.<init>(r4)     // Catch:{ RuntimeException -> 0x02eb }
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x025b
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionId(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x025b:
            java.lang.String r3 = "affiliation"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x026a
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionAffiliation(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x026a:
            java.lang.String r3 = "coupon"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x0279
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionCouponCode(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x0279:
            java.lang.Object r3 = r0.get(r11)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x0286
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setProductActionList(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x0286:
            java.lang.String r3 = "option"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x0295
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setCheckoutOptions(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x0295:
            java.lang.String r3 = "revenue"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x02a8
            java.lang.Double r3 = zzc(r3)     // Catch:{ RuntimeException -> 0x02eb }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionRevenue(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x02a8:
            java.lang.String r3 = "tax"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x02bb
            java.lang.Double r3 = zzc(r3)     // Catch:{ RuntimeException -> 0x02eb }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionTax(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x02bb:
            java.lang.String r3 = "shipping"
            java.lang.Object r3 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r3 == 0) goto L_0x02ce
            java.lang.Double r3 = zzc(r3)     // Catch:{ RuntimeException -> 0x02eb }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setTransactionShipping(r3)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x02ce:
            java.lang.String r3 = "step"
            java.lang.Object r0 = r0.get(r3)     // Catch:{ RuntimeException -> 0x02eb }
            if (r0 == 0) goto L_0x02e7
            java.lang.Integer r0 = zze(r0)     // Catch:{ RuntimeException -> 0x02eb }
            int r0 = r0.intValue()     // Catch:{ RuntimeException -> 0x02eb }
            r2.setCheckoutStep(r0)     // Catch:{ RuntimeException -> 0x02eb }
            goto L_0x02e7
        L_0x02e2:
            com.google.android.gms.analytics.ecommerce.ProductAction r2 = new com.google.android.gms.analytics.ecommerce.ProductAction     // Catch:{ RuntimeException -> 0x02eb }
            r2.<init>(r4)     // Catch:{ RuntimeException -> 0x02eb }
        L_0x02e7:
            r5.setProductAction(r2)     // Catch:{ RuntimeException -> 0x02eb }
            goto L_0x02fd
        L_0x02eb:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x043e }
            java.lang.String r2 = "Failed to extract a product action from event data. "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = r2.concat(r0)     // Catch:{ all -> 0x043e }
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x043e }
        L_0x02fd:
            java.util.Map r0 = r5.build()     // Catch:{ all -> 0x043e }
            r8.send(r0)     // Catch:{ all -> 0x043e }
            goto L_0x0312
        L_0x0305:
            boolean r0 = com.google.android.gms.internal.gtm.zzjx.zzg(r12)     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x0315
            java.util.Map r0 = zzf(r11)     // Catch:{ all -> 0x043e }
            r8.send(r0)     // Catch:{ all -> 0x043e }
        L_0x0312:
            r2 = 0
            goto L_0x0439
        L_0x0315:
            boolean r0 = com.google.android.gms.internal.gtm.zzjx.zzg(r13)     // Catch:{ all -> 0x043e }
            if (r0 == 0) goto L_0x0432
            java.util.Map r0 = r1.zzj     // Catch:{ all -> 0x043e }
            java.lang.String r2 = "transactionId"
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x043e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x043e }
            if (r0 != 0) goto L_0x032d
            java.lang.String r0 = "Cannot find transactionId in data layer."
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x043e }
            goto L_0x0312
        L_0x032d:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x043e }
            r2.<init>()     // Catch:{ all -> 0x043e }
            java.util.Map r3 = zzf(r11)     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r4 = "transaction"
            r6 = r17
            r3.put(r6, r4)     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r14 != r5) goto L_0x0342
            com.google.android.gms.internal.gtm.zzsw r4 = zzf     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x0346
        L_0x0342:
            java.util.Map r4 = zzb(r14)     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x0346:
            java.util.Set r4 = r4.entrySet()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x034e:
            boolean r5 = r4.hasNext()     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r5 == 0) goto L_0x0372
            java.lang.Object r5 = r4.next()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Map r9 = r1.zzj     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r10 = r5.getKey()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r9 = r9.get(r10)     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r9 == 0) goto L_0x034e
            java.lang.Object r5 = r5.getValue()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IllegalArgumentException -> 0x042a }
            r3.put(r5, r9)     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x034e
        L_0x0372:
            r2.add(r3)     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r3 = "transactionProducts"
            java.util.Map r4 = r1.zzj     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r3 = r4.get(r3)     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r3 != 0) goto L_0x0381
            r3 = 0
            goto L_0x03a2
        L_0x0381:
            boolean r4 = r3 instanceof java.util.List     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r4 == 0) goto L_0x0422
            java.util.List r3 = (java.util.List) r3     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Iterator r4 = r3.iterator()     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x038b:
            boolean r5 = r4.hasNext()     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r5 == 0) goto L_0x03a2
            java.lang.Object r5 = r4.next()     // Catch:{ IllegalArgumentException -> 0x042a }
            boolean r5 = r5 instanceof java.util.Map     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r5 == 0) goto L_0x039a
            goto L_0x038b
        L_0x039a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r2 = "Each element of transactionProducts should be of type Map."
            r0.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x042a }
            throw r0     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x03a2:
            if (r3 == 0) goto L_0x040e
            java.util.Iterator r3 = r3.iterator()     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x03a8:
            boolean r4 = r3.hasNext()     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r4 == 0) goto L_0x040e
            java.lang.Object r4 = r3.next()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r5 = r4.get(r7)     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r5 != 0) goto L_0x03c1
            java.lang.String r0 = "Unable to send transaction item hit due to missing 'name' field."
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x0312
        L_0x03c1:
            java.util.Map r5 = zzf(r11)     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r9 = "item"
            r5.put(r6, r9)     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r9 = "&ti"
            r5.put(r9, r0)     // Catch:{ IllegalArgumentException -> 0x042a }
            com.google.android.gms.internal.gtm.zzrd r9 = com.google.android.gms.internal.gtm.zzrd.zze     // Catch:{ IllegalArgumentException -> 0x042a }
            r15 = r16
            if (r15 != r9) goto L_0x03d8
            com.google.android.gms.internal.gtm.zzsw r9 = zzg     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x03dc
        L_0x03d8:
            java.util.Map r9 = zzb(r15)     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x03dc:
            java.util.Set r9 = r9.entrySet()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x03e4:
            boolean r10 = r9.hasNext()     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r10 == 0) goto L_0x0408
            java.lang.Object r10 = r9.next()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r12 = r10.getKey()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.Object r12 = r4.get(r12)     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r12 == 0) goto L_0x03e4
            java.lang.Object r10 = r10.getValue()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r12 = r12.toString()     // Catch:{ IllegalArgumentException -> 0x042a }
            r5.put(r10, r12)     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x03e4
        L_0x0408:
            r2.add(r5)     // Catch:{ IllegalArgumentException -> 0x042a }
            r16 = r15
            goto L_0x03a8
        L_0x040e:
            java.util.Iterator r0 = r2.iterator()     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x0412:
            boolean r2 = r0.hasNext()     // Catch:{ IllegalArgumentException -> 0x042a }
            if (r2 == 0) goto L_0x0312
            java.lang.Object r2 = r0.next()     // Catch:{ IllegalArgumentException -> 0x042a }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ IllegalArgumentException -> 0x042a }
            r8.send(r2)     // Catch:{ IllegalArgumentException -> 0x042a }
            goto L_0x0412
        L_0x0422:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x042a }
            java.lang.String r2 = "transactionProducts should be of type List."
            r0.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x042a }
            throw r0     // Catch:{ IllegalArgumentException -> 0x042a }
        L_0x042a:
            r0 = move-exception
            java.lang.String r2 = "Unable to send transaction"
            com.google.android.gms.internal.gtm.zzho.zzb(r2, r0)     // Catch:{ all -> 0x043e }
            goto L_0x0312
        L_0x0432:
            java.lang.String r0 = "Ignoring unknown tag."
            com.google.android.gms.internal.gtm.zzho.zze(r0)     // Catch:{ all -> 0x043e }
            goto L_0x0312
        L_0x0439:
            r1.zzj = r2
            com.google.android.gms.internal.gtm.zzrd r0 = com.google.android.gms.internal.gtm.zzrd.zze
            return r0
        L_0x043e:
            r0 = move-exception
            r2 = 0
            r1.zzj = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzpg.zza(com.google.android.gms.internal.gtm.zzie, com.google.android.gms.internal.gtm.zzqz[]):com.google.android.gms.internal.gtm.zzqz");
    }
}
