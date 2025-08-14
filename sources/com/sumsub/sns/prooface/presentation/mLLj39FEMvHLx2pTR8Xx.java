package com.sumsub.sns.prooface.presentation;

import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import b3.d;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.domain.g;
import com.sumsub.sns.prooface.network.Liveness3dFaceRepository;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/mLLj39FEMvHLx2pTR8Xx;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "state", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/a;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lb3/d;", "owner", "Landroid/os/Bundle;", "args", "<init>", "(Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class mLLj39FEMvHLx2pTR8Xx extends a {
    @NotNull
    private final com.sumsub.sns.core.a wrgwWYmEq4lCRZfeconmk;

    public mLLj39FEMvHLx2pTR8Xx(@NotNull d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
        super(dVar, bundle);
        this.wrgwWYmEq4lCRZfeconmk = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
        g o10 = this.wrgwWYmEq4lCRZfeconmk.o();
        zn.a p10 = this.wrgwWYmEq4lCRZfeconmk.p();
        com.sumsub.sns.prooface.network.mLLj39FEMvHLx2pTR8Xx mllj39femvhlx2ptr8xx = new com.sumsub.sns.prooface.network.mLLj39FEMvHLx2pTR8Xx();
        OkHttpClient s10 = this.wrgwWYmEq4lCRZfeconmk.s();
        String str2 = (String) n0Var.e("EXTRA_ID_DOC_SET_TYPE");
        if (str2 == null) {
            str2 = p.f33888b.f();
        }
        return new iJNefb8LtyDElPoR(o10, p10, mllj39femvhlx2ptr8xx, new Liveness3dFaceRepository(s10, str2, this.wrgwWYmEq4lCRZfeconmk.v(), this.wrgwWYmEq4lCRZfeconmk.p(), this.wrgwWYmEq4lCRZfeconmk.x()), this.wrgwWYmEq4lCRZfeconmk.w(), this.wrgwWYmEq4lCRZfeconmk.k(), this.wrgwWYmEq4lCRZfeconmk.m());
    }
}
