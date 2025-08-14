package k7;

import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lk7/b;", "", "", "storageVal", "I", "getStorageVal", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "SIGN_UP", "UN_AUTH", "AUTH", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum b {
    SIGN_UP(0),
    UN_AUTH(1),
    AUTH(2);
    
    @NotNull
    public static final a Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final SparseArray<b> storageValMap = null;
    private final int storageVal;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lk7/b$a;", "", "", "storageVal", "Lk7/b;", "a", "Landroid/util/SparseArray;", "storageValMap", "Landroid/util/SparseArray;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(int i10) {
            return (b) b.storageValMap.get(i10);
        }
    }

    static {
        int i10;
        Companion = new a((DefaultConstructorMarker) null);
        storageValMap = new SparseArray<>(values().length);
        for (b bVar : values()) {
            storageValMap.put(bVar.storageVal, bVar);
        }
    }

    private b(int i10) {
        this.storageVal = i10;
    }

    public final int getStorageVal() {
        return this.storageVal;
    }
}
