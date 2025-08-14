package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private SparseIntArray f4166a = new SparseIntArray();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<Integer, HashSet<WeakReference<a>>> f4167b = new HashMap<>();

    public interface a {
    }

    public void a(int i10, a aVar) {
        HashSet hashSet = this.f4167b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f4167b.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference(aVar));
    }
}
