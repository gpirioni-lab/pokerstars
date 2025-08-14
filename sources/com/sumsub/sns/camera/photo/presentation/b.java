package com.sumsub.sns.camera.photo.presentation;

import androidx.lifecycle.v0;
import cl.q;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.domain.k;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import ln.c1;
import ln.k2;
import ln.m0;
import on.h0;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\n\b\u0004\u0005\u0006\u0007B7\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010 \u001a\u00020\u001e\u0012\u0006\u0010#\u001a\u00020!\u0012\u0006\u0010&\u001a\u00020$\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J-\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000fJ\u0010\u0010\n\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u001b\u0010\n\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0012J\u0006\u0010\u0017\u001a\u00020\u0012R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0010020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010(R \u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0016X\u0004¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b,\u00106\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/camera/photo/presentation/b$e;", "", "c", "d", "e", "f", "b", "Lcom/sumsub/sns/camera/photo/presentation/b$f;", "a", "T", "Lon/f;", "initValue", "Lon/l0;", "(Lon/f;Ljava/lang/Object;)Lon/l0;", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "country", "", "Lcom/sumsub/sns/core/data/model/p;", "document", "(Ljava/lang/String;)V", "i", "h", "", "Ljava/lang/String;", "documentType", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/domain/a;", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "Lcom/sumsub/sns/core/domain/k;", "Lcom/sumsub/sns/core/domain/k;", "documentsUseCase", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/domain/b;", "Lon/l0;", "countries", "Lon/x;", "", "g", "Lon/x;", "dialogState", "selectedCountry", "Lcom/sumsub/sns/camera/photo/presentation/b$c;", "documents", "", "j", "selectedDialogCountryItems", "k", "()Lon/l0;", "viewState", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/domain/a;Lcom/sumsub/sns/core/domain/k;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "l", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<e> {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f33120l = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f33121a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f33122b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.a f33123c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.k f33124d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f33125e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final l0<com.sumsub.sns.core.domain.b> f33126f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final x<Boolean> f33127g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final x<SNSCountryPicker.CountryItem> f33128h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final l0<c> f33129i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final l0<List<SNSCountryPicker.CountryItem>> f33130j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final l0<e> f33131k;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$a;", "", "", "EXTRA_DOCUMENT_TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001c\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u000e\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/p;", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "document", "", "b", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "title", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.photo.presentation.b$b  reason: collision with other inner class name */
    public static final class C0522b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f33132a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f33133b;

        private C0522b(String str, CharSequence charSequence) {
            this.f33132a = str;
            this.f33133b = charSequence;
        }

        public /* synthetic */ C0522b(String str, CharSequence charSequence, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, charSequence);
        }

        @NotNull
        public final String c() {
            return this.f33132a;
        }

        public final CharSequence d() {
            return this.f33133b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0522b)) {
                return false;
            }
            C0522b bVar = (C0522b) obj;
            return p.a(this.f33132a, bVar.f33132a) && Intrinsics.a(this.f33133b, bVar.f33133b);
        }

        public int hashCode() {
            int c10 = p.c(this.f33132a) * 31;
            CharSequence charSequence = this.f33133b;
            return c10 + (charSequence == null ? 0 : charSequence.hashCode());
        }

        @NotNull
        public String toString() {
            return "DocumentWrapper(document=" + p.d(this.f33132a) + ", title=" + this.f33133b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u001c\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "countryKey", "Lcom/sumsub/sns/core/data/model/p;", "b", "d", "identityType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f33136a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33137b;

        private d(String str, String str2) {
            this.f33136a = str;
            this.f33137b = str2;
        }

        public /* synthetic */ d(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        @NotNull
        public final String c() {
            return this.f33136a;
        }

        public final String d() {
            return this.f33137b;
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x002b A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x002c A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L_0x0004
                return r0
            L_0x0004:
                boolean r1 = r5 instanceof com.sumsub.sns.camera.photo.presentation.b.d
                r2 = 0
                if (r1 != 0) goto L_0x000a
                return r2
            L_0x000a:
                com.sumsub.sns.camera.photo.presentation.b$d r5 = (com.sumsub.sns.camera.photo.presentation.b.d) r5
                java.lang.String r1 = r4.f33136a
                java.lang.String r3 = r5.f33136a
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r3)
                if (r1 != 0) goto L_0x0017
                return r2
            L_0x0017:
                java.lang.String r1 = r4.f33137b
                java.lang.String r5 = r5.f33137b
                if (r1 != 0) goto L_0x0021
                if (r5 != 0) goto L_0x0023
                r5 = 1
                goto L_0x0029
            L_0x0021:
                if (r5 != 0) goto L_0x0025
            L_0x0023:
                r5 = 0
                goto L_0x0029
            L_0x0025:
                boolean r5 = com.sumsub.sns.core.data.model.p.a((java.lang.String) r1, (java.lang.String) r5)
            L_0x0029:
                if (r5 != 0) goto L_0x002c
                return r2
            L_0x002c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.d.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            int hashCode = this.f33136a.hashCode() * 31;
            String str = this.f33137b;
            return hashCode + (str == null ? 0 : p.c(str));
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SelectionChanged(countryKey=");
            sb2.append(this.f33136a);
            sb2.append(", identityType=");
            String str = this.f33137b;
            sb2.append(str == null ? "null" : p.d(str));
            sb2.append(')');
            return sb2.toString();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$f;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "countryTitleText", "b", "h", "documentTitleText", "c", "i", "footerText", "d", "j", "infoText", "e", "f", "countryPlaceholder", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f33145a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f33146b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f33147c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f33148d;

        /* renamed from: e  reason: collision with root package name */
        private final CharSequence f33149e;

        public f(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
            this.f33145a = charSequence;
            this.f33146b = charSequence2;
            this.f33147c = charSequence3;
            this.f33148d = charSequence4;
            this.f33149e = charSequence5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.a(this.f33145a, fVar.f33145a) && Intrinsics.a(this.f33146b, fVar.f33146b) && Intrinsics.a(this.f33147c, fVar.f33147c) && Intrinsics.a(this.f33148d, fVar.f33148d) && Intrinsics.a(this.f33149e, fVar.f33149e);
        }

        public final CharSequence f() {
            return this.f33149e;
        }

        public final CharSequence g() {
            return this.f33145a;
        }

        public final CharSequence h() {
            return this.f33146b;
        }

        public int hashCode() {
            CharSequence charSequence = this.f33145a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f33146b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f33147c;
            int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
            CharSequence charSequence4 = this.f33148d;
            int hashCode4 = (hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
            CharSequence charSequence5 = this.f33149e;
            if (charSequence5 != null) {
                i10 = charSequence5.hashCode();
            }
            return hashCode4 + i10;
        }

        public final CharSequence i() {
            return this.f33147c;
        }

        public final CharSequence j() {
            return this.f33148d;
        }

        @NotNull
        public String toString() {
            return "ViewText(countryTitleText=" + this.f33145a + ", documentTitleText=" + this.f33146b + ", footerText=" + this.f33147c + ", infoText=" + this.f33148d + ", countryPlaceholder=" + this.f33149e + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/domain/b;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$countries$1", f = "SNSDocumentSelectorViewModel.kt", l = {48, 54}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<on.g<? super com.sumsub.sns.core.domain.b>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33150a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33151b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f33152c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b bVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f33152c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super com.sumsub.sns.core.domain.b> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            g gVar = new g(this.f33152c, dVar);
            gVar.f33151b = obj;
            return gVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r5.f33150a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r6)
                goto L_0x0077
            L_0x0012:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x001a:
                java.lang.Object r1 = r5.f33151b
                on.g r1 = (on.g) r1
                sk.u.b(r6)
                sk.t r6 = (sk.t) r6
                java.lang.Object r6 = r6.j()
                goto L_0x0041
            L_0x0028:
                sk.u.b(r6)
                java.lang.Object r6 = r5.f33151b
                r1 = r6
                on.g r1 = (on.g) r1
                com.sumsub.sns.camera.photo.presentation.b r6 = r5.f33152c
                com.sumsub.sns.core.domain.a r6 = r6.f33123c
                r5.f33151b = r1
                r5.f33150a = r3
                java.lang.Object r6 = r6.a(r3, r5)
                if (r6 != r0) goto L_0x0041
                return r0
            L_0x0041:
                boolean r3 = sk.t.g(r6)
                r4 = 0
                if (r3 == 0) goto L_0x0065
                java.lang.Throwable r6 = sk.t.e(r6)
                java.lang.Exception r6 = (java.lang.Exception) r6
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r1 = com.sumsub.log.c.a(r1)
                java.lang.String r3 = r6.getMessage()
                if (r3 != 0) goto L_0x005c
                java.lang.String r3 = ""
            L_0x005c:
                r0.e(r1, r3, r6)
                com.sumsub.sns.camera.photo.presentation.b r0 = r5.f33152c
                com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r6, r4, r2, r4)
                goto L_0x0077
            L_0x0065:
                boolean r3 = sk.t.g(r6)
                if (r3 == 0) goto L_0x006c
                r6 = r4
            L_0x006c:
                r5.f33151b = r4
                r5.f33150a = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L_0x0077
                return r0
            L_0x0077:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/domain/b;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$countries$2", f = "SNSDocumentSelectorViewModel.kt", l = {58}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<com.sumsub.sns.core.domain.b, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33153a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33154b;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$countries$2$1", f = "SNSDocumentSelectorViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33155a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.domain.b f33156b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(com.sumsub.sns.core.domain.b bVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f33156b = bVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f33156b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                String i10;
                Object unused = d.f();
                if (this.f33155a == 0) {
                    u.b(obj);
                    SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
                    if (eventHandler != null) {
                        com.sumsub.sns.core.domain.b bVar = this.f33156b;
                        if (bVar == null || (i10 = bVar.i()) == null) {
                            return Unit.f39065a;
                        }
                        eventHandler.onEvent(new SNSEvent.CountrySelected(i10, false));
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        h(kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(com.sumsub.sns.core.domain.b bVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            h hVar = new h(dVar);
            hVar.f33154b = obj;
            return hVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33153a;
            if (i10 == 0) {
                u.b(obj);
                k2 c10 = c1.c();
                a aVar = new a((com.sumsub.sns.core.domain.b) this.f33154b, (kotlin.coroutines.d<? super a>) null);
                this.f33153a = 1;
                if (ln.i.g(c10, aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/camera/photo/presentation/b$c;", "", "e", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$documents$3", f = "SNSDocumentSelectorViewModel.kt", l = {}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements cl.n<on.g<? super c>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33157a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33158b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f33159c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f33160d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(b bVar, kotlin.coroutines.d<? super i> dVar) {
            super(3, dVar);
            this.f33160d = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super c> gVar, @NotNull Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            i iVar = new i(this.f33160d, dVar);
            iVar.f33158b = gVar;
            iVar.f33159c = th2;
            return iVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33157a == 0) {
                u.b(obj);
                Throwable th2 = (Throwable) this.f33159c;
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = com.sumsub.log.c.a((on.g) this.f33158b);
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                aVar.e(a10, message, th2);
                SNSViewModel.throwError$default(this.f33160d, th2, (Object) null, 2, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$c;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$documents$4", f = "SNSDocumentSelectorViewModel.kt", l = {}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<c, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33161a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f33162b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(b bVar, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f33162b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull c cVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((j) create(cVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new j(this.f33162b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33161a == 0) {
                u.b(obj);
                this.f33162b.f33127g.setValue(kotlin.coroutines.jvm.internal.b.a(false));
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "list", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$selectedDialogCountryItems$2", f = "SNSDocumentSelectorViewModel.kt", l = {}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<List<? extends SNSCountryPicker.CountryItem>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33163a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33164b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f33165c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(b bVar, kotlin.coroutines.d<? super k> dVar) {
            super(2, dVar);
            this.f33165c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull List<SNSCountryPicker.CountryItem> list, kotlin.coroutines.d<? super Unit> dVar) {
            return ((k) create(list, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            k kVar = new k(this.f33165c, dVar);
            kVar.f33164b = obj;
            return kVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object unused = vk.d.f()
                int r0 = r6.f33163a
                if (r0 != 0) goto L_0x0049
                sk.u.b(r7)
                java.lang.Object r7 = r6.f33164b
                java.util.List r7 = (java.util.List) r7
                com.sumsub.sns.camera.photo.presentation.b r0 = r6.f33165c
                on.x r0 = r0.f33128h
                com.sumsub.sns.camera.photo.presentation.b r1 = r6.f33165c
                java.util.Iterator r7 = r7.iterator()
            L_0x001a:
                boolean r2 = r7.hasNext()
                r3 = 0
                if (r2 == 0) goto L_0x0043
                java.lang.Object r2 = r7.next()
                r4 = r2
                com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r4 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r4
                java.lang.String r4 = r4.getCode()
                on.l0 r5 = r1.f33126f
                java.lang.Object r5 = r5.getValue()
                com.sumsub.sns.core.domain.b r5 = (com.sumsub.sns.core.domain.b) r5
                if (r5 == 0) goto L_0x003c
                java.lang.String r3 = r5.i()
            L_0x003c:
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r4, r3)
                if (r3 == 0) goto L_0x001a
                r3 = r2
            L_0x0043:
                r0.setValue(r3)
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x0049:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
    public static final class l implements on.f<k.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f33166a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f33167b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f33168a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f33169b;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$special$$inlined$map$1$2", f = "SNSDocumentSelectorViewModel.kt", l = {224, 229, 226}, m = "emit")
            /* renamed from: com.sumsub.sns.camera.photo.presentation.b$l$a$a  reason: collision with other inner class name */
            public static final class C0523a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: a  reason: collision with root package name */
                /* synthetic */ Object f33170a;

                /* renamed from: b  reason: collision with root package name */
                int f33171b;

                /* renamed from: c  reason: collision with root package name */
                Object f33172c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ a f33173d;

                /* renamed from: e  reason: collision with root package name */
                Object f33174e;

                /* renamed from: f  reason: collision with root package name */
                Object f33175f;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0523a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f33173d = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f33170a = obj;
                    this.f33171b |= Integer.MIN_VALUE;
                    return this.f33173d.emit((Object) null, this);
                }
            }

            public a(on.g gVar, b bVar) {
                this.f33168a = gVar;
                this.f33169b = bVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x006d  */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x0073  */
            /* JADX WARNING: Removed duplicated region for block: B:28:0x00a8 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r11) {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof com.sumsub.sns.camera.photo.presentation.b.l.a.C0523a
                    if (r0 == 0) goto L_0x0013
                    r0 = r11
                    com.sumsub.sns.camera.photo.presentation.b$l$a$a r0 = (com.sumsub.sns.camera.photo.presentation.b.l.a.C0523a) r0
                    int r1 = r0.f33171b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f33171b = r1
                    goto L_0x0018
                L_0x0013:
                    com.sumsub.sns.camera.photo.presentation.b$l$a$a r0 = new com.sumsub.sns.camera.photo.presentation.b$l$a$a
                    r0.<init>(r9, r11)
                L_0x0018:
                    java.lang.Object r11 = r0.f33170a
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f33171b
                    r3 = 2
                    r4 = 1
                    r5 = 3
                    r6 = 0
                    if (r2 == 0) goto L_0x0052
                    if (r2 == r4) goto L_0x0041
                    if (r2 == r3) goto L_0x0039
                    if (r2 != r5) goto L_0x0031
                    sk.u.b(r11)
                    goto L_0x00a9
                L_0x0031:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L_0x0039:
                    java.lang.Object r10 = r0.f33172c
                    on.g r10 = (on.g) r10
                    sk.u.b(r11)
                    goto L_0x009a
                L_0x0041:
                    java.lang.Object r10 = r0.f33175f
                    com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r10 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r10
                    java.lang.Object r2 = r0.f33174e
                    on.g r2 = (on.g) r2
                    java.lang.Object r4 = r0.f33172c
                    com.sumsub.sns.camera.photo.presentation.b$l$a r4 = (com.sumsub.sns.camera.photo.presentation.b.l.a) r4
                    sk.u.b(r11)
                    r11 = r2
                    goto L_0x006b
                L_0x0052:
                    sk.u.b(r11)
                    on.g r11 = r9.f33168a
                    com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r10 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r10
                    com.sumsub.sns.camera.photo.presentation.b r2 = r9.f33169b
                    r0.f33172c = r9
                    r0.f33174e = r11
                    r0.f33175f = r10
                    r0.f33171b = r4
                    java.lang.Object r2 = r2.awaitViewModelPrepared(r0)
                    if (r2 != r1) goto L_0x006a
                    return r1
                L_0x006a:
                    r4 = r9
                L_0x006b:
                    if (r10 != 0) goto L_0x0073
                    com.sumsub.sns.core.domain.k$b r10 = new com.sumsub.sns.core.domain.k$b
                    r10.<init>(r6, r6, r5, r6)
                    goto L_0x0097
                L_0x0073:
                    com.sumsub.sns.camera.photo.presentation.b r2 = r4.f33169b
                    com.sumsub.sns.core.domain.k r2 = r2.f33124d
                    com.sumsub.sns.core.domain.k$a r7 = new com.sumsub.sns.core.domain.k$a
                    java.lang.String r10 = r10.getCode()
                    com.sumsub.sns.camera.photo.presentation.b r4 = r4.f33169b
                    java.lang.String r4 = r4.f33121a
                    r7.<init>(r10, r4)
                    r0.f33172c = r11
                    r0.f33174e = r6
                    r0.f33175f = r6
                    r0.f33171b = r3
                    java.lang.Object r10 = r2.a(r7, r0)
                    if (r10 != r1) goto L_0x0097
                    return r1
                L_0x0097:
                    r8 = r11
                    r11 = r10
                    r10 = r8
                L_0x009a:
                    r0.f33172c = r6
                    r0.f33174e = r6
                    r0.f33175f = r6
                    r0.f33171b = r5
                    java.lang.Object r10 = r10.emit(r11, r0)
                    if (r10 != r1) goto L_0x00a9
                    return r1
                L_0x00a9:
                    kotlin.Unit r10 = kotlin.Unit.f39065a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.l.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public l(on.f fVar, b bVar) {
            this.f33166a = fVar;
            this.f33167b = bVar;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f33166a.collect(new a(gVar, this.f33167b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
    public static final class m implements on.f<c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f33176a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f33177b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f33178a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f33179b;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$special$$inlined$map$2$2", f = "SNSDocumentSelectorViewModel.kt", l = {230}, m = "emit")
            /* renamed from: com.sumsub.sns.camera.photo.presentation.b$m$a$a  reason: collision with other inner class name */
            public static final class C0524a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: a  reason: collision with root package name */
                /* synthetic */ Object f33180a;

                /* renamed from: b  reason: collision with root package name */
                int f33181b;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ a f33182d;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0524a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f33182d = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f33180a = obj;
                    this.f33181b |= Integer.MIN_VALUE;
                    return this.f33182d.emit((Object) null, this);
                }
            }

            public a(on.g gVar, b bVar) {
                this.f33178a = gVar;
                this.f33179b = bVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof com.sumsub.sns.camera.photo.presentation.b.m.a.C0524a
                    if (r0 == 0) goto L_0x0013
                    r0 = r13
                    com.sumsub.sns.camera.photo.presentation.b$m$a$a r0 = (com.sumsub.sns.camera.photo.presentation.b.m.a.C0524a) r0
                    int r1 = r0.f33181b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f33181b = r1
                    goto L_0x0018
                L_0x0013:
                    com.sumsub.sns.camera.photo.presentation.b$m$a$a r0 = new com.sumsub.sns.camera.photo.presentation.b$m$a$a
                    r0.<init>(r11, r13)
                L_0x0018:
                    java.lang.Object r13 = r0.f33180a
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f33181b
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r13)
                    goto L_0x0086
                L_0x0029:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L_0x0031:
                    sk.u.b(r13)
                    on.g r13 = r11.f33178a
                    com.sumsub.sns.core.domain.k$b r12 = (com.sumsub.sns.core.domain.k.b) r12
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.List r4 = r12.d()
                    java.util.Iterator r4 = r4.iterator()
                L_0x0045:
                    boolean r5 = r4.hasNext()
                    if (r5 == 0) goto L_0x0074
                    java.lang.Object r5 = r4.next()
                    com.sumsub.sns.core.data.model.p r5 = (com.sumsub.sns.core.data.model.p) r5
                    java.lang.String r5 = r5.h()
                    com.sumsub.sns.camera.photo.presentation.b$b r6 = new com.sumsub.sns.camera.photo.presentation.b$b
                    com.sumsub.sns.camera.photo.presentation.b r7 = r11.f33179b
                    com.sumsub.sns.core.data.source.extensions.a r7 = r7.f33122b
                    com.sumsub.sns.camera.photo.presentation.b r8 = r11.f33179b
                    com.sumsub.sns.core.data.source.dynamic.b$c r8 = r8.getStrings()
                    r9 = 2
                    r10 = 0
                    java.lang.CharSequence r8 = com.sumsub.sns.core.data.model.p.a(r5, r8, r10, r9, r10)
                    android.text.Spanned r7 = r7.a(r8)
                    r6.<init>(r5, r7, r10)
                    r2.add(r6)
                    goto L_0x0045
                L_0x0074:
                    com.sumsub.sns.camera.photo.presentation.b$c r4 = new com.sumsub.sns.camera.photo.presentation.b$c
                    java.lang.String r12 = r12.c()
                    r4.<init>(r2, r12)
                    r0.f33181b = r3
                    java.lang.Object r12 = r13.emit(r4, r0)
                    if (r12 != r1) goto L_0x0086
                    return r1
                L_0x0086:
                    kotlin.Unit r12 = kotlin.Unit.f39065a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.m.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public m(on.f fVar, b bVar) {
            this.f33176a = fVar;
            this.f33177b = bVar;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f33176a.collect(new a(gVar, this.f33177b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
    public static final class n implements on.f<List<? extends SNSCountryPicker.CountryItem>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f33183a;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f33184a;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$special$$inlined$map$3$2", f = "SNSDocumentSelectorViewModel.kt", l = {224}, m = "emit")
            /* renamed from: com.sumsub.sns.camera.photo.presentation.b$n$a$a  reason: collision with other inner class name */
            public static final class C0525a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: a  reason: collision with root package name */
                /* synthetic */ Object f33185a;

                /* renamed from: b  reason: collision with root package name */
                int f33186b;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ a f33187d;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0525a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f33187d = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f33185a = obj;
                    this.f33186b |= Integer.MIN_VALUE;
                    return this.f33187d.emit((Object) null, this);
                }
            }

            public a(on.g gVar) {
                this.f33184a = gVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.sumsub.sns.camera.photo.presentation.b.n.a.C0525a
                    if (r0 == 0) goto L_0x0013
                    r0 = r9
                    com.sumsub.sns.camera.photo.presentation.b$n$a$a r0 = (com.sumsub.sns.camera.photo.presentation.b.n.a.C0525a) r0
                    int r1 = r0.f33186b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f33186b = r1
                    goto L_0x0018
                L_0x0013:
                    com.sumsub.sns.camera.photo.presentation.b$n$a$a r0 = new com.sumsub.sns.camera.photo.presentation.b$n$a$a
                    r0.<init>(r7, r9)
                L_0x0018:
                    java.lang.Object r9 = r0.f33185a
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f33186b
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r9)
                    goto L_0x007f
                L_0x0029:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x0031:
                    sk.u.b(r9)
                    on.g r9 = r7.f33184a
                    com.sumsub.sns.core.domain.b r8 = (com.sumsub.sns.core.domain.b) r8
                    if (r8 == 0) goto L_0x0072
                    java.util.Map r8 = r8.h()
                    if (r8 == 0) goto L_0x0072
                    java.util.ArrayList r2 = new java.util.ArrayList
                    int r4 = r8.size()
                    r2.<init>(r4)
                    java.util.Set r8 = r8.entrySet()
                    java.util.Iterator r8 = r8.iterator()
                L_0x0051:
                    boolean r4 = r8.hasNext()
                    if (r4 == 0) goto L_0x0076
                    java.lang.Object r4 = r8.next()
                    java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                    java.lang.Object r5 = r4.getKey()
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Object r4 = r4.getValue()
                    java.lang.String r4 = (java.lang.String) r4
                    com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r6 = new com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem
                    r6.<init>(r5, r4)
                    r2.add(r6)
                    goto L_0x0051
                L_0x0072:
                    java.util.List r2 = kotlin.collections.r.j()
                L_0x0076:
                    r0.f33186b = r3
                    java.lang.Object r8 = r9.emit(r2, r0)
                    if (r8 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r8 = kotlin.Unit.f39065a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.n.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public n(on.f fVar) {
            this.f33183a = fVar;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f33183a.collect(new a(gVar), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u000b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0007H@"}, d2 = {"Lcom/sumsub/sns/core/domain/b;", "countries", "", "dialogState", "Lcom/sumsub/sns/camera/photo/presentation/b$c;", "documents", "", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "countryItems", "countryItem", "Lcom/sumsub/sns/camera/photo/presentation/b$e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.photo.presentation.SNSDocumentSelectorViewModel$viewState$1", f = "SNSDocumentSelectorViewModel.kt", l = {115}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements q<com.sumsub.sns.core.domain.b, Boolean, c, List<? extends SNSCountryPicker.CountryItem>, SNSCountryPicker.CountryItem, kotlin.coroutines.d<? super e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33188a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33189b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ boolean f33190c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f33191d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f33192e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f33193f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b f33194g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(b bVar, kotlin.coroutines.d<? super o> dVar) {
            super(6, dVar);
            this.f33194g = bVar;
        }

        public final Object a(com.sumsub.sns.core.domain.b bVar, boolean z10, @NotNull c cVar, @NotNull List<SNSCountryPicker.CountryItem> list, SNSCountryPicker.CountryItem countryItem, kotlin.coroutines.d<? super e> dVar) {
            o oVar = new o(this.f33194g, dVar);
            oVar.f33189b = bVar;
            oVar.f33190c = z10;
            oVar.f33191d = cVar;
            oVar.f33192e = list;
            oVar.f33193f = countryItem;
            return oVar.invokeSuspend(Unit.f39065a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return a((com.sumsub.sns.core.domain.b) obj, ((Boolean) obj2).booleanValue(), (c) obj3, (List) obj4, (SNSCountryPicker.CountryItem) obj5, (kotlin.coroutines.d) obj6);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: com.sumsub.sns.core.domain.b} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f33188a
                r3 = 1
                if (r2 == 0) goto L_0x0030
                if (r2 != r3) goto L_0x0028
                boolean r1 = r0.f33190c
                java.lang.Object r2 = r0.f33193f
                com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r2 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r2
                java.lang.Object r3 = r0.f33192e
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r4 = r0.f33191d
                com.sumsub.sns.camera.photo.presentation.b$c r4 = (com.sumsub.sns.camera.photo.presentation.b.c) r4
                java.lang.Object r5 = r0.f33189b
                com.sumsub.sns.core.domain.b r5 = (com.sumsub.sns.core.domain.b) r5
                sk.u.b(r19)
                r12 = r1
                r14 = r2
                r13 = r3
                r11 = r4
                r9 = r5
                goto L_0x0060
            L_0x0028:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0030:
                sk.u.b(r19)
                java.lang.Object r2 = r0.f33189b
                r5 = r2
                com.sumsub.sns.core.domain.b r5 = (com.sumsub.sns.core.domain.b) r5
                boolean r2 = r0.f33190c
                java.lang.Object r4 = r0.f33191d
                com.sumsub.sns.camera.photo.presentation.b$c r4 = (com.sumsub.sns.camera.photo.presentation.b.c) r4
                java.lang.Object r6 = r0.f33192e
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r7 = r0.f33193f
                com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r7 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r7
                com.sumsub.sns.camera.photo.presentation.b r8 = r0.f33194g
                r0.f33189b = r5
                r0.f33191d = r4
                r0.f33192e = r6
                r0.f33193f = r7
                r0.f33190c = r2
                r0.f33188a = r3
                java.lang.Object r3 = r8.awaitViewModelPrepared(r0)
                if (r3 != r1) goto L_0x005b
                return r1
            L_0x005b:
                r12 = r2
                r11 = r4
                r9 = r5
                r13 = r6
                r14 = r7
            L_0x0060:
                com.sumsub.sns.camera.photo.presentation.b$e r1 = new com.sumsub.sns.camera.photo.presentation.b$e
                r10 = 0
                com.sumsub.sns.camera.photo.presentation.b r2 = r0.f33194g
                com.sumsub.sns.camera.photo.presentation.b$f r15 = r2.a()
                r16 = 2
                r17 = 0
                r8 = r1
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.extensions.a r15, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.domain.a r16, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.domain.k r17, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.common.a r18, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.dynamic.b r19) {
        /*
            r13 = this;
            r0 = r13
            r1 = r18
            r2 = r19
            r13.<init>(r1, r2)
            r2 = r14
            r0.f33121a = r2
            r2 = r15
            r0.f33122b = r2
            r2 = r16
            r0.f33123c = r2
            r2 = r17
            r0.f33124d = r2
            r0.f33125e = r1
            com.sumsub.sns.camera.photo.presentation.b$g r1 = new com.sumsub.sns.camera.photo.presentation.b$g
            r2 = 0
            r1.<init>(r13, r2)
            on.f r1 = on.h.z(r1)
            com.sumsub.sns.camera.photo.presentation.b$h r3 = new com.sumsub.sns.camera.photo.presentation.b$h
            r3.<init>(r2)
            on.f r1 = on.h.G(r1, r3)
            ln.j0 r3 = ln.c1.b()
            on.f r1 = on.h.C(r1, r3)
            on.l0 r1 = r13.a(r1, r2)
            r0.f33126f = r1
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            on.x r3 = on.n0.a(r3)
            r0.f33127g = r3
            on.x r4 = on.n0.a(r2)
            r0.f33128h = r4
            com.sumsub.sns.camera.photo.presentation.b$l r5 = new com.sumsub.sns.camera.photo.presentation.b$l
            r5.<init>(r4, r13)
            com.sumsub.sns.camera.photo.presentation.b$m r6 = new com.sumsub.sns.camera.photo.presentation.b$m
            r6.<init>(r5, r13)
            com.sumsub.sns.camera.photo.presentation.b$i r5 = new com.sumsub.sns.camera.photo.presentation.b$i
            r5.<init>(r13, r2)
            on.f r5 = on.h.f(r6, r5)
            com.sumsub.sns.camera.photo.presentation.b$j r6 = new com.sumsub.sns.camera.photo.presentation.b$j
            r6.<init>(r13, r2)
            on.f r5 = on.h.G(r5, r6)
            ln.j0 r6 = ln.c1.b()
            on.f r5 = on.h.C(r5, r6)
            com.sumsub.sns.camera.photo.presentation.b$c r6 = new com.sumsub.sns.camera.photo.presentation.b$c
            r7 = 3
            r6.<init>(r2, r2, r7, r2)
            on.l0 r5 = r13.a(r5, r6)
            r0.f33129i = r5
            com.sumsub.sns.camera.photo.presentation.b$n r6 = new com.sumsub.sns.camera.photo.presentation.b$n
            r6.<init>(r1)
            com.sumsub.sns.camera.photo.presentation.b$k r7 = new com.sumsub.sns.camera.photo.presentation.b$k
            r7.<init>(r13, r2)
            on.f r6 = on.h.G(r6, r7)
            java.util.List r7 = kotlin.collections.r.j()
            on.l0 r6 = r13.a(r6, r7)
            r0.f33130j = r6
            com.sumsub.sns.camera.photo.presentation.b$o r7 = new com.sumsub.sns.camera.photo.presentation.b$o
            r7.<init>(r13, r2)
            r14 = r1
            r15 = r3
            r16 = r5
            r17 = r6
            r18 = r4
            r19 = r7
            on.f r1 = on.h.l(r14, r15, r16, r17, r18, r19)
            ln.k2 r2 = ln.c1.c()
            on.f r1 = on.h.C(r1, r2)
            com.sumsub.sns.camera.photo.presentation.b$e r12 = new com.sumsub.sns.camera.photo.presentation.b$e
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 127(0x7f, float:1.78E-43)
            r11 = 0
            r2 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            on.l0 r1 = r13.a(r1, r12)
            r0.f33131k = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.<init>(java.lang.String, com.sumsub.sns.core.data.source.extensions.a, com.sumsub.sns.core.domain.a, com.sumsub.sns.core.domain.k, com.sumsub.sns.core.data.source.common.a, com.sumsub.sns.core.data.source.dynamic.b):void");
    }

    private final CharSequence b() {
        b.c strings = getStrings();
        s0 s0Var = s0.f39155a;
        return ExtensionsKt.getByPriority(strings, String.format("sns_step_%s_selector_country_placeholder", Arrays.copyOf(new Object[]{this.f33121a}, 1)), String.format("sns_step_%s_selector_country_placeholder", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1)));
    }

    private final CharSequence c() {
        b.c strings = getStrings();
        s0 s0Var = s0.f39155a;
        return ExtensionsKt.getByPriority(strings, String.format("sns_step_%s_selector_country_prompt", Arrays.copyOf(new Object[]{this.f33121a}, 1)), String.format("sns_step_%s_selector_country_prompt", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1)));
    }

    private final CharSequence d() {
        b.c strings = getStrings();
        s0 s0Var = s0.f39155a;
        return ExtensionsKt.getByPriority(strings, String.format("sns_step_%s_selector_iddoc_prompt", Arrays.copyOf(new Object[]{this.f33121a}, 1)), String.format("sns_step_%s_selector_iddoc_prompt", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1)));
    }

    private final CharSequence e() {
        b.c strings = getStrings();
        s0 s0Var = s0.f39155a;
        return ExtensionsKt.getByPriority(strings, String.format("sns_step_%s_selector_footerHtml", Arrays.copyOf(new Object[]{this.f33121a}, 1)), String.format("sns_step_%s_selector_footerHtml", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1)));
    }

    private final CharSequence f() {
        b.c strings = getStrings();
        s0 s0Var = s0.f39155a;
        return ExtensionsKt.getByPriority(strings, String.format("sns_step_%s_selector_iddoc_listIsEmpty", Arrays.copyOf(new Object[]{this.f33121a}, 1)), String.format("sns_step_%s_selector_iddoc_listIsEmpty", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1)));
    }

    @NotNull
    /* renamed from: g */
    public l0<e> getViewState() {
        return this.f33131k;
    }

    public final void h() {
        if (this.f33127g.getValue().booleanValue()) {
            this.f33127g.setValue(Boolean.FALSE);
        }
    }

    public final void i() {
        if (!this.f33130j.getValue().isEmpty()) {
            if (this.f33127g.getValue().booleanValue()) {
                wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "onSelectCountryClick: dialog already shown", (Throwable) null, 4, (Object) null);
            } else {
                this.f33127g.setValue(Boolean.TRUE);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "Lcom/sumsub/sns/camera/photo/presentation/b$b;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "documents", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "currentCountryKey", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<C0522b> f33134a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33135b;

        public c() {
            this((List) null, (String) null, 3, (DefaultConstructorMarker) null);
        }

        public c(@NotNull List<C0522b> list, String str) {
            this.f33134a = list;
            this.f33135b = str;
        }

        public final String c() {
            return this.f33135b;
        }

        @NotNull
        public final List<C0522b> d() {
            return this.f33134a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f33134a, cVar.f33134a) && Intrinsics.a(this.f33135b, cVar.f33135b);
        }

        public int hashCode() {
            int hashCode = this.f33134a.hashCode() * 31;
            String str = this.f33135b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Documents(documents=" + this.f33134a + ", currentCountryKey=" + this.f33135b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? r.j() : list, (i10 & 2) != 0 ? null : str);
        }
    }

    public final void a(SNSCountryPicker.CountryItem countryItem) {
        if (countryItem != null && !Intrinsics.a(this.f33128h.getValue(), countryItem)) {
            this.f33128h.setValue(countryItem);
            this.f33125e.a(countryItem.getCode());
            SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
            if (eventHandler != null) {
                eventHandler.onEvent(new SNSEvent.CountrySelected(countryItem.getCode(), true));
            }
        }
    }

    public final void a(@NotNull String str) {
        String c10 = this.f33129i.getValue().c();
        if (c10 != null) {
            SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
            if (eventHandler != null) {
                eventHandler.onEvent(new SNSEvent.DocumentTypeSelected(c10, str));
            }
            fireEvent(new d(c10, str, (DefaultConstructorMarker) null));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001f\u001a\u00020\b\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010,¢\u0006\u0004\b2\u00103J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010&\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010+\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u00101\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/b$e;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/domain/b;", "a", "Lcom/sumsub/sns/core/domain/b;", "h", "()Lcom/sumsub/sns/core/domain/b;", "countries", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "currentCountryKey", "Lcom/sumsub/sns/camera/photo/presentation/b$c;", "c", "Lcom/sumsub/sns/camera/photo/presentation/b$c;", "l", "()Lcom/sumsub/sns/camera/photo/presentation/b$c;", "documents", "d", "Z", "k", "()Z", "dialogIsVisible", "", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "e", "Ljava/util/List;", "j", "()Ljava/util/List;", "dialogCountryItems", "f", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "m", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "selectedCountry", "Lcom/sumsub/sns/camera/photo/presentation/b$f;", "g", "Lcom/sumsub/sns/camera/photo/presentation/b$f;", "n", "()Lcom/sumsub/sns/camera/photo/presentation/b$f;", "viewText", "<init>", "(Lcom/sumsub/sns/core/domain/b;Ljava/lang/String;Lcom/sumsub/sns/camera/photo/presentation/b$c;ZLjava/util/List;Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;Lcom/sumsub/sns/camera/photo/presentation/b$f;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final com.sumsub.sns.core.domain.b f33138a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33139b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final c f33140c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f33141d;

        /* renamed from: e  reason: collision with root package name */
        private final List<SNSCountryPicker.CountryItem> f33142e;

        /* renamed from: f  reason: collision with root package name */
        private final SNSCountryPicker.CountryItem f33143f;

        /* renamed from: g  reason: collision with root package name */
        private final f f33144g;

        public e() {
            this((com.sumsub.sns.core.domain.b) null, (String) null, (c) null, false, (List) null, (SNSCountryPicker.CountryItem) null, (f) null, 127, (DefaultConstructorMarker) null);
        }

        public e(com.sumsub.sns.core.domain.b bVar, String str, @NotNull c cVar, boolean z10, List<SNSCountryPicker.CountryItem> list, SNSCountryPicker.CountryItem countryItem, f fVar) {
            this.f33138a = bVar;
            this.f33139b = str;
            this.f33140c = cVar;
            this.f33141d = z10;
            this.f33142e = list;
            this.f33143f = countryItem;
            this.f33144g = fVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.a(this.f33138a, eVar.f33138a) && Intrinsics.a(this.f33139b, eVar.f33139b) && Intrinsics.a(this.f33140c, eVar.f33140c) && this.f33141d == eVar.f33141d && Intrinsics.a(this.f33142e, eVar.f33142e) && Intrinsics.a(this.f33143f, eVar.f33143f) && Intrinsics.a(this.f33144g, eVar.f33144g);
        }

        public int hashCode() {
            com.sumsub.sns.core.domain.b bVar = this.f33138a;
            int i10 = 0;
            int hashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
            String str = this.f33139b;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f33140c.hashCode()) * 31;
            boolean z10 = this.f33141d;
            if (z10) {
                z10 = true;
            }
            int i11 = (hashCode2 + (z10 ? 1 : 0)) * 31;
            List<SNSCountryPicker.CountryItem> list = this.f33142e;
            int hashCode3 = (i11 + (list == null ? 0 : list.hashCode())) * 31;
            SNSCountryPicker.CountryItem countryItem = this.f33143f;
            int hashCode4 = (hashCode3 + (countryItem == null ? 0 : countryItem.hashCode())) * 31;
            f fVar = this.f33144g;
            if (fVar != null) {
                i10 = fVar.hashCode();
            }
            return hashCode4 + i10;
        }

        public final List<SNSCountryPicker.CountryItem> j() {
            return this.f33142e;
        }

        public final boolean k() {
            return this.f33141d;
        }

        @NotNull
        public final c l() {
            return this.f33140c;
        }

        public final SNSCountryPicker.CountryItem m() {
            return this.f33143f;
        }

        public final f n() {
            return this.f33144g;
        }

        @NotNull
        public String toString() {
            return "ViewState(countries=" + this.f33138a + ", currentCountryKey=" + this.f33139b + ", documents=" + this.f33140c + ", dialogIsVisible=" + this.f33141d + ", dialogCountryItems=" + this.f33142e + ", selectedCountry=" + this.f33143f + ", viewText=" + this.f33144g + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ e(com.sumsub.sns.core.domain.b r7, java.lang.String r8, com.sumsub.sns.camera.photo.presentation.b.c r9, boolean r10, java.util.List r11, com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem r12, com.sumsub.sns.camera.photo.presentation.b.f r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            /*
                r6 = this;
                r15 = r14 & 1
                r0 = 0
                if (r15 == 0) goto L_0x0007
                r15 = r0
                goto L_0x0008
            L_0x0007:
                r15 = r7
            L_0x0008:
                r7 = r14 & 2
                if (r7 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r8
            L_0x000f:
                r7 = r14 & 4
                if (r7 == 0) goto L_0x0019
                com.sumsub.sns.camera.photo.presentation.b$c r9 = new com.sumsub.sns.camera.photo.presentation.b$c
                r7 = 3
                r9.<init>(r0, r0, r7, r0)
            L_0x0019:
                r2 = r9
                r7 = r14 & 8
                if (r7 == 0) goto L_0x0021
                r10 = 0
                r3 = 0
                goto L_0x0022
            L_0x0021:
                r3 = r10
            L_0x0022:
                r7 = r14 & 16
                if (r7 == 0) goto L_0x0028
                r4 = r0
                goto L_0x0029
            L_0x0028:
                r4 = r11
            L_0x0029:
                r7 = r14 & 32
                if (r7 == 0) goto L_0x002f
                r5 = r0
                goto L_0x0030
            L_0x002f:
                r5 = r12
            L_0x0030:
                r7 = r14 & 64
                if (r7 == 0) goto L_0x0036
                r14 = r0
                goto L_0x0037
            L_0x0036:
                r14 = r13
            L_0x0037:
                r7 = r6
                r8 = r15
                r9 = r1
                r10 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.photo.presentation.b.e.<init>(com.sumsub.sns.core.domain.b, java.lang.String, com.sumsub.sns.camera.photo.presentation.b$c, boolean, java.util.List, com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem, com.sumsub.sns.camera.photo.presentation.b$f, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* access modifiers changed from: private */
    public final f a() {
        return new f(c(), d(), this.f33122b.a(e()), this.f33122b.a(f()), b());
    }

    private final <T> l0<T> a(on.f<? extends T> fVar, T t10) {
        return on.h.O(fVar, v0.a(this), h0.a.b(h0.f44413a, 0, 0, 3, (Object) null), t10);
    }
}
