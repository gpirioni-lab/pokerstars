package com.sumsub.sns.core.data.model;

import com.urbanairship.util.Attributes;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.r;
import xn.a;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0012\u001a\u00020\u000f8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"com/sumsub/sns/core/data/model/SNSDocumentDefinition.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSDocumentDefinition;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "deserialize", "Lyn/f;", "encoder", "value", "", "serialize", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public final class SNSDocumentDefinition$$serializer implements i0<SNSDocumentDefinition> {
    @NotNull
    public static final SNSDocumentDefinition$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    static {
        SNSDocumentDefinition$$serializer sNSDocumentDefinition$$serializer = new SNSDocumentDefinition$$serializer();
        INSTANCE = sNSDocumentDefinition$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSDocumentDefinition", sNSDocumentDefinition$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("idDocType", true);
        pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SNSDocumentDefinition$$serializer() {
    }

    @NotNull
    public c<?>[] childSerializers() {
        e2 e2Var = e2.f43502a;
        return new c[]{a.t(e2Var), a.t(e2Var)};
    }

    @NotNull
    public SNSDocumentDefinition deserialize(@NotNull e eVar) {
        int i10;
        Object obj;
        Object obj2;
        f descriptor2 = getDescriptor();
        yn.c b10 = eVar.b(descriptor2);
        if (b10.o()) {
            e2 e2Var = e2.f43502a;
            obj = b10.p(descriptor2, 0, e2Var, null);
            obj2 = b10.p(descriptor2, 1, e2Var, null);
            i10 = 3;
        } else {
            obj2 = null;
            Object obj3 = null;
            int i11 = 0;
            boolean z10 = true;
            while (z10) {
                int n10 = b10.n(descriptor2);
                if (n10 == -1) {
                    z10 = false;
                } else if (n10 == 0) {
                    obj3 = b10.p(descriptor2, 0, e2.f43502a, obj3);
                    i11 |= 1;
                } else if (n10 == 1) {
                    obj2 = b10.p(descriptor2, 1, e2.f43502a, obj2);
                    i11 |= 2;
                } else {
                    throw new r(n10);
                }
            }
            obj = obj3;
            i10 = i11;
        }
        b10.c(descriptor2);
        return new SNSDocumentDefinition(i10, (String) obj, (String) obj2, (z1) null);
    }

    @NotNull
    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull yn.f fVar, @NotNull SNSDocumentDefinition sNSDocumentDefinition) {
        f descriptor2 = getDescriptor();
        d b10 = fVar.b(descriptor2);
        SNSDocumentDefinition.write$Self(sNSDocumentDefinition, b10, descriptor2);
        b10.c(descriptor2);
    }

    @NotNull
    public c<?>[] typeParametersSerializers() {
        return i0.a.a(this);
    }
}
