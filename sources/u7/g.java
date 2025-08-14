package u7;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u0011"}, d2 = {"Lu7/g;", "", "Lu7/e;", "line", "", "a", "Lu7/d;", "filter", "", "b", "Ljava/util/concurrent/LinkedBlockingQueue;", "Ljava/util/concurrent/LinkedBlockingQueue;", "backingQueue", "", "maxSize", "<init>", "(I)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LinkedBlockingQueue<e> f17187a;

    public g(int i10) {
        this.f17187a = new LinkedBlockingQueue<>(i10);
    }

    public final boolean a(@NotNull e eVar) {
        while (!this.f17187a.offer(eVar)) {
            this.f17187a.remove();
        }
        return true;
    }

    @NotNull
    public final List<e> b(@NotNull d dVar) {
        boolean z10;
        LinkedBlockingQueue<e> linkedBlockingQueue = this.f17187a;
        ArrayList arrayList = new ArrayList();
        for (T next : linkedBlockingQueue) {
            if (((e) next).a().compareTo(dVar) <= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
