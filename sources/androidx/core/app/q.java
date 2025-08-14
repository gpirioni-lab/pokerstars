package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import android.view.Window$OnFrameMetricsAvailableListener;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class q {

    /* renamed from: a  reason: collision with root package name */
    private final b f4369a;

    @RequiresApi
    private static class a extends b {

        /* renamed from: e  reason: collision with root package name */
        private static HandlerThread f4370e;

        /* renamed from: f  reason: collision with root package name */
        private static Handler f4371f;

        /* renamed from: a  reason: collision with root package name */
        int f4372a;

        /* renamed from: b  reason: collision with root package name */
        SparseIntArray[] f4373b = new SparseIntArray[9];

        /* renamed from: c  reason: collision with root package name */
        private final ArrayList<WeakReference<Activity>> f4374c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        Window$OnFrameMetricsAvailableListener f4375d = new C0039a();

        /* renamed from: androidx.core.app.q$a$a  reason: collision with other inner class name */
        class C0039a implements Window$OnFrameMetricsAvailableListener {
            C0039a() {
            }

            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f4372a & 1) != 0) {
                    aVar.e(aVar.f4373b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f4372a & 2) != 0) {
                    aVar2.e(aVar2.f4373b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f4372a & 4) != 0) {
                    aVar3.e(aVar3.f4373b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f4372a & 8) != 0) {
                    aVar4.e(aVar4.f4373b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f4372a & 16) != 0) {
                    aVar5.e(aVar5.f4373b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f4372a & 64) != 0) {
                    aVar6.e(aVar6.f4373b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f4372a & 32) != 0) {
                    aVar7.e(aVar7.f4373b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f4372a & 128) != 0) {
                    aVar8.e(aVar8.f4373b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f4372a & 256) != 0) {
                    aVar9.e(aVar9.f4373b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f4372a = i10;
        }

        public void a(Activity activity) {
            if (f4370e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f4370e = handlerThread;
                handlerThread.start();
                f4371f = new Handler(f4370e.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f4373b;
                if (sparseIntArrayArr[i10] == null && (this.f4372a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f4375d, f4371f);
            this.f4374c.add(new WeakReference(activity));
        }

        public SparseIntArray[] b() {
            return this.f4373b;
        }

        public SparseIntArray[] c(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f4374c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference next = it.next();
                if (next.get() == activity) {
                    this.f4374c.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f4375d);
            return this.f4373b;
        }

        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f4373b;
            this.f4373b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        /* access modifiers changed from: package-private */
        public void e(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    private static class b {
        b() {
        }

        public void a(Activity activity) {
        }

        public SparseIntArray[] b() {
            return null;
        }

        public SparseIntArray[] c(Activity activity) {
            return null;
        }

        public SparseIntArray[] d() {
            return null;
        }
    }

    public q() {
        this(1);
    }

    public void a(@NonNull Activity activity) {
        this.f4369a.a(activity);
    }

    @Nullable
    public SparseIntArray[] b() {
        return this.f4369a.b();
    }

    @Nullable
    public SparseIntArray[] c(@NonNull Activity activity) {
        return this.f4369a.c(activity);
    }

    @Nullable
    public SparseIntArray[] d() {
        return this.f4369a.d();
    }

    public q(int i10) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4369a = new a(i10);
        } else {
            this.f4369a = new b();
        }
    }
}
