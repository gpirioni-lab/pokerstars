package com.urbanairship.app;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ForwardingApplicationListener implements ApplicationListener {

    /* renamed from: a  reason: collision with root package name */
    private final List<ApplicationListener> f36561a = new ArrayList();

    public void addListener(@NonNull ApplicationListener applicationListener) {
        synchronized (this.f36561a) {
            this.f36561a.add(applicationListener);
        }
    }

    public void onBackground(long j10) {
        Iterator it = new ArrayList(this.f36561a).iterator();
        while (it.hasNext()) {
            ((ApplicationListener) it.next()).onBackground(j10);
        }
    }

    public void onForeground(long j10) {
        Iterator it = new ArrayList(this.f36561a).iterator();
        while (it.hasNext()) {
            ((ApplicationListener) it.next()).onForeground(j10);
        }
    }

    public void removeListener(@NonNull ApplicationListener applicationListener) {
        synchronized (this.f36561a) {
            this.f36561a.remove(applicationListener);
        }
    }
}
