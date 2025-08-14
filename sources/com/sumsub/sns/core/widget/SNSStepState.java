package com.sumsub.sns.core.widget;

import com.sumsub.sns.core.R$attr;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\t\b\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSStepState;", "", "(Ljava/lang/String;I)V", "toDrawableState", "", "getToDrawableState", "()[I", "INIT", "PENDING", "APPROVED", "REJECTED", "PROCESSING", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SNSStepState {
    INIT,
    PENDING,
    APPROVED,
    REJECTED,
    PROCESSING;
    
    @NotNull
    public static final Companion Companion = null;
    @NotNull
    private static final int[] STATE_APPROVED = null;
    @NotNull
    private static final int[] STATE_INIT = null;
    @NotNull
    private static final int[] STATE_PENDING = null;
    @NotNull
    private static final int[] STATE_PROCESSING = null;
    @NotNull
    private static final int[] STATE_REJECTED = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSStepState$Companion;", "", "()V", "STATE_APPROVED", "", "STATE_INIT", "STATE_PENDING", "STATE_PROCESSING", "STATE_REJECTED", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] iArr = new int[SNSStepState.values().length];
            iArr[SNSStepState.INIT.ordinal()] = 1;
            iArr[SNSStepState.PENDING.ordinal()] = 2;
            iArr[SNSStepState.APPROVED.ordinal()] = 3;
            iArr[SNSStepState.REJECTED.ordinal()] = 4;
            iArr[SNSStepState.PROCESSING.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Companion = new Companion((DefaultConstructorMarker) null);
        STATE_INIT = new int[]{R$attr.sns_stateInit};
        STATE_PENDING = new int[]{R$attr.sns_statePending};
        STATE_APPROVED = new int[]{R$attr.sns_stateApproved};
        STATE_REJECTED = new int[]{R$attr.sns_stateRejected};
        STATE_PROCESSING = new int[]{R$attr.sns_stateProcessing};
    }

    @NotNull
    public final int[] getToDrawableState() {
        int i10 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i10 == 1) {
            return STATE_INIT;
        }
        if (i10 == 2) {
            return STATE_PENDING;
        }
        if (i10 == 3) {
            return STATE_APPROVED;
        }
        if (i10 == 4) {
            return STATE_REJECTED;
        }
        if (i10 == 5) {
            return STATE_PROCESSING;
        }
        throw new r();
    }
}
