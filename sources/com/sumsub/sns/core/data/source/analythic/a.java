package com.sumsub.sns.core.data.source.analythic;

import com.sumsub.log.cacher.e;
import com.sumsub.sns.core.data.model.SNSTrackEvents;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/data/source/analythic/a;", "", "", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "events", "", "a", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/log/cacher/e;", "Lcom/sumsub/log/cacher/e;", "sink", "<init>", "(Lcom/sumsub/log/cacher/e;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e<List<SNSTrackEvents>> f34145a;

    public a(@NotNull e<List<SNSTrackEvents>> eVar) {
        this.f34145a = eVar;
    }

    public final Object a(@NotNull List<SNSTrackEvents> list, @NotNull d<? super Boolean> dVar) {
        return this.f34145a.a(list, dVar);
    }
}
