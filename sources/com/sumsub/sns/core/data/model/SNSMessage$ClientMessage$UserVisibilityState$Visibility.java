package com.sumsub.sns.core.data.model;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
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

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000b\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage$ClientMessage$UserVisibilityState$Visibility", "", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$UserVisibilityState$Visibility;", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "b", "VISIBLE", "HIDDEN", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public enum SNSMessage$ClientMessage$UserVisibilityState$Visibility {
    VISIBLE("visible"),
    HIDDEN(StyleConstants.PropertyNames.HIDDEN);
    
    @NotNull
    public static final b Companion = null;
    @NotNull
    private final String value;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ClientMessage.UserVisibilityState.Visibility.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$UserVisibilityState$Visibility;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<SNSMessage$ClientMessage$UserVisibilityState$Visibility> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33631a = null;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33632b = null;

        static {
            f33631a = new a();
            d0 d0Var = new d0("com.sumsub.sns.core.data.model.SNSMessage.ClientMessage.UserVisibilityState.Visibility", 2);
            d0Var.k("visible", false);
            d0Var.k(StyleConstants.PropertyNames.HIDDEN, false);
            f33632b = d0Var;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public SNSMessage$ClientMessage$UserVisibilityState$Visibility deserialize(@NotNull e eVar) {
            return SNSMessage$ClientMessage$UserVisibilityState$Visibility.values()[eVar.e(getDescriptor())];
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{e2.f43502a};
        }

        @NotNull
        public f getDescriptor() {
            return f33632b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull SNSMessage$ClientMessage$UserVisibilityState$Visibility sNSMessage$ClientMessage$UserVisibilityState$Visibility) {
            fVar.k(getDescriptor(), sNSMessage$ClientMessage$UserVisibilityState$Visibility.ordinal());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$UserVisibilityState$Visibility$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ClientMessage$UserVisibilityState$Visibility;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<SNSMessage$ClientMessage$UserVisibilityState$Visibility> serializer() {
            return a.f33631a;
        }
    }

    static {
        Companion = new b((DefaultConstructorMarker) null);
    }

    private SNSMessage$ClientMessage$UserVisibilityState$Visibility(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
