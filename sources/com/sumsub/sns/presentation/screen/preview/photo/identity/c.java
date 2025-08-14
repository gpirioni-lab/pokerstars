package com.sumsub.sns.presentation.screen.preview.photo.identity;

import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import b3.d;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.domain.m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/identity/c;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "state", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/data/model/Document;", "a", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/a;", "b", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lb3/d;", "owner", "Landroid/os/Bundle;", "args", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Document f35837a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.a f35838b;

    public c(@NotNull Document document, @NotNull d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
        super(dVar, bundle);
        this.f35837a = document;
        this.f35838b = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
        return new b(this.f35837a, n0Var, new m(this.f35838b), this.f35838b.k(), this.f35838b.m(), this.f35838b.n(), this.f35838b.u(), com.sumsub.ml.badphotos.a.f32500p.a(this.f35838b.g(), this.f35838b.i(), this.f35838b.v().getUrl(), this.f35837a.getType()), new com.sumsub.sns.core.domain.a(this.f35838b.k(), this.f35838b.m()));
    }
}
