package si;

import androidx.core.util.a;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobDispatcher f39738a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JobInfo f39739b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f39740c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f39741d;

    public /* synthetic */ d(JobDispatcher jobDispatcher, JobInfo jobInfo, long j10, a aVar) {
        this.f39738a = jobDispatcher;
        this.f39739b = jobInfo;
        this.f39740c = j10;
        this.f39741d = aVar;
    }

    public final void accept(Object obj) {
        this.f39738a.h(this.f39739b, this.f39740c, this.f39741d, (JobResult) obj);
    }
}
