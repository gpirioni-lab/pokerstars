package com.google.android.gms.analytics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.gtm.zzfc;
import com.google.android.gms.internal.gtm.zzfu;
import com.google.android.gms.tagmanager.DataLayer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@VisibleForTesting
public class HitBuilders {

    @VisibleForTesting
    @Deprecated
    public static class AppViewBuilder extends HitBuilder<AppViewBuilder> {
        public AppViewBuilder() {
            set("&t", "screenview");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    @VisibleForTesting
    public static class ExceptionBuilder extends HitBuilder<ExceptionBuilder> {
        public ExceptionBuilder() {
            set("&t", "exception");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public ExceptionBuilder setDescription(@NonNull String str) {
            set("&exd", str);
            return this;
        }

        @NonNull
        public ExceptionBuilder setFatal(boolean z10) {
            set("&exf", zzfu.zzc(z10));
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    @VisibleForTesting
    protected static class HitBuilder<T extends HitBuilder> {
        ProductAction zza;
        final Map zzb = new HashMap();
        final List zzc = new ArrayList();
        final List zzd = new ArrayList();
        private final Map zze = new HashMap();

        protected HitBuilder() {
        }

        private final HitBuilder zza(String str, String str2) {
            if (str2 != null) {
                this.zze.put(str, str2);
            }
            return this;
        }

        @NonNull
        public T addImpression(@Nullable Product product, @Nullable String str) {
            if (product == null) {
                zzfc.zze("product should be non-null");
                return this;
            }
            if (str == null) {
                str = "";
            }
            if (!this.zzb.containsKey(str)) {
                this.zzb.put(str, new ArrayList());
            }
            ((List) this.zzb.get(str)).add(product);
            return this;
        }

        @NonNull
        public T addProduct(@Nullable Product product) {
            if (product == null) {
                zzfc.zze("product should be non-null");
                return this;
            }
            this.zzd.add(product);
            return this;
        }

        @NonNull
        public T addPromotion(@Nullable Promotion promotion) {
            if (promotion == null) {
                zzfc.zze("promotion should be non-null");
                return this;
            }
            this.zzc.add(promotion);
            return this;
        }

        @NonNull
        public Map<String, String> build() {
            HashMap hashMap = new HashMap(this.zze);
            ProductAction productAction = this.zza;
            if (productAction != null) {
                hashMap.putAll(productAction.zza());
            }
            int i10 = 1;
            for (Promotion zza2 : this.zzc) {
                hashMap.putAll(zza2.zza(zzd.zzl(i10)));
                i10++;
            }
            int i11 = 1;
            for (Product zza3 : this.zzd) {
                hashMap.putAll(zza3.zza(zzd.zzj(i11)));
                i11++;
            }
            int i12 = 1;
            for (Map.Entry entry : this.zzb.entrySet()) {
                String zzg = zzd.zzg(i12);
                int i13 = 1;
                for (Product zza4 : (List) entry.getValue()) {
                    hashMap.putAll(zza4.zza(zzg.concat(zzd.zzi(i13))));
                    i13++;
                }
                if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                    hashMap.put(zzg.concat("nm"), (String) entry.getKey());
                }
                i12++;
            }
            return hashMap;
        }

        /* access modifiers changed from: protected */
        @VisibleForTesting
        @Nullable
        public String get(@NonNull String str) {
            return (String) this.zze.get(str);
        }

        @NonNull
        public final T set(@Nullable String str, @Nullable String str2) {
            if (str != null) {
                this.zze.put(str, str2);
            } else {
                zzfc.zze("HitBuilder.set() called with a null paramName.");
            }
            return this;
        }

        @NonNull
        public final T setAll(@Nullable Map<String, String> map) {
            if (map == null) {
                return this;
            }
            this.zze.putAll(new HashMap(map));
            return this;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0034, code lost:
            if (r15.contains("=") == false) goto L_0x0092;
         */
        @androidx.annotation.NonNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public T setCampaignParamsFromUrl(@androidx.annotation.NonNull java.lang.String r15) {
            /*
                r14 = this;
                boolean r0 = android.text.TextUtils.isEmpty(r15)
                r1 = 0
                if (r0 == 0) goto L_0x0009
                goto L_0x0092
            L_0x0009:
                java.lang.String r0 = "?"
                boolean r0 = r15.contains(r0)
                if (r0 == 0) goto L_0x001d
                java.lang.String r0 = "[\\?]"
                java.lang.String[] r0 = r15.split(r0)
                int r2 = r0.length
                r3 = 1
                if (r2 <= r3) goto L_0x001d
                r15 = r0[r3]
            L_0x001d:
                java.lang.String r0 = "%3D"
                boolean r0 = r15.contains(r0)
                java.lang.String r2 = "="
                if (r0 == 0) goto L_0x0030
                java.lang.String r0 = "UTF-8"
                java.lang.String r15 = java.net.URLDecoder.decode(r15, r0)     // Catch:{ UnsupportedEncodingException -> 0x002e }
                goto L_0x0037
            L_0x002e:
                goto L_0x0092
            L_0x0030:
                boolean r0 = r15.contains(r2)
                if (r0 != 0) goto L_0x0037
                goto L_0x0092
            L_0x0037:
                java.util.Map r15 = com.google.android.gms.internal.gtm.zzfu.zzf(r15)
                java.lang.String r3 = "dclid"
                java.lang.String r4 = "utm_source"
                java.lang.String r5 = "gclid"
                java.lang.String r6 = "aclid"
                java.lang.String r7 = "utm_campaign"
                java.lang.String r8 = "utm_medium"
                java.lang.String r9 = "utm_term"
                java.lang.String r10 = "utm_content"
                java.lang.String r11 = "utm_id"
                java.lang.String r12 = "anid"
                java.lang.String r13 = "gmob_t"
                java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r3 = 0
            L_0x005b:
                r4 = 11
                if (r3 >= r4) goto L_0x008e
                r4 = r0[r3]
                java.lang.Object r4 = r15.get(r4)
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                boolean r4 = android.text.TextUtils.isEmpty(r4)
                if (r4 != 0) goto L_0x008b
                int r4 = r1.length()
                if (r4 <= 0) goto L_0x0078
                java.lang.String r4 = "&"
                r1.append(r4)
            L_0x0078:
                r4 = r0[r3]
                r1.append(r4)
                r1.append(r2)
                r4 = r0[r3]
                java.lang.Object r4 = r15.get(r4)
                java.lang.String r4 = (java.lang.String) r4
                r1.append(r4)
            L_0x008b:
                int r3 = r3 + 1
                goto L_0x005b
            L_0x008e:
                java.lang.String r1 = r1.toString()
            L_0x0092:
                boolean r15 = android.text.TextUtils.isEmpty(r1)
                if (r15 == 0) goto L_0x0099
                return r14
            L_0x0099:
                java.util.Map r15 = com.google.android.gms.internal.gtm.zzfu.zzf(r1)
                java.lang.String r0 = "utm_content"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&cc"
                r14.zza(r1, r0)
                java.lang.String r0 = "utm_medium"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&cm"
                r14.zza(r1, r0)
                java.lang.String r0 = "utm_campaign"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&cn"
                r14.zza(r1, r0)
                java.lang.String r0 = "utm_source"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&cs"
                r14.zza(r1, r0)
                java.lang.String r0 = "utm_term"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&ck"
                r14.zza(r1, r0)
                java.lang.String r0 = "utm_id"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&ci"
                r14.zza(r1, r0)
                java.lang.String r0 = "anid"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&anid"
                r14.zza(r1, r0)
                java.lang.String r0 = "gclid"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&gclid"
                r14.zza(r1, r0)
                java.lang.String r0 = "dclid"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&dclid"
                r14.zza(r1, r0)
                java.lang.String r0 = "aclid"
                java.lang.Object r0 = r15.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "&aclid"
                r14.zza(r1, r0)
                java.lang.String r0 = "gmob_t"
                java.lang.Object r15 = r15.get(r0)
                java.lang.String r15 = (java.lang.String) r15
                java.lang.String r0 = "&gmob_t"
                r14.zza(r0, r15)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.HitBuilders.HitBuilder.setCampaignParamsFromUrl(java.lang.String):com.google.android.gms.analytics.HitBuilders$HitBuilder");
        }

        @NonNull
        public T setCustomDimension(int i10, @NonNull String str) {
            set(zzd.zza(i10), str);
            return this;
        }

        @NonNull
        public T setCustomMetric(int i10, float f10) {
            set(zzd.zzd(i10), Float.toString(f10));
            return this;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public T setHitType(@NonNull String str) {
            set("&t", str);
            return this;
        }

        @NonNull
        public T setNewSession() {
            set("&sc", TtmlNode.START);
            return this;
        }

        @NonNull
        public T setNonInteraction(boolean z10) {
            set("&ni", zzfu.zzc(z10));
            return this;
        }

        @NonNull
        public T setProductAction(@NonNull ProductAction productAction) {
            this.zza = productAction;
            return this;
        }

        @NonNull
        public T setPromotionAction(@NonNull String str) {
            this.zze.put("&promoa", str);
            return this;
        }
    }

    @VisibleForTesting
    @Deprecated
    public static class ItemBuilder extends HitBuilder<ItemBuilder> {
        public ItemBuilder() {
            set("&t", "item");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public ItemBuilder setCategory(@NonNull String str) {
            set("&iv", str);
            return this;
        }

        @NonNull
        public ItemBuilder setCurrencyCode(@NonNull String str) {
            set("&cu", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public ItemBuilder setName(@NonNull String str) {
            set("&in", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public ItemBuilder setPrice(double d10) {
            set("&ip", Double.toString(d10));
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @NonNull
        public ItemBuilder setQuantity(long j10) {
            set("&iq", Long.toString(j10));
            return this;
        }

        @NonNull
        public ItemBuilder setSku(@NonNull String str) {
            set("&ic", str);
            return this;
        }

        @NonNull
        public ItemBuilder setTransactionId(@NonNull String str) {
            set("&ti", str);
            return this;
        }
    }

    @VisibleForTesting
    public static class ScreenViewBuilder extends HitBuilder<ScreenViewBuilder> {
        public ScreenViewBuilder() {
            set("&t", "screenview");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    @VisibleForTesting
    public static class SocialBuilder extends HitBuilder<SocialBuilder> {
        public SocialBuilder() {
            set("&t", "social");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public SocialBuilder setAction(@NonNull String str) {
            set("&sa", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public SocialBuilder setNetwork(@NonNull String str) {
            set("&sn", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @NonNull
        public SocialBuilder setTarget(@NonNull String str) {
            set("&st", str);
            return this;
        }
    }

    @VisibleForTesting
    @Deprecated
    public static class TransactionBuilder extends HitBuilder<TransactionBuilder> {
        public TransactionBuilder() {
            set("&t", WebComponentsConstants.TRANSACTION);
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public TransactionBuilder setAffiliation(@NonNull String str) {
            set("&ta", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public TransactionBuilder setCurrencyCode(@NonNull String str) {
            set("&cu", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @NonNull
        public TransactionBuilder setRevenue(double d10) {
            set("&tr", Double.toString(d10));
            return this;
        }

        @NonNull
        public TransactionBuilder setShipping(double d10) {
            set("&ts", Double.toString(d10));
            return this;
        }

        @NonNull
        public TransactionBuilder setTax(double d10) {
            set("&tt", Double.toString(d10));
            return this;
        }

        @NonNull
        public TransactionBuilder setTransactionId(@NonNull String str) {
            set("&ti", str);
            return this;
        }
    }

    @VisibleForTesting
    public static class EventBuilder extends HitBuilder<EventBuilder> {
        public EventBuilder() {
            set("&t", DataLayer.EVENT_KEY);
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public EventBuilder setAction(@NonNull String str) {
            set("&ea", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public EventBuilder setCategory(@NonNull String str) {
            set("&ec", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public EventBuilder setLabel(@NonNull String str) {
            set("&el", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @NonNull
        public EventBuilder setValue(long j10) {
            set("&ev", Long.toString(j10));
            return this;
        }

        public EventBuilder(@NonNull String str, @NonNull String str2) {
            this();
            setCategory(str);
            setAction(str2);
        }
    }

    @VisibleForTesting
    public static class TimingBuilder extends HitBuilder<TimingBuilder> {
        public TimingBuilder() {
            set("&t", "timing");
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@Nullable Product product, @Nullable String str) {
            super.addImpression(product, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@Nullable Product product) {
            super.addProduct(product);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@Nullable Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@NonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @NonNull
        public TimingBuilder setCategory(@NonNull String str) {
            set("&utc", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @NonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @NonNull
        public TimingBuilder setLabel(@NonNull String str) {
            set("&utl", str);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@NonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @NonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@NonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @NonNull
        public TimingBuilder setValue(long j10) {
            set("&utt", Long.toString(j10));
            return this;
        }

        @NonNull
        public TimingBuilder setVariable(@NonNull String str) {
            set("&utv", str);
            return this;
        }

        public TimingBuilder(@NonNull String str, @NonNull String str2, long j10) {
            this();
            setVariable(str2);
            setValue(j10);
            setCategory(str);
        }
    }
}
