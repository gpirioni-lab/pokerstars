package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;

public final class r1 implements Iterable<Intent> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Intent> f4380a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final Context f4381b;

    public interface a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private r1(Context context) {
        this.f4381b = context;
    }

    @NonNull
    public static r1 e(@NonNull Context context) {
        return new r1(context);
    }

    @NonNull
    public r1 b(@NonNull Intent intent) {
        this.f4380a.add(intent);
        return this;
    }

    @NonNull
    public r1 c(@NonNull Activity activity) {
        Intent intent;
        if (activity instanceof a) {
            intent = ((a) activity).getSupportParentActivityIntent();
        } else {
            intent = null;
        }
        if (intent == null) {
            intent = s.a(activity);
        }
        if (intent != null) {
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(this.f4381b.getPackageManager());
            }
            d(component);
            b(intent);
        }
        return this;
    }

    @NonNull
    public r1 d(@NonNull ComponentName componentName) {
        int size = this.f4380a.size();
        try {
            Intent b10 = s.b(this.f4381b, componentName);
            while (b10 != null) {
                this.f4380a.add(size, b10);
                b10 = s.b(this.f4381b, b10.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    public void f() {
        g((Bundle) null);
    }

    public void g(@Nullable Bundle bundle) {
        if (!this.f4380a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.f4380a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!androidx.core.content.a.startActivities(this.f4381b, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f4381b.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f4380a.iterator();
    }
}
