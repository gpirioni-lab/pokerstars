package com.sumsub.sns.core.data.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "Ljava/io/Serializable;", "", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "CancelledByHostApplication", "CompletedUnsuccessfullyAllowContinue", "InitializationError", "NetworkError", "UnknownInternalError", "UserCancelled", "VeritifcationSuccessfully", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$CancelledByHostApplication;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$CompletedUnsuccessfullyAllowContinue;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$InitializationError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$NetworkError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$UnknownInternalError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$UserCancelled;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason$VeritifcationSuccessfully;", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public abstract class SNSLivenessReason implements Serializable {
    @NotNull
    private final String message;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$CancelledByHostApplication;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CancelledByHostApplication extends SNSLivenessReason {
        @NotNull
        public static final CancelledByHostApplication INSTANCE = new CancelledByHostApplication();

        private CancelledByHostApplication() {
            super("Canceled by host application", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$CompletedUnsuccessfullyAllowContinue;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CompletedUnsuccessfullyAllowContinue extends SNSLivenessReason {
        @NotNull
        public static final CompletedUnsuccessfullyAllowContinue INSTANCE = new CompletedUnsuccessfullyAllowContinue();

        private CompletedUnsuccessfullyAllowContinue() {
            super("Session completed unsuccessfully but allows to continue", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$InitializationError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "<init>", "(Ljava/lang/Exception;)V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class InitializationError extends SNSLivenessReason {
        @NotNull
        private final Exception exception;

        public InitializationError(@NotNull Exception exc) {
            super("Liveness initialization is failed", (DefaultConstructorMarker) null);
            this.exception = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InitializationError) && Intrinsics.a(this.exception, ((InitializationError) obj).exception);
        }

        @NotNull
        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "InitializationError(exception=" + this.exception + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001f\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$NetworkError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "<init>", "(Ljava/lang/Exception;)V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class NetworkError extends SNSLivenessReason {
        private final Exception exception;

        public NetworkError() {
            this((Exception) null, 1, (DefaultConstructorMarker) null);
        }

        public NetworkError(Exception exc) {
            super("Network connectivity issue encountered.", (DefaultConstructorMarker) null);
            this.exception = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NetworkError) && Intrinsics.a(this.exception, ((NetworkError) obj).exception);
        }

        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            Exception exc = this.exception;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        @NotNull
        public String toString() {
            return "NetworkError(exception=" + this.exception + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ NetworkError(Exception exc, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : exc);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$UnknownInternalError;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UnknownInternalError extends SNSLivenessReason {
        @NotNull
        public static final UnknownInternalError INSTANCE = new UnknownInternalError();

        private UnknownInternalError() {
            super("Session failed because of an unhandled internal error.", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$UserCancelled;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UserCancelled extends SNSLivenessReason {
        @NotNull
        public static final UserCancelled INSTANCE = new UserCancelled();

        private UserCancelled() {
            super("User cancelled before completing session.", (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSLivenessReason$VeritifcationSuccessfully;", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class VeritifcationSuccessfully extends SNSLivenessReason {
        @NotNull
        public static final VeritifcationSuccessfully INSTANCE = new VeritifcationSuccessfully();

        private VeritifcationSuccessfully() {
            super("The Liveness session was performed successfully ", (DefaultConstructorMarker) null);
        }
    }

    private SNSLivenessReason(String str) {
        this.message = str;
    }

    public /* synthetic */ SNSLivenessReason(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
