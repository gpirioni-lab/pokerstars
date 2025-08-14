package si;

import androidx.concurrent.futures.c;
import androidx.core.util.a;
import com.urbanairship.job.AirshipWorker;
import com.urbanairship.job.JobResult;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.a f39736a;

    public /* synthetic */ b(c.a aVar) {
        this.f39736a = aVar;
    }

    public final void accept(Object obj) {
        AirshipWorker.d(this.f39736a, (JobResult) obj);
    }
}
