package com.sumsub.sns.core.data.source.log;

import com.sumsub.sns.core.data.model.LogParams;
import com.sumsub.sns.core.data.model.LogType;
import com.sumsub.sns.core.data.model.q;
import com.sumsub.sns.core.data.source.applicant.remote.e;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/data/source/log/c;", "Lcom/sumsub/sns/core/data/source/log/a;", "Lcom/sumsub/sns/core/data/model/LogType;", "type", "Lcom/sumsub/sns/core/data/model/LogParams;", "params", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "a", "(Lcom/sumsub/sns/core/data/model/LogType;Lcom/sumsub/sns/core/data/model/LogParams;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/log/b;", "Lcom/sumsub/sns/core/data/source/log/b;", "remote", "<init>", "(Lcom/sumsub/sns/core/data/source/log/b;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34471a;

    public c(@NotNull b bVar) {
        this.f34471a = bVar;
    }

    public Object a(@NotNull LogType logType, @NotNull LogParams logParams, @NotNull d<? super e> dVar) {
        return this.f34471a.a(logType.getValue(), q.a(logParams), dVar);
    }
}
