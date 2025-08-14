package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000b\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage$ClientMessage$Type", "", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$Type;", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "b", "USER_VISIBILITY_STATE", "SCREENSHOT_MADE", "COULD_NOT_MAKE_SCREENSHOT", "VERIFY_MOBILE_PHONE_TAN_SUCCESS", "CANCEL_VERIFY_MOBILE_PHONE_TAN", "VERIFY_MOBILE_PHONE_TAN_REQUESTED", "VERIFY_MOBILE_PHONE_TAN_RETRY_CODE", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public enum SNSMessage$ClientMessage$Type {
    USER_VISIBILITY_STATE("userVisibilityState"),
    SCREENSHOT_MADE("screenshotMade"),
    COULD_NOT_MAKE_SCREENSHOT("couldNotMakeScreenshot"),
    VERIFY_MOBILE_PHONE_TAN_SUCCESS("verifyMobilePhoneTanSuccess"),
    CANCEL_VERIFY_MOBILE_PHONE_TAN("cancelVerifyMobilePhoneTan"),
    VERIFY_MOBILE_PHONE_TAN_REQUESTED("verifyMobilePhoneTanRequested"),
    VERIFY_MOBILE_PHONE_TAN_RETRY_CODE("verifyMobilePhoneTanRetryCode");
    
    @NotNull
    public static final b Companion = null;
    @NotNull
    private final String value;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ClientMessage.Type.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$Type;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<SNSMessage$ClientMessage$Type> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33629a = null;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33630b = null;

        static {
            f33629a = new a();
            d0 d0Var = new d0("com.sumsub.sns.core.data.model.SNSMessage.ClientMessage.Type", 7);
            d0Var.k("userVisibilityState", false);
            d0Var.k("screenshotMade", false);
            d0Var.k("couldNotMakeScreenshot", false);
            d0Var.k("verifyMobilePhoneTanSuccess", false);
            d0Var.k("cancelVerifyMobilePhoneTan", false);
            d0Var.k("verifyMobilePhoneTanRequested", false);
            d0Var.k("verifyMobilePhoneTanRetryCode", false);
            f33630b = d0Var;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public SNSMessage$ClientMessage$Type deserialize(@NotNull e eVar) {
            return SNSMessage$ClientMessage$Type.values()[eVar.e(getDescriptor())];
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{e2.f43502a};
        }

        @NotNull
        public f getDescriptor() {
            return f33630b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull SNSMessage$ClientMessage$Type sNSMessage$ClientMessage$Type) {
            fVar.k(getDescriptor(), sNSMessage$ClientMessage$Type.ordinal());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$Type$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$Type;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<SNSMessage$ClientMessage$Type> serializer() {
            return a.f33629a;
        }
    }

    static {
        Companion = new b((DefaultConstructorMarker) null);
    }

    private SNSMessage$ClientMessage$Type(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
