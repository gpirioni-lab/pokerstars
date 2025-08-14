package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@VisibleForTesting
@ShowFirstParty
public final class zzfv extends zzfs {
    private static final String zza = zza.UNIVERSAL_ANALYTICS.toString();
    private static final String zzb = zzb.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzc = zzb.ENABLE_ECOMMERCE.toString();
    private static final String zzd = zzb.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zze = zzb.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzf = zzb.ANALYTICS_FIELDS.toString();
    private static final String zzg = zzb.TRACK_TRANSACTION.toString();
    private static final String zzh = zzb.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzi = zzb.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List zzj = Arrays.asList(new String[]{ProductAction.ACTION_DETAIL, ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, "remove", "purchase", "refund"});
    private static final Pattern zzk = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzl = Pattern.compile("metric(\\d+)");
    private static Map zzm;
    private static Map zzn;
    private final Set zzo;
    private final zzfr zzp;
    private final DataLayer zzq;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzfv(Context context, DataLayer dataLayer) {
        super(zza, new String[0]);
        zzfr zzfr = new zzfr(context);
        this.zzq = dataLayer;
        this.zzp = zzfr;
        HashSet hashSet = new HashSet();
        this.zzo = hashSet;
        hashSet.add("");
        hashSet.add(SessionDescription.SUPPORTED_SDP_VERSION);
        hashSet.add(mpsrvConstants.PYRC2LFalse);
    }

