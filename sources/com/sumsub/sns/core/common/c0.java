package com.sumsub.sns.core.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/common/c0;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "text", "<init>", "(Ljava/lang/String;)V", "b", "c", "d", "Lcom/sumsub/sns/core/common/c0$a;", "Lcom/sumsub/sns/core/common/c0$b;", "Lcom/sumsub/sns/core/common/c0$c;", "Lcom/sumsub/sns/core/common/c0$d;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33453a;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/common/c0$a;", "Lcom/sumsub/sns/core/common/c0;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends c0 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f33454b = new a();

        private a() {
            super("NFC disabled", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/common/c0$b;", "Lcom/sumsub/sns/core/common/c0;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends c0 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final b f33455b = new b();

        private b() {
            super("NFC enabled", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/common/c0$c;", "Lcom/sumsub/sns/core/common/c0;", "", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends c0 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f33456b;

        public c(@NotNull Throwable th2) {
            super("NFC Error", (DefaultConstructorMarker) null);
            this.f33456b = th2;
        }

        @NotNull
        public final Throwable b() {
            return this.f33456b;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/common/c0$d;", "Lcom/sumsub/sns/core/common/c0;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends c0 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final d f33457b = new d();

        private d() {
            super("Device has no NFC onboard", (DefaultConstructorMarker) null);
        }
    }

    private c0(String str) {
        this.f33453a = str;
    }

    public /* synthetic */ c0(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String a() {
        return this.f33453a;
    }
}
