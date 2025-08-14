package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.firebase.messaging.Constants;
import q0.j;

@RequiresApi
public class y1 {

    /* renamed from: d  reason: collision with root package name */
    private static final Size f2101d = new Size(1920, 1080);

    /* renamed from: e  reason: collision with root package name */
    private static final Object f2102e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private static volatile y1 f2103f;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final DisplayManager f2104a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Size f2105b = null;

    /* renamed from: c  reason: collision with root package name */
    private final j f2106c = new j();

    private y1(@NonNull Context context) {
        this.f2104a = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    private Size a() {
        Size size;
        Point point = new Point();
        c().getRealSize(point);
        if (point.x > point.y) {
            size = new Size(point.x, point.y);
        } else {
            size = new Size(point.y, point.x);
        }
        int width = size.getWidth() * size.getHeight();
        Size size2 = f2101d;
        if (width > size2.getWidth() * size2.getHeight()) {
            size = size2;
        }
        return this.f2106c.a(size);
    }

    @NonNull
    public static y1 b(@NonNull Context context) {
        if (f2103f == null) {
            synchronized (f2102e) {
                if (f2103f == null) {
                    f2103f = new y1(context);
                }
            }
        }
        return f2103f;
    }

    @NonNull
    public Display c() {
        Display[] displays = this.f2104a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display display = null;
        int i10 = -1;
        for (Display display2 : displays) {
            if (display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        if (display != null) {
            return display;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Size d() {
        if (this.f2105b != null) {
            return this.f2105b;
        }
        this.f2105b = a();
        return this.f2105b;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f2105b = a();
    }
}