    private final String zzd(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private final Map zzh(zzam zzam) {
        if (zzam == null) {
            return new HashMap();
        }
        Map zzm2 = zzm(zzam);
        if (zzm2 == null) {
            return new HashMap();
        }
        String str = (String) zzm2.get("&aip");
        if (str != null && this.zzo.contains(str.toLowerCase())) {
            zzm2.remove("&aip");
        }
        return zzm2;
    }

    private static final void zzi(Map map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private static final boolean zzj(Map map, String str) {
        zzam zzam = (zzam) map.get(str);
        if (zzam == null) {
            return false;
        }
        return zzfu.zzf(zzfu.zzk(zzam)).booleanValue();
    }

    private static final Double zzk(Object obj) {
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

    private static final Integer zzl(Object obj) {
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

    private static final Map zzm(zzam zzam) {
        Object zzk2 = zzfu.zzk(zzam);
        if (!(zzk2 instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) zzk2).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private static final Product zzn(Map map) {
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
            product.setPosition(zzl(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzk(obj8).doubleValue());
        }
        Object obj9 = map.get(FirebaseAnalytics.Param.QUANTITY);
        if (obj9 != null) {
            product.setQuantity(zzl(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzk.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    Log.w("GoogleTagManager", "illegal number in custom dimension value: ".concat(String.valueOf(str)));
                }
            } else {
                Matcher matcher2 = zzl.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzl(map.get(str)).intValue());
                    } catch (NumberFormatException unused2) {
                        Log.w("GoogleTagManager", "illegal number in custom metric value: ".concat(String.valueOf(str)));
                    }
                }
            }
        }
        return product;
    }

    public final /* bridge */ /* synthetic */ boolean zzb() {
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v22, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v24, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc(java.util.Map r15) {
        /*
            r14 = this;
            java.lang.String r0 = "actionField"
            java.lang.String r1 = "&t"
            com.google.android.gms.tagmanager.zzfr r2 = r14.zzp
            java.lang.String r3 = "_GTM_DEFAULT_TRACKER_"
            com.google.android.gms.analytics.Tracker r2 = r2.zza(r3)
            java.lang.String r3 = "collect_adid"
            boolean r3 = zzj(r15, r3)
            r2.enableAdvertisingIdCollection(r3)
            java.lang.String r3 = zzc
            boolean r3 = zzj(r15, r3)
            java.lang.String r4 = "name"
            java.lang.String r5 = "&cu"
            r6 = 0
            java.lang.String r7 = "GoogleTagManager"
            if (r3 == 0) goto L_0x0273
            com.google.android.gms.analytics.HitBuilders$ScreenViewBuilder r1 = new com.google.android.gms.analytics.HitBuilders$ScreenViewBuilder
            r1.<init>()
            java.lang.String r3 = zzf
            java.lang.Object r3 = r15.get(r3)
            com.google.android.gms.internal.gtm.zzam r3 = (com.google.android.gms.internal.gtm.zzam) r3
            java.util.Map r3 = r14.zzh(r3)
            r1.setAll(r3)
            java.lang.String r8 = zzd
            boolean r8 = zzj(r15, r8)
            if (r8 == 0) goto L_0x004f
            com.google.android.gms.tagmanager.DataLayer r15 = r14.zzq
            java.lang.String r8 = "ecommerce"
            java.lang.Object r15 = r15.get(r8)
            boolean r8 = r15 instanceof java.util.Map
            if (r8 == 0) goto L_0x0062
            java.util.Map r15 = (java.util.Map) r15
            goto L_0x0063
        L_0x004f:
            java.lang.String r8 = zze
            java.lang.Object r15 = r15.get(r8)
            com.google.android.gms.internal.gtm.zzam r15 = (com.google.android.gms.internal.gtm.zzam) r15
            java.lang.Object r15 = com.google.android.gms.tagmanager.zzfu.zzk(r15)
            boolean r8 = r15 instanceof java.util.Map
            if (r8 == 0) goto L_0x0062
            java.util.Map r15 = (java.util.Map) r15
            goto L_0x0063
        L_0x0062:
            r15 = r6
        L_0x0063:
            if (r15 == 0) goto L_0x026b
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0075
            java.lang.String r3 = "currencyCode"
            java.lang.Object r3 = r15.get(r3)
            java.lang.String r3 = (java.lang.String) r3
        L_0x0075:
            if (r3 == 0) goto L_0x007a
            r1.set(r5, r3)
        L_0x007a:
            java.lang.String r3 = "impressions"
            java.lang.Object r3 = r15.get(r3)
            boolean r5 = r3 instanceof java.util.List
            java.lang.String r8 = "Failed to extract a product from DataLayer. "
            java.lang.String r9 = "list"
            if (r5 == 0) goto L_0x00b9
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x008e:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00b9
            java.lang.Object r5 = r3.next()
            java.util.Map r5 = (java.util.Map) r5
            com.google.android.gms.analytics.ecommerce.Product r10 = zzn(r5)     // Catch:{ RuntimeException -> 0x00a8 }
            java.lang.Object r5 = r5.get(r9)     // Catch:{ RuntimeException -> 0x00a8 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RuntimeException -> 0x00a8 }
            r1.addImpression(r10, r5)     // Catch:{ RuntimeException -> 0x00a8 }
            goto L_0x008e
        L_0x00a8:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = r8.concat(r5)
            android.util.Log.e(r7, r5)
            goto L_0x008e
        L_0x00b9:
            java.lang.String r3 = "promoClick"
            boolean r5 = r15.containsKey(r3)
            java.lang.String r10 = "promotions"
            if (r5 == 0) goto L_0x00d1
            java.lang.Object r5 = r15.get(r3)
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r5 = r5.get(r10)
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            goto L_0x00e6
        L_0x00d1:
            java.lang.String r5 = "promoView"
            boolean r11 = r15.containsKey(r5)
            if (r11 == 0) goto L_0x00e6
            java.lang.Object r5 = r15.get(r5)
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r5 = r5.get(r10)
            r6 = r5
            java.util.List r6 = (java.util.List) r6
        L_0x00e6:
            java.lang.String r5 = "id"
            if (r6 == 0) goto L_0x015a
            java.util.Iterator r6 = r6.iterator()
        L_0x00ee:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto L_0x0146
            java.lang.Object r10 = r6.next()
            java.util.Map r10 = (java.util.Map) r10
            com.google.android.gms.analytics.ecommerce.Promotion r11 = new com.google.android.gms.analytics.ecommerce.Promotion     // Catch:{ RuntimeException -> 0x0133 }
            r11.<init>()     // Catch:{ RuntimeException -> 0x0133 }
            java.lang.Object r12 = r10.get(r5)     // Catch:{ RuntimeException -> 0x0133 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ RuntimeException -> 0x0133 }
            if (r12 == 0) goto L_0x010a
            r11.setId(r12)     // Catch:{ RuntimeException -> 0x0133 }
        L_0x010a:
            java.lang.Object r12 = r10.get(r4)     // Catch:{ RuntimeException -> 0x0133 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ RuntimeException -> 0x0133 }
            if (r12 == 0) goto L_0x0115
            r11.setName(r12)     // Catch:{ RuntimeException -> 0x0133 }
        L_0x0115:
            java.lang.String r12 = "creative"
            java.lang.Object r12 = r10.get(r12)     // Catch:{ RuntimeException -> 0x0133 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ RuntimeException -> 0x0133 }
            if (r12 == 0) goto L_0x0122
            r11.setCreative(r12)     // Catch:{ RuntimeException -> 0x0133 }
        L_0x0122:
            java.lang.String r12 = "position"
            java.lang.Object r10 = r10.get(r12)     // Catch:{ RuntimeException -> 0x0133 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ RuntimeException -> 0x0133 }
            if (r10 == 0) goto L_0x012f
            r11.setPosition(r10)     // Catch:{ RuntimeException -> 0x0133 }
        L_0x012f:
            r1.addPromotion(r11)     // Catch:{ RuntimeException -> 0x0133 }
            goto L_0x00ee
        L_0x0133:
            r10 = move-exception
            java.lang.String r10 = r10.getMessage()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r11 = "Failed to extract a promotion from DataLayer. "
            java.lang.String r10 = r11.concat(r10)
            android.util.Log.e(r7, r10)
            goto L_0x00ee
        L_0x0146:
            boolean r3 = r15.containsKey(r3)
            java.lang.String r4 = "&promoa"
            if (r3 == 0) goto L_0x0155
            java.lang.String r15 = "click"
            r1.set(r4, r15)
            goto L_0x026b
        L_0x0155:
            java.lang.String r3 = "view"
            r1.set(r4, r3)
        L_0x015a:
            java.util.List r3 = zzj
            java.util.Iterator r3 = r3.iterator()
        L_0x0160:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x026b
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r6 = r15.containsKey(r4)
            if (r6 == 0) goto L_0x0160
            java.lang.Object r15 = r15.get(r4)
            java.util.Map r15 = (java.util.Map) r15
            java.lang.String r3 = "products"
            java.lang.Object r3 = r15.get(r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x01ab
            java.util.Iterator r3 = r3.iterator()
        L_0x0186:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x01ab
            java.lang.Object r6 = r3.next()
            java.util.Map r6 = (java.util.Map) r6
            com.google.android.gms.analytics.ecommerce.Product r6 = zzn(r6)     // Catch:{ RuntimeException -> 0x019a }
            r1.addProduct(r6)     // Catch:{ RuntimeException -> 0x019a }
            goto L_0x0186
        L_0x019a:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = r8.concat(r6)
            android.util.Log.e(r7, r6)
            goto L_0x0186
        L_0x01ab:
            boolean r3 = r15.containsKey(r0)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x0250
            java.lang.Object r15 = r15.get(r0)     // Catch:{ RuntimeException -> 0x0259 }
            java.util.Map r15 = (java.util.Map) r15     // Catch:{ RuntimeException -> 0x0259 }
            com.google.android.gms.analytics.ecommerce.ProductAction r0 = new com.google.android.gms.analytics.ecommerce.ProductAction     // Catch:{ RuntimeException -> 0x0259 }
            r0.<init>(r4)     // Catch:{ RuntimeException -> 0x0259 }
            java.lang.Object r3 = r15.get(r5)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x01c9
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionId(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x01c9:
            java.lang.String r3 = "affiliation"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x01d8
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionAffiliation(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x01d8:
            java.lang.String r3 = "coupon"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x01e7
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionCouponCode(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x01e7:
            java.lang.Object r3 = r15.get(r9)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x01f4
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setProductActionList(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x01f4:
            java.lang.String r3 = "option"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x0203
            java.lang.String r3 = r3.toString()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setCheckoutOptions(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x0203:
            java.lang.String r3 = "revenue"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x0216
            java.lang.Double r3 = zzk(r3)     // Catch:{ RuntimeException -> 0x0259 }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionRevenue(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x0216:
            java.lang.String r3 = "tax"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x0229
            java.lang.Double r3 = zzk(r3)     // Catch:{ RuntimeException -> 0x0259 }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionTax(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x0229:
            java.lang.String r3 = "shipping"
            java.lang.Object r3 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r3 == 0) goto L_0x023c
            java.lang.Double r3 = zzk(r3)     // Catch:{ RuntimeException -> 0x0259 }
            double r3 = r3.doubleValue()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setTransactionShipping(r3)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x023c:
            java.lang.String r3 = "step"
            java.lang.Object r15 = r15.get(r3)     // Catch:{ RuntimeException -> 0x0259 }
            if (r15 == 0) goto L_0x0255
            java.lang.Integer r15 = zzl(r15)     // Catch:{ RuntimeException -> 0x0259 }
            int r15 = r15.intValue()     // Catch:{ RuntimeException -> 0x0259 }
            r0.setCheckoutStep(r15)     // Catch:{ RuntimeException -> 0x0259 }
            goto L_0x0255
        L_0x0250:
            com.google.android.gms.analytics.ecommerce.ProductAction r0 = new com.google.android.gms.analytics.ecommerce.ProductAction     // Catch:{ RuntimeException -> 0x0259 }
            r0.<init>(r4)     // Catch:{ RuntimeException -> 0x0259 }
        L_0x0255:
            r1.setProductAction(r0)     // Catch:{ RuntimeException -> 0x0259 }
            goto L_0x026b
        L_0x0259:
            r15 = move-exception
            java.lang.String r15 = r15.getMessage()
            java.lang.String r15 = java.lang.String.valueOf(r15)
            java.lang.String r0 = "Failed to extract a product action from DataLayer. "
            java.lang.String r15 = r0.concat(r15)
            android.util.Log.e(r7, r15)
        L_0x026b:
            java.util.Map r15 = r1.build()
            r2.send(r15)
            return
        L_0x0273:
            java.lang.String r0 = zzb
            boolean r0 = zzj(r15, r0)
            if (r0 == 0) goto L_0x028b
            java.lang.String r0 = zzf
            java.lang.Object r15 = r15.get(r0)
            com.google.android.gms.internal.gtm.zzam r15 = (com.google.android.gms.internal.gtm.zzam) r15
            java.util.Map r15 = r14.zzh(r15)
            r2.send(r15)
            return
        L_0x028b:
            java.lang.String r0 = zzg
            boolean r0 = zzj(r15, r0)
            if (r0 == 0) goto L_0x0419
            java.lang.String r0 = "transactionId"
            java.lang.String r3 = r14.zzd(r0)
            if (r3 != 0) goto L_0x02a1
            java.lang.String r15 = "Cannot find transactionId in data layer."
            android.util.Log.e(r7, r15)
            return
        L_0x02a1:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.String r9 = zzf     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r9 = r15.get(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            com.google.android.gms.internal.gtm.zzam r9 = (com.google.android.gms.internal.gtm.zzam) r9     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map r9 = r14.zzh(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = "transaction"
            r9.put(r1, r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = zzh     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r10 = r15.get(r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            com.google.android.gms.internal.gtm.zzam r10 = (com.google.android.gms.internal.gtm.zzam) r10     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r11 = "&ti"
            if (r10 == 0) goto L_0x02c8
            java.util.Map r0 = zzm(r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x02f9
        L_0x02c8:
            java.util.Map r10 = zzm     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r10 != 0) goto L_0x02f7
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ IllegalArgumentException -> 0x0412 }
            r10.<init>()     // Catch:{ IllegalArgumentException -> 0x0412 }
            r10.put(r0, r11)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionAffiliation"
            java.lang.String r12 = "&ta"
            r10.put(r0, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionTax"
            java.lang.String r12 = "&tt"
            r10.put(r0, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionShipping"
            java.lang.String r12 = "&ts"
            r10.put(r0, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionTotal"
            java.lang.String r12 = "&tr"
            r10.put(r0, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionCurrency"
            r10.put(r0, r5)     // Catch:{ IllegalArgumentException -> 0x0412 }
            zzm = r10     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x02f7:
            java.util.Map r0 = zzm     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x02f9:
            java.util.Set r0 = r0.entrySet()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x0301:
            boolean r10 = r0.hasNext()     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r10 == 0) goto L_0x0321
            java.lang.Object r10 = r0.next()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r12 = r10.getValue()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r10 = r10.getKey()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = r14.zzd(r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            zzi(r9, r12, r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x0301
        L_0x0321:
            r8.add(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionProducts"
            com.google.android.gms.tagmanager.DataLayer r9 = r14.zzq     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r0 = r9.get(r0)     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r0 != 0) goto L_0x032f
            goto L_0x0354
        L_0x032f:
            boolean r6 = r0 instanceof java.util.List     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r6 == 0) goto L_0x040a
            r6 = r0
            java.util.List r6 = (java.util.List) r6     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x033a:
            boolean r9 = r6.hasNext()     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r9 == 0) goto L_0x0351
            java.lang.Object r9 = r6.next()     // Catch:{ IllegalArgumentException -> 0x0412 }
            boolean r9 = r9 instanceof java.util.Map     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r9 == 0) goto L_0x0349
            goto L_0x033a
        L_0x0349:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "Each element of transactionProducts should be of type Map."
            r15.<init>(r0)     // Catch:{ IllegalArgumentException -> 0x0412 }
            throw r15     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x0351:
            r6 = r0
            java.util.List r6 = (java.util.List) r6     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x0354:
            if (r6 == 0) goto L_0x03f5
            java.util.Iterator r0 = r6.iterator()     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x035a:
            boolean r6 = r0.hasNext()     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r6 == 0) goto L_0x03f5
            java.lang.Object r6 = r0.next()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r9 = r6.get(r4)     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r9 != 0) goto L_0x0372
            java.lang.String r15 = "Unable to send transaction item hit due to missing 'name' field."
            android.util.Log.e(r7, r15)     // Catch:{ IllegalArgumentException -> 0x0412 }
            return
        L_0x0372:
            java.lang.String r9 = zzf     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r9 = r15.get(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            com.google.android.gms.internal.gtm.zzam r9 = (com.google.android.gms.internal.gtm.zzam) r9     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map r9 = r14.zzh(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = "item"
            r9.put(r1, r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            r9.put(r11, r3)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r10 = zzi     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r10 = r15.get(r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            com.google.android.gms.internal.gtm.zzam r10 = (com.google.android.gms.internal.gtm.zzam) r10     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r10 == 0) goto L_0x0395
            java.util.Map r10 = zzm(r10)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x03c8
        L_0x0395:
            java.util.Map r10 = zzn     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r10 != 0) goto L_0x03c6
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ IllegalArgumentException -> 0x0412 }
            r10.<init>()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "&in"
            r10.put(r4, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "sku"
            java.lang.String r13 = "&ic"
            r10.put(r12, r13)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "category"
            java.lang.String r13 = "&iv"
            r10.put(r12, r13)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "price"
            java.lang.String r13 = "&ip"
            r10.put(r12, r13)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "quantity"
            java.lang.String r13 = "&iq"
            r10.put(r12, r13)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = "currency"
            r10.put(r12, r5)     // Catch:{ IllegalArgumentException -> 0x0412 }
            zzn = r10     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x03c6:
            java.util.Map r10 = zzn     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x03c8:
            java.util.Set r10 = r10.entrySet()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x03d0:
            boolean r12 = r10.hasNext()     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r12 == 0) goto L_0x03f0
            java.lang.Object r12 = r10.next()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r13 = r12.getValue()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r12 = r12.getKey()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.Object r12 = r6.get(r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IllegalArgumentException -> 0x0412 }
            zzi(r9, r13, r12)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x03d0
        L_0x03f0:
            r8.add(r9)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x035a
        L_0x03f5:
            java.util.Iterator r15 = r8.iterator()     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x03f9:
            boolean r0 = r15.hasNext()     // Catch:{ IllegalArgumentException -> 0x0412 }
            if (r0 == 0) goto L_0x0409
            java.lang.Object r0 = r15.next()     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ IllegalArgumentException -> 0x0412 }
            r2.send(r0)     // Catch:{ IllegalArgumentException -> 0x0412 }
            goto L_0x03f9
        L_0x0409:
            return
        L_0x040a:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0412 }
            java.lang.String r0 = "transactionProducts should be of type List."
            r15.<init>(r0)     // Catch:{ IllegalArgumentException -> 0x0412 }
            throw r15     // Catch:{ IllegalArgumentException -> 0x0412 }
        L_0x0412:
            r15 = move-exception
            java.lang.String r0 = "Unable to send transaction"
            android.util.Log.e(r7, r0, r15)
            return
        L_0x0419:
            java.lang.String r15 = "Ignoring unknown tag."
            android.util.Log.w(r7, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzfv.zzc(java.util.Map):void");
    }
}
