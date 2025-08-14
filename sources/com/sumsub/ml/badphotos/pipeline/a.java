package com.sumsub.ml.badphotos.pipeline;

import android.content.Context;
import com.sumsub.ml.core.pipeline.a;
import com.sumsub.ml.core.pipeline.core.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/ml/badphotos/pipeline/a;", "Lcom/sumsub/ml/core/pipeline/core/c;", "Lcom/sumsub/ml/core/pipeline/a$a;", "Lcom/sumsub/ml/core/buffer/a;", "input", "a", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a extends c<a.C0508a, com.sumsub.ml.core.buffer.a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32522a;

    public a(@NotNull Context context) {
        this.f32522a = context;
    }

    @NotNull
    /* renamed from: a */
    public com.sumsub.ml.core.buffer.a b(@NotNull a.C0508a aVar) {
        int c10 = aVar.c();
        int a10 = aVar.a();
        int[] b10 = aVar.b();
        float[] fArr = new float[(c10 * a10 * 3)];
        int length = b10.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            fArr[i11] = ((float) ((b10[i10] >> 16) & 255)) / 255.0f;
            i10++;
            i11++;
        }
        int length2 = b10.length;
        int i12 = 0;
        while (i12 < length2) {
            fArr[i11] = ((float) ((b10[i12] >> 8) & 255)) / 255.0f;
            i12++;
            i11++;
        }
        int length3 = b10.length;
        int i13 = 0;
        while (i13 < length3) {
            fArr[i11] = ((float) (b10[i13] & 255)) / 255.0f;
            i13++;
            i11++;
        }
        return new com.sumsub.ml.core.buffer.a(fArr, new int[]{1, 3, a10, c10});
    }
}
