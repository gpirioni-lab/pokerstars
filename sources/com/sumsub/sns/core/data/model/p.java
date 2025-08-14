package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0006B\u0012\u0012\u0006\u0010\u0014\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\nJ!\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0006\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0006\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0001\u0014\u0001\u00020\bø\u0001\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/data/model/p;", "", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "", "fallback", "a", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)I", "other", "", "(Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "value", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class p {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f33888b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f33889c = b("PASSPORT");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f33890d = b("DRIVERS");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f33891e = b("ID_CARD");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f33892f = b("RESIDENCE_PERMIT");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f33893g = b("OTHER");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f33894h = b("SELFIE");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33895a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R \u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/data/model/p$a;", "", "Lcom/sumsub/sns/core/data/model/p;", "IDCard", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ResidencePermit", "e", "Other", "c", "Selfie", "f", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String b() {
            return p.f33891e;
        }

        @NotNull
        public final String c() {
            return p.f33893g;
        }

        @NotNull
        public final String e() {
            return p.f33892f;
        }

        @NotNull
        public final String f() {
            return p.f33894h;
        }
    }

    private /* synthetic */ p(String str) {
        this.f33895a = str;
    }

    public static final /* synthetic */ p a(String str) {
        return new p(str);
    }

    public static /* synthetic */ CharSequence a(String str, b.c cVar, CharSequence charSequence, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charSequence = null;
        }
        return a(str, cVar, charSequence);
    }

    public static boolean a(String str, Object obj) {
        return (obj instanceof p) && Intrinsics.a(str, ((p) obj).h());
    }

    public static final boolean a(String str, String str2) {
        return Intrinsics.a(str, str2);
    }

    @NotNull
    public static String b(@NotNull String str) {
        return str;
    }

    public static int c(String str) {
        return str.hashCode();
    }

    public static String d(String str) {
        return "IdentityType(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return a(this.f33895a, obj);
    }

    public final /* synthetic */ String h() {
        return this.f33895a;
    }

    public int hashCode() {
        return c(this.f33895a);
    }

    public String toString() {
        return d(this.f33895a);
    }

    @NotNull
    public static final CharSequence a(String str, @NotNull b.c cVar, CharSequence charSequence) {
        s0 s0Var = s0.f39155a;
        String a10 = cVar.a(String.format("sns_iddoc_type_%s", Arrays.copyOf(new Object[]{str}, 1)));
        if (a10 != null) {
            return a10;
        }
        return charSequence == null ? str : charSequence;
    }
}
