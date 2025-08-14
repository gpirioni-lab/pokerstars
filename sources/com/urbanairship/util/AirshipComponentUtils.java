package com.urbanairship.util;

import androidx.annotation.NonNull;
import com.urbanairship.AirshipComponent;
import com.urbanairship.UAirship;
import java.util.concurrent.Callable;

public class AirshipComponentUtils {

    class a implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f37995a;

        a(Class cls) {
            this.f37995a = cls;
        }

        /* renamed from: a */
        public T call() {
            return UAirship.shared().requireComponent(this.f37995a);
        }
    }

    @NonNull
    public static <T extends AirshipComponent> Callable<T> callableForComponent(@NonNull Class<T> cls) {
        return new a(cls);
    }
}
