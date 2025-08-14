package sg;

import androidx.annotation.NonNull;
import com.google.android.gms.wallet.WalletConstants;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final int f39728a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f39729b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Long> f39730c;

    public j(int i10, boolean z10, @NonNull List<Long> list) {
        this.f39728a = i10;
        this.f39729b = z10;
        this.f39730c = list;
    }

    @NonNull
    public List<Long> a() {
        return this.f39730c;
    }

    public int b() {
        return this.f39728a;
    }

    public boolean c() {
        return this.f39729b;
    }

    public boolean d() {
        int i10 = this.f39728a;
        return i10 >= 200 && i10 < 300;
    }

    public boolean e(Map<Integer, Boolean> map) {
        if (d() || c()) {
            return false;
        }
        if (map.containsKey(Integer.valueOf(this.f39728a))) {
            Boolean bool = map.get(Integer.valueOf(this.f39728a));
            Objects.requireNonNull(bool);
            return bool.booleanValue();
        }
        return !new HashSet(Arrays.asList(new Integer[]{400, 401, 403, Integer.valueOf(WalletConstants.ERROR_CODE_INVALID_TRANSACTION), 422})).contains(Integer.valueOf(this.f39728a));
    }
}
