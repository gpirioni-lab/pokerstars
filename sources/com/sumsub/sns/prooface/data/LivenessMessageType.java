package com.sumsub.sns.prooface.data;

import com.urbanairship.util.PlatformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/prooface/data/LivenessMessageType;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "iJNefb8LtyDElPoR", "startLivenessSession", "livenessClientError", "livenessFragment", "livenessSessionStarted", "livenessSessionInProgress", "livenessSessionCompleted", "livenessSessionTerminated", "bye", "unknown", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public enum LivenessMessageType {
    startLivenessSession("startLivenessSession"),
    livenessClientError("livenessClientError"),
    livenessFragment("livenessFragment"),
    livenessSessionStarted("livenessSessionStarted"),
    livenessSessionInProgress("livenessSessionInProgress"),
    livenessSessionCompleted("livenessSessionCompleted"),
    livenessSessionTerminated("livenessSessionTerminated"),
    bye("bye"),
    unknown(PlatformUtils.UNKNOWN);
    
    @NotNull
    public static final iJNefb8LtyDElPoR Companion = null;
    @NotNull
    private final String type;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/prooface/data/LivenessMessageType$iJNefb8LtyDElPoR;", "", "", "type", "Lcom/sumsub/sns/prooface/data/LivenessMessageType;", "wrgwWYmEq4lCRZfeconmk", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class iJNefb8LtyDElPoR {
        private iJNefb8LtyDElPoR() {
        }

        public /* synthetic */ iJNefb8LtyDElPoR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LivenessMessageType wrgwWYmEq4lCRZfeconmk(String str) {
            LivenessMessageType livenessMessageType;
            LivenessMessageType[] values = LivenessMessageType.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    livenessMessageType = null;
                    break;
                }
                livenessMessageType = values[i10];
                if (Intrinsics.a(livenessMessageType.getType(), str)) {
                    break;
                }
                i10++;
            }
            return livenessMessageType == null ? LivenessMessageType.unknown : livenessMessageType;
        }
    }

    static {
        Companion = new iJNefb8LtyDElPoR((DefaultConstructorMarker) null);
    }

    private LivenessMessageType(String str) {
        this.type = str;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
