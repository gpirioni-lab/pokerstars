package b1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.a;
import b1.o0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.concurrent.Executor;

final class j extends o0.i {

    /* renamed from: f  reason: collision with root package name */
    private final s f7846f;

    /* renamed from: g  reason: collision with root package name */
    private final Executor f7847g;

    /* renamed from: h  reason: collision with root package name */
    private final a<m1> f7848h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f7849i;

    /* renamed from: j  reason: collision with root package name */
    private final long f7850j;

    j(s sVar, @Nullable Executor executor, @Nullable a<m1> aVar, boolean z10, long j10) {
        if (sVar != null) {
            this.f7846f = sVar;
            this.f7847g = executor;
            this.f7848h = aVar;
            this.f7849i = z10;
            this.f7850j = j10;
            return;
        }
        throw new NullPointerException("Null getOutputOptions");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Executor L() {
        return this.f7847g;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public a<m1> V() {
        return this.f7848h;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public s W() {
        return this.f7846f;
    }

    /* access modifiers changed from: package-private */
    public long X() {
        return this.f7850j;
    }

    /* access modifiers changed from: package-private */
    public boolean Y() {
        return this.f7849i;
    }

    public boolean equals(Object obj) {
        Executor executor;
        a<m1> aVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0.i)) {
            return false;
        }
        o0.i iVar = (o0.i) obj;
        if (!this.f7846f.equals(iVar.W()) || ((executor = this.f7847g) != null ? !executor.equals(iVar.L()) : iVar.L() != null) || ((aVar = this.f7848h) != null ? !aVar.equals(iVar.V()) : iVar.V() != null) || this.f7849i != iVar.Y() || this.f7850j != iVar.X()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        int i11;
        int hashCode = (this.f7846f.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.f7847g;
        int i12 = 0;
        if (executor == null) {
            i10 = 0;
        } else {
            i10 = executor.hashCode();
        }
        int i13 = (hashCode ^ i10) * 1000003;
        a<m1> aVar = this.f7848h;
        if (aVar != null) {
            i12 = aVar.hashCode();
        }
        int i14 = (i13 ^ i12) * 1000003;
        if (this.f7849i) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        long j10 = this.f7850j;
        return ((i14 ^ i11) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "RecordingRecord{getOutputOptions=" + this.f7846f + ", getCallbackExecutor=" + this.f7847g + ", getEventListener=" + this.f7848h + ", hasAudioEnabled=" + this.f7849i + ", getRecordingId=" + this.f7850j + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
