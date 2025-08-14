package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0012\u001a\u00020\u000f8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"com/sumsub/sns/core/data/model/FlowType.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/FlowType;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "deserialize", "Lyn/f;", "encoder", "value", "", "serialize", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public final class FlowType$$serializer implements i0<FlowType> {
    @NotNull
    public static final FlowType$$serializer INSTANCE = new FlowType$$serializer();
    public static final /* synthetic */ f descriptor;

    static {
        d0 d0Var = new d0("com.sumsub.sns.core.data.model.FlowType", 3);
        d0Var.k("actions", false);
        d0Var.k("standalone", false);
        d0Var.k("module", false);
        descriptor = d0Var;
    }

    private FlowType$$serializer() {
    }

    @NotNull
    public c<?>[] childSerializers() {
        return new c[]{e2.f43502a};
    }

    @NotNull
    public FlowType deserialize(@NotNull e eVar) {
        return FlowType.values()[eVar.e(getDescriptor())];
    }

    @NotNull
    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull yn.f fVar, @NotNull FlowType flowType) {
        fVar.k(getDescriptor(), flowType.ordinal());
    }

    @NotNull
    public c<?>[] typeParametersSerializers() {
        return i0.a.a(this);
    }
}
