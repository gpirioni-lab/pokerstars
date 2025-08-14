package com.sumsub.sns.core.data.serializer;

import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/data/serializer/a;", "Lwn/c;", "Ljava/util/Date;", "Lyn/f;", "encoder", "value", "", "a", "Lyn/e;", "decoder", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Ljava/text/SimpleDateFormat;", "c", "Ljava/text/SimpleDateFormat;", "dateFormat", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a implements c<Date> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f34138a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f34139b = h.a("DateSerializer", e.i.f43434a);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final SimpleDateFormat f34140c = new SimpleDateFormat(com.sumsub.sentry.e.f32806d);

    private a() {
    }

    /* renamed from: a */
    public void serialize(@NotNull yn.f fVar, @NotNull Date date) {
        fVar.G(f34140c.format(date));
    }

    @NotNull
    public f getDescriptor() {
        return f34139b;
    }

    @NotNull
    /* renamed from: a */
    public Date deserialize(@NotNull yn.e eVar) {
        try {
            Date parse = f34140c.parse(eVar.A());
            if (parse == null) {
                return new Date();
            }
            return parse;
        } catch (Throwable unused) {
            return new Date();
        }
    }
}
