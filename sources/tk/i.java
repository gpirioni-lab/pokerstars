package tk;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

final class i implements Externalizable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f40049b = new a((DefaultConstructorMarker) null);
    private static final long serialVersionUID = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Map<?, ?> f40050a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public i(@NotNull Map<?, ?> map) {
        this.f40050a = map;
    }

    private final Object readResolve() {
        return this.f40050a;
    }

    public void readExternal(@NotNull ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        if (readByte == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                Map d10 = m0.d(readInt);
                for (int i10 = 0; i10 < readInt; i10++) {
                    d10.put(objectInput.readObject(), objectInput.readObject());
                }
                this.f40050a = m0.b(d10);
                return;
            }
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        throw new InvalidObjectException("Unsupported flags value: " + readByte);
    }

    public void writeExternal(@NotNull ObjectOutput objectOutput) {
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.f40050a.size());
        for (Map.Entry next : this.f40050a.entrySet()) {
            objectOutput.writeObject(next.getKey());
            objectOutput.writeObject(next.getValue());
        }
    }

    public i() {
        this(n0.i());
    }
}
