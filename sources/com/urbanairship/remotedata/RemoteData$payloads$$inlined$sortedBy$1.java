package com.urbanairship.remotedata;

import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class RemoteData$payloads$$inlined$sortedBy$1<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ List f37888a;

    public RemoteData$payloads$$inlined$sortedBy$1(List list) {
        this.f37888a = list;
    }

    public final int compare(T t10, T t11) {
        return b.a(Integer.valueOf(this.f37888a.indexOf(((RemoteDataPayload) t10).getType())), Integer.valueOf(this.f37888a.indexOf(((RemoteDataPayload) t11).getType())));
    }
}
