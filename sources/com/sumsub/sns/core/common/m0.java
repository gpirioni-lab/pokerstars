package com.sumsub.sns.core.common;

import com.sumsub.log.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/common/m0;", "", "Lcom/sumsub/sns/core/common/l0;", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class m0 {
    @NotNull
    public final l0 a() {
        try {
            Class.forName("com.google.mlkit.vision.face.FaceDetection");
            a.a(com.sumsub.log.a.f32454a, c.a(this), "Using MLKit Face rotation detector", (Throwable) null, 4, (Object) null);
            return new a0();
        } catch (Exception unused) {
            a.a(com.sumsub.log.a.f32454a, c.a(this), "Disable rotation detector", (Throwable) null, 4, (Object) null);
            return new l();
        }
    }
}
