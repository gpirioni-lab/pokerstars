package si;

import androidx.core.util.a;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobRunner;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobRunner.DefaultRunner f39742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JobInfo f39743b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f39744c;

    public /* synthetic */ e(JobRunner.DefaultRunner defaultRunner, JobInfo jobInfo, a aVar) {
        this.f39742a = defaultRunner;
        this.f39743b = jobInfo;
        this.f39744c = aVar;
    }

    public final void run() {
        this.f39742a.e(this.f39743b, this.f39744c);
    }
}
