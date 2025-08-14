package com.sumsub.sns.core.data.listener;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.h;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
final class SNSEvent$Companion$$cachedSerializer$delegate$1 extends t implements Function0<c<Object>> {
    public static final SNSEvent$Companion$$cachedSerializer$delegate$1 INSTANCE = new SNSEvent$Companion$$cachedSerializer$delegate$1();

    SNSEvent$Companion$$cachedSerializer$delegate$1() {
        super(0);
    }

    @NotNull
    public final c<Object> invoke() {
        return new h("com.sumsub.sns.core.data.listener.SNSEvent", n0.b(SNSEvent.class), new d[0], new c[0], new Annotation[0]);
    }
}
