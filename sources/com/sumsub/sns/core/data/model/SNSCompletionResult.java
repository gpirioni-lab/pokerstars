package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "", "()V", "AbnormalTermination", "SuccessTermination", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult$AbnormalTermination;", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult$SuccessTermination;", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SNSCompletionResult {

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSCompletionResult$AbnormalTermination;", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "exception", "Ljava/lang/Throwable;", "getException", "()Ljava/lang/Throwable;", "<init>", "(Ljava/lang/Throwable;)V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class AbnormalTermination extends SNSCompletionResult {
        private final Throwable exception;

        public AbnormalTermination() {
            this((Throwable) null, 1, (DefaultConstructorMarker) null);
        }

        public AbnormalTermination(Throwable th2) {
            super((DefaultConstructorMarker) null);
            this.exception = th2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AbnormalTermination) && Intrinsics.a(this.exception, ((AbnormalTermination) obj).exception);
        }

        public final Throwable getException() {
            return this.exception;
        }

        public int hashCode() {
            Throwable th2 = this.exception;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        @NotNull
        public String toString() {
            return "AbnormalTermination(exception=" + this.exception + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AbnormalTermination(Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSCompletionResult$SuccessTermination;", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "reason", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "getReason", "()Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSLivenessReason;)V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class SuccessTermination extends SNSCompletionResult {
        private final SNSLivenessReason reason;

        public SuccessTermination() {
            this((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null);
        }

        public SuccessTermination(SNSLivenessReason sNSLivenessReason) {
            super((DefaultConstructorMarker) null);
            this.reason = sNSLivenessReason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SuccessTermination) && Intrinsics.a(this.reason, ((SuccessTermination) obj).reason);
        }

        public int hashCode() {
            SNSLivenessReason sNSLivenessReason = this.reason;
            if (sNSLivenessReason == null) {
                return 0;
            }
            return sNSLivenessReason.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessTermination(reason=" + this.reason + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SuccessTermination(SNSLivenessReason sNSLivenessReason, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : sNSLivenessReason);
        }
    }

    private SNSCompletionResult() {
    }

    public /* synthetic */ SNSCompletionResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
