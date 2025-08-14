package com.sumsub.sns.core.presentation.form;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "id", "", "uri", "Landroid/net/Uri;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class FormFragment$prepareObserver$1 extends t implements Function2<String, Uri, Unit> {
    final /* synthetic */ FormFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FormFragment$prepareObserver$1(FormFragment formFragment) {
        super(2);
        this.this$0 = formFragment;
    }

    public final void invoke(@NotNull String str, Uri uri) {
        this.this$0.handleFilePickResult(str, uri);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (Uri) obj2);
        return Unit.f39065a;
    }
}
