package com.sumsub.sns.core.data.source.dynamic;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.sumsub.sns.core.data.model.SNSMessage;
import com.sumsub.sns.core.data.model.d;
import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.s;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import on.f;
import on.l0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0003\n\r\u0013J\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u001d\u0010\n\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tH¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000fJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0011J\u0013\u0010\n\u001a\u00020\u0014H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0004J\u0013\u0010\u0013\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0004R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u001cø\u0001\u0001\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b;", "", "", "d", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "id", "", "reload", "Lcom/sumsub/sns/core/data/model/g;", "a", "(Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "b", "applicant", "(Lcom/sumsub/sns/core/data/model/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/s;", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/e;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "Lon/l0;", "Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "()Lon/l0;", "dataFlow", "Lon/f;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "()Lon/f;", "socketEventsFlow", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface b {

    @Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\rBM\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b¢\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b \u0010\u0010¨\u0006$"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "", "", "i", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/model/g;", "a", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "f", "()Lcom/sumsub/sns/core/data/source/dynamic/d;", "applicant", "Lcom/sumsub/sns/core/data/model/s;", "b", "h", "documentStatus", "Lcom/sumsub/sns/core/data/model/e;", "c", "g", "config", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "d", "k", "strings", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "e", "j", "featureFlags", "<init>", "(Lcom/sumsub/sns/core/data/source/dynamic/d;Lcom/sumsub/sns/core/data/source/dynamic/d;Lcom/sumsub/sns/core/data/source/dynamic/d;Lcom/sumsub/sns/core/data/source/dynamic/d;Lcom/sumsub/sns/core/data/source/dynamic/d;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final C0574a f34332f = new C0574a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d<g> f34333a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final d<s> f34334b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final d<e> f34335c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final d<c> f34336d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final d<C0575b> f34337e;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a$a;", "", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.source.dynamic.b$a$a  reason: collision with other inner class name */
        public static final class C0574a {
            private C0574a() {
            }

            public /* synthetic */ C0574a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a(@NotNull d<g> dVar, @NotNull d<s> dVar2, @NotNull d<e> dVar3, @NotNull d<c> dVar4, @NotNull d<C0575b> dVar5) {
            this.f34333a = dVar;
            this.f34334b = dVar2;
            this.f34335c = dVar3;
            this.f34336d = dVar4;
            this.f34337e = dVar5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f34333a, aVar.f34333a) && Intrinsics.a(this.f34334b, aVar.f34334b) && Intrinsics.a(this.f34335c, aVar.f34335c) && Intrinsics.a(this.f34336d, aVar.f34336d) && Intrinsics.a(this.f34337e, aVar.f34337e);
        }

        @NotNull
        public final d<g> f() {
            return this.f34333a;
        }

        @NotNull
        public final d<e> g() {
            return this.f34335c;
        }

        @NotNull
        public final d<s> h() {
            return this.f34334b;
        }

        public int hashCode() {
            return (((((((this.f34333a.hashCode() * 31) + this.f34334b.hashCode()) * 31) + this.f34335c.hashCode()) * 31) + this.f34336d.hashCode()) * 31) + this.f34337e.hashCode();
        }

        public final Throwable i() {
            Throwable a10 = this.f34333a.a();
            if (a10 != null) {
                return a10;
            }
            Throwable a11 = this.f34334b.a();
            return a11 == null ? this.f34335c.a() : a11;
        }

        @NotNull
        public String toString() {
            return "Data(applicant=" + this.f34333a + ", documentStatus=" + this.f34334b + ", config=" + this.f34335c + ", strings=" + this.f34336d + ", featureFlags=" + this.f34337e + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "", "", "Lcom/sumsub/sns/core/data/source/dynamic/b$b$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "list", "<init>", "(Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.source.dynamic.b$b  reason: collision with other inner class name */
    public static final class C0575b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<a> f34338a;

        @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$b$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "name", "b", "Z", "f", "()Z", "isEnabled", "c", "e", "value", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.source.dynamic.b$b$a */
        public static final class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final String f34339a;

            /* renamed from: b  reason: collision with root package name */
            private final boolean f34340b;

            /* renamed from: c  reason: collision with root package name */
            private final String f34341c;

            public a(@NotNull String str, boolean z10, String str2) {
                this.f34339a = str;
                this.f34340b = z10;
                this.f34341c = str2;
            }

            @NotNull
            public final String d() {
                return this.f34339a;
            }

            public final String e() {
                return this.f34341c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.a(this.f34339a, aVar.f34339a) && this.f34340b == aVar.f34340b && Intrinsics.a(this.f34341c, aVar.f34341c);
            }

            public final boolean f() {
                return this.f34340b;
            }

            public int hashCode() {
                int hashCode = this.f34339a.hashCode() * 31;
                boolean z10 = this.f34340b;
                if (z10) {
                    z10 = true;
                }
                int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
                String str = this.f34341c;
                return i10 + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "FeatureFlag(name=" + this.f34339a + ", isEnabled=" + this.f34340b + ", value=" + this.f34341c + ')';
            }
        }

        public C0575b(@NotNull List<a> list) {
            this.f34338a = list;
        }

        @NotNull
        public final List<a> a() {
            return this.f34338a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B/\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003J\t\u0010\b\u001a\u00020\u0003HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "", "", "", "keys", "a", "([Ljava/lang/String;)Ljava/lang/String;", "resourceKey", "toString", "", "hashCode", "other", "", "equals", "", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "strings", "", "Lcom/sumsub/sns/core/data/model/d;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "agreements", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, String> f34342a;

        /* renamed from: b  reason: collision with root package name */
        private final List<d> f34343b;

        public c() {
            this((Map) null, (List) null, 3, (DefaultConstructorMarker) null);
        }

        public c(@NotNull Map<String, String> map, List<d> list) {
            this.f34342a = map;
            this.f34343b = list;
        }

        @NotNull
        public final String a(@NotNull String... strArr) {
            String str;
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    str = a(strArr[i10]);
                    if (str != null) {
                        break;
                    }
                    i10++;
                } else {
                    str = null;
                    break;
                }
            }
            return str == null ? "" : str;
        }

        public final List<d> c() {
            return this.f34343b;
        }

        @NotNull
        public final Map<String, String> d() {
            return this.f34342a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f34342a, cVar.f34342a) && Intrinsics.a(this.f34343b, cVar.f34343b);
        }

        public int hashCode() {
            int hashCode = this.f34342a.hashCode() * 31;
            List<d> list = this.f34343b;
            return hashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Strings(strings=" + this.f34342a + ", agreements=" + this.f34343b + ')';
        }

        public final String a(@NotNull String str) {
            com.sumsub.ff.a aVar = com.sumsub.ff.a.f32415a;
            if (aVar.m().g() && r.x(aVar.m().f(), UserMetadata.KEYDATA_FILENAME, true)) {
                return str;
            }
            String str2 = this.f34342a.get(str);
            if (str2 != null) {
                return str2;
            }
            com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(this);
            wg.a.a(aVar2, a10, "DataRepository: " + str + " is not found", (Throwable) null, 4, (Object) null);
            if (aVar.m().g()) {
                return str;
            }
            return null;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(Map map, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? n0.i() : map, (i10 & 2) != 0 ? null : list);
        }
    }

    Object a(g gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar);

    Object a(String str, boolean z10, @NotNull kotlin.coroutines.d<? super g> dVar);

    Object a(@NotNull kotlin.coroutines.d<? super c> dVar);

    Object a(boolean z10, @NotNull kotlin.coroutines.d<? super d<e>> dVar);

    @NotNull
    f<SNSMessage.ServerMessage> a();

    Object b(String str, boolean z10, @NotNull kotlin.coroutines.d<? super d<g>> dVar);

    Object b(boolean z10, @NotNull kotlin.coroutines.d<? super d<s>> dVar);

    @NotNull
    l0<a> b();

    Object c(@NotNull kotlin.coroutines.d<? super C0575b> dVar);

    Object c(boolean z10, @NotNull kotlin.coroutines.d<? super e> dVar);

    Object d(@NotNull kotlin.coroutines.d<? super Unit> dVar);
}
