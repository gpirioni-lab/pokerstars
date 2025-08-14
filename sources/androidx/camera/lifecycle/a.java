package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.lifecycle.v;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import v0.f;

final class a extends LifecycleCameraRepository.a {

    /* renamed from: a  reason: collision with root package name */
    private final v f2874a;

    /* renamed from: b  reason: collision with root package name */
    private final f.b f2875b;

    a(v vVar, f.b bVar) {
        if (vVar != null) {
            this.f2874a = vVar;
            if (bVar != null) {
                this.f2875b = bVar;
                return;
            }
            throw new NullPointerException("Null cameraId");
        }
        throw new NullPointerException("Null lifecycleOwner");
    }

    @NonNull
    public f.b b() {
        return this.f2875b;
    }

    @NonNull
    public v c() {
        return this.f2874a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifecycleCameraRepository.a)) {
            return false;
        }
        LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
        if (!this.f2874a.equals(aVar.c()) || !this.f2875b.equals(aVar.b())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f2874a.hashCode() ^ 1000003) * 1000003) ^ this.f2875b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f2874a + ", cameraId=" + this.f2875b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
