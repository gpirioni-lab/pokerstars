package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzm;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.ArrayList;
import java.util.List;
import z4.n;
import z4.o;
import z4.p;
import z4.q;
import z4.r;
import z4.s;

public class d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f8617a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f8618b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f8619c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c f8620d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public zzu f8621e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f8622f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f8623g;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f8624a;

        /* renamed from: b  reason: collision with root package name */
        private String f8625b;

        /* renamed from: c  reason: collision with root package name */
        private List f8626c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList f8627d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f8628e;

        /* renamed from: f  reason: collision with root package name */
        private c.a f8629f;

        /* synthetic */ a(n nVar) {
            c.a a10 = c.a();
            c.a unused = a10.f8640c = true;
            this.f8629f = a10;
        }

        @NonNull
        public d a() {
            boolean z10;
            boolean z11;
            ArrayList arrayList;
            zzu zzu;
            ArrayList arrayList2 = this.f8627d;
            boolean z12 = true;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            List list = this.f8626c;
            if (list == null || list.isEmpty()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z10 && !z11) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            } else if (!z10 || !z11) {
                if (!z10) {
                    b bVar = (b) this.f8626c.get(0);
                    int i10 = 0;
                    while (i10 < this.f8626c.size()) {
                        b bVar2 = (b) this.f8626c.get(i10);
                        if (bVar2 == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        } else if (i10 == 0 || bVar2.b().c().equals(bVar.b().c()) || bVar2.b().c().equals("play_pass_subs")) {
                            i10++;
                        } else {
                            throw new IllegalArgumentException("All products should have same ProductType.");
                        }
                    }
                    String d10 = bVar.b().d();
                    for (b bVar3 : this.f8626c) {
                        if (!bVar.b().c().equals("play_pass_subs") && !bVar3.b().c().equals("play_pass_subs") && !d10.equals(bVar3.b().d())) {
                            throw new IllegalArgumentException("All products must have the same package name.");
                        }
                    }
                } else if (this.f8627d.contains((Object) null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                } else if (this.f8627d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f8627d.get(0);
                    String b10 = skuDetails.b();
                    ArrayList arrayList3 = this.f8627d;
                    int size = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList3.get(i11);
                        if (b10.equals("play_pass_subs") || skuDetails2.b().equals("play_pass_subs") || b10.equals(skuDetails2.b())) {
                            i11++;
                        } else {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String f10 = skuDetails.f();
                    ArrayList arrayList4 = this.f8627d;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList4.get(i12);
                        if (b10.equals("play_pass_subs") || skuDetails3.b().equals("play_pass_subs") || f10.equals(skuDetails3.f())) {
                            i12++;
                        } else {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
                d dVar = new d((s) null);
                if ((!z10 || ((SkuDetails) this.f8627d.get(0)).f().isEmpty()) && (!z11 || ((b) this.f8626c.get(0)).b().d().isEmpty())) {
                    z12 = false;
                }
                dVar.f8617a = z12;
                dVar.f8618b = this.f8624a;
                dVar.f8619c = this.f8625b;
                dVar.f8620d = this.f8629f.a();
                ArrayList arrayList5 = this.f8627d;
                if (arrayList5 != null) {
                    arrayList = new ArrayList(arrayList5);
                } else {
                    arrayList = new ArrayList();
                }
                dVar.f8622f = arrayList;
                dVar.f8623g = this.f8628e;
                List list2 = this.f8626c;
                if (list2 != null) {
                    zzu = zzu.zzj(list2);
                } else {
                    zzu = zzu.zzk();
                }
                dVar.f8621e = zzu;
                return dVar;
            } else {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
        }

        @NonNull
        public a b(@NonNull List<b> list) {
            this.f8626c = new ArrayList(list);
            return this;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f8630a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8631b;

        public static class a {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public f f8632a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public String f8633b;

            /* synthetic */ a(o oVar) {
            }

            @NonNull
            public b a() {
                zzm.zzc(this.f8632a, "ProductDetails is required for constructing ProductDetailsParams.");
                zzm.zzc(this.f8633b, "offerToken is required for constructing ProductDetailsParams.");
                return new b(this, (p) null);
            }

            @NonNull
            public a b(@NonNull f fVar) {
                this.f8632a = fVar;
                if (fVar.a() != null) {
                    fVar.a().getClass();
                    this.f8633b = fVar.a().c();
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, p pVar) {
            this.f8630a = aVar.f8632a;
            this.f8631b = aVar.f8633b;
        }

        @NonNull
        public static a a() {
            return new a((o) null);
        }

        @NonNull
        public final f b() {
            return this.f8630a;
        }

        @NonNull
        public final String c() {
            return this.f8631b;
        }
    }

    public static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f8634a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f8635b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f8636c = 0;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f8637d = 0;

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f8638a;

            /* renamed from: b  reason: collision with root package name */
            private String f8639b;
            /* access modifiers changed from: private */

            /* renamed from: c  reason: collision with root package name */
            public boolean f8640c;

            /* renamed from: d  reason: collision with root package name */
            private int f8641d = 0;

            /* renamed from: e  reason: collision with root package name */
            private int f8642e = 0;

            /* synthetic */ a(q qVar) {
            }

            @NonNull
            public c a() {
                boolean z10;
                if (!TextUtils.isEmpty(this.f8638a) || !TextUtils.isEmpty((CharSequence) null)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean isEmpty = true ^ TextUtils.isEmpty(this.f8639b);
                if (z10 && isEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                } else if (this.f8640c || z10 || isEmpty) {
                    c cVar = new c((r) null);
                    cVar.f8634a = this.f8638a;
                    cVar.f8636c = this.f8641d;
                    cVar.f8637d = this.f8642e;
                    cVar.f8635b = this.f8639b;
                    return cVar;
                } else {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
            }
        }

        /* synthetic */ c(r rVar) {
        }

        @NonNull
        public static a a() {
            return new a((q) null);
        }

        /* access modifiers changed from: package-private */
        @Deprecated
        public final int b() {
            return this.f8636c;
        }

        /* access modifiers changed from: package-private */
        public final int c() {
            return this.f8637d;
        }

        /* access modifiers changed from: package-private */
        public final String d() {
            return this.f8634a;
        }

        /* access modifiers changed from: package-private */
        public final String e() {
            return this.f8635b;
        }
    }

    /* synthetic */ d(s sVar) {
    }

    @NonNull
    public static a a() {
        return new a((n) null);
    }

    @Deprecated
    public final int b() {
        return this.f8620d.b();
    }

    public final int c() {
        return this.f8620d.c();
    }

    @Nullable
    public final String d() {
        return this.f8618b;
    }

    @Nullable
    public final String e() {
        return this.f8619c;
    }

    @Nullable
    public final String f() {
        return this.f8620d.d();
    }

    @Nullable
    public final String g() {
        return this.f8620d.e();
    }

    @NonNull
    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f8622f);
        return arrayList;
    }

    @NonNull
    public final List i() {
        return this.f8621e;
    }

    public final boolean q() {
        return this.f8623g;
    }

    /* access modifiers changed from: package-private */
    public final boolean r() {
        if (this.f8618b == null && this.f8619c == null && this.f8620d.e() == null && this.f8620d.b() == 0 && this.f8620d.c() == 0 && !this.f8617a && !this.f8623g) {
            return false;
        }
        return true;
    }
}
