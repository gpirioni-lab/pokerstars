package com.sumsub.ml.core;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0006J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0004\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/ml/core/c;", "Input", "Output", "", "input", "Lcom/sumsub/ml/core/c$a;", "a", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface c<Input, Output> {

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0004\u0004\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H&\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/sumsub/ml/core/c$a;", "Output", "", "", "a", "<init>", "()V", "b", "c", "d", "Lcom/sumsub/ml/core/c$a$a;", "Lcom/sumsub/ml/core/c$a$b;", "Lcom/sumsub/ml/core/c$a$c;", "Lcom/sumsub/ml/core/c$a$d;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a<Output> {

        @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\b\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\t\u0010\u0005\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/ml/core/c$a$a;", "Output", "Lcom/sumsub/ml/core/c$a;", "", "a", "toString", "", "hashCode", "", "other", "", "equals", "", "Ljava/lang/Throwable;", "c", "()Ljava/lang/Throwable;", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.ml.core.c$a$a  reason: collision with other inner class name */
        public static final class C0506a<Output> extends a<Output> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f32548a;

            public C0506a(@NotNull Throwable th2) {
                super((DefaultConstructorMarker) null);
                this.f32548a = th2;
            }

            @NotNull
            public String a() {
                return Constants.IPC_BUNDLE_KEY_SEND_ERROR;
            }

            @NotNull
            public final Throwable c() {
                return this.f32548a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0506a) && Intrinsics.a(this.f32548a, ((C0506a) obj).f32548a);
            }

            public int hashCode() {
                return this.f32548a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(throwable=" + this.f32548a + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/sumsub/ml/core/c$a$b;", "Output", "Lcom/sumsub/ml/core/c$a;", "", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b<Output> extends a<Output> {
            public b() {
                super((DefaultConstructorMarker) null);
            }

            @NotNull
            public String a() {
                return "skip";
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00028\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\t\u0010\u0005\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u000f\u001a\u00028\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/ml/core/c$a$c;", "Output", "Lcom/sumsub/ml/core/c$a;", "", "a", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "result", "<init>", "(Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.ml.core.c$a$c  reason: collision with other inner class name */
        public static final class C0507c<Output> extends a<Output> {

            /* renamed from: a  reason: collision with root package name */
            private final Output f32549a;

            public C0507c(Output output) {
                super((DefaultConstructorMarker) null);
                this.f32549a = output;
            }

            @NotNull
            public String a() {
                return FirebaseAnalytics.Param.SUCCESS;
            }

            public final Output c() {
                return this.f32549a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0507c) && Intrinsics.a(this.f32549a, ((C0507c) obj).f32549a);
            }

            public int hashCode() {
                Output output = this.f32549a;
                if (output == null) {
                    return 0;
                }
                return output.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(result=" + this.f32549a + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/sumsub/ml/core/c$a$d;", "Output", "Lcom/sumsub/ml/core/c$a;", "", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class d<Output> extends a<Output> {
            public d() {
                super((DefaultConstructorMarker) null);
            }

            @NotNull
            public String a() {
                return "timeout";
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract String a();
    }

    Object a(Input input, @NotNull d<? super a<Output>> dVar);
}
