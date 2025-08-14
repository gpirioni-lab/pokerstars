package com.urbanairship.job;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.a;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.util.UAStringUtil;
import java.util.concurrent.Executor;
import si.e;
import si.f;

@VisibleForTesting
interface JobRunner {

    public static class DefaultRunner implements JobRunner {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f37436a = AirshipExecutors.newSerialExecutor();

        private AirshipComponent c(@NonNull UAirship uAirship, String str) {
            if (UAStringUtil.isEmpty(str)) {
                return null;
            }
            for (AirshipComponent next : uAirship.getComponents()) {
                if (next.getClass().getName().equals(str)) {
                    return next;
                }
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void d(AirshipComponent airshipComponent, UAirship uAirship, JobInfo jobInfo, a aVar) {
            JobResult onPerformJob = airshipComponent.onPerformJob(uAirship, jobInfo);
            UALog.v("Finished: %s with result: %s", jobInfo, onPerformJob);
            aVar.accept(onPerformJob);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(JobInfo jobInfo, a aVar) {
            UAirship waitForTakeOff = UAirship.waitForTakeOff(5000);
            if (waitForTakeOff == null) {
                UALog.e("UAirship not ready. Rescheduling job: %s", jobInfo);
                aVar.accept(JobResult.RETRY);
                return;
            }
            AirshipComponent c10 = c(waitForTakeOff, jobInfo.getAirshipComponentName());
            if (c10 == null) {
                UALog.e("Unavailable to find airship components for jobInfo: %s", jobInfo);
                aVar.accept(JobResult.SUCCESS);
            } else if (!c10.isComponentEnabled()) {
                UALog.d("Component disabled. Dropping jobInfo: %s", jobInfo);
                aVar.accept(JobResult.SUCCESS);
            } else {
                c10.getJobExecutor(jobInfo).execute(new f(c10, waitForTakeOff, jobInfo, aVar));
            }
        }

        public void run(@NonNull JobInfo jobInfo, @NonNull a<JobResult> aVar) {
            this.f37436a.execute(new e(this, jobInfo, aVar));
        }
    }

    void run(@NonNull JobInfo jobInfo, @NonNull a<JobResult> aVar);
}
