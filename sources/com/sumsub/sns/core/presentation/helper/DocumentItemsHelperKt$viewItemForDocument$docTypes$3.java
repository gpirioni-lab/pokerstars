package com.sumsub.sns.core.presentation.helper;

import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class DocumentItemsHelperKt$viewItemForDocument$docTypes$3 extends t implements Function1<String, CharSequence> {
    final /* synthetic */ b.c $strings;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DocumentItemsHelperKt$viewItemForDocument$docTypes$3(b.c cVar) {
        super(1);
        this.$strings = cVar;
    }

    @NotNull
    public final CharSequence invoke(@NotNull String str) {
        return p.a(p.b(str), this.$strings, (CharSequence) null, 2, (Object) null);
    }
}
