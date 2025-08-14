package com.sumsub.sns.core.presentation.helper.camera;

import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/p;", "it", "", "invoke-wYDFDDU", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SNSCameraHelperStateFactory$prepareBriefDetails$detailsList$1 extends t implements Function1<p, CharSequence> {
    final /* synthetic */ b.c $strings;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSCameraHelperStateFactory$prepareBriefDetails$detailsList$1(b.c cVar) {
        super(1);
        this.$strings = cVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m23invokewYDFDDU(((p) obj).h());
    }

    @NotNull
    /* renamed from: invoke-wYDFDDU  reason: not valid java name */
    public final CharSequence m23invokewYDFDDU(@NotNull String str) {
        return p.a(str, this.$strings, (CharSequence) null, 2, (Object) null);
    }
}
