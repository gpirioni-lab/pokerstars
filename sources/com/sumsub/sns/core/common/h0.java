package com.sumsub.sns.core.common;

import android.nfc.tech.IsoDep;
import android.os.Parcelable;
import android.view.View;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.model.r;
import com.sumsub.sns.core.domain.model.c;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J\u001c\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\fH&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H&J\u001c\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0002H&J0\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/common/h0;", "", "", "requestKey", "documentType", "", "a", "Lcom/sumsub/sns/core/data/model/Document;", "document", "b", "Lcom/sumsub/sns/core/data/model/r;", "mrtd", "Lkotlin/Function1;", "Landroid/nfc/tech/IsoDep;", "callback", "Lcom/sumsub/sns/core/data/model/n;", "error", "", "show", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "Landroid/os/Parcelable;", "payload", "url", "Ljava/io/File;", "file", "", "rotation", "Landroid/view/View;", "sharedView", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface h0 {
    void a();

    void a(@NotNull Document document);

    void a(@NotNull n nVar);

    void a(@NotNull r rVar);

    void a(@NotNull c cVar, Parcelable parcelable);

    void a(@NotNull File file, int i10, View view, String str);

    void a(@NotNull String str);

    void a(@NotNull String str, @NotNull String str2);

    void a(@NotNull Function1<? super IsoDep, Unit> function1);

    void a(boolean z10);

    void b(@NotNull Document document);
}
