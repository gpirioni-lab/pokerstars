package tk;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class h implements Externalizable {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f40046c = new a((DefaultConstructorMarker) null);
    private static final long serialVersionUID = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Collection<?> f40047a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40048b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public h(@NotNull Collection<?> collection, int i10) {
        this.f40047a = collection;
        this.f40048b = i10;
    }

    private final Object readResolve() {
        return this.f40047a;
    }

    public void readExternal(@NotNull ObjectInput objectInput) {
        Collection<?> collection;
        byte readByte = objectInput.readByte();
        byte b10 = readByte & 1;
        if ((readByte & -2) == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                int i10 = 0;
                if (b10 == 0) {
                    List d10 = q.d(readInt);
                    while (i10 < readInt) {
                        d10.add(objectInput.readObject());
                        i10++;
                    }
                    collection = q.a(d10);
                } else if (b10 == 1) {
                    Set c10 = s0.c(readInt);
                    while (i10 < readInt) {
                        c10.add(objectInput.readObject());
                        i10++;
                    }
                    collection = s0.a(c10);
                } else {
                    throw new InvalidObjectException("Unsupported collection type tag: " + b10 + '.');
                }
                this.f40047a = collection;
                return;
            }
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        throw new InvalidObjectException("Unsupported flags value: " + readByte + '.');
    }

    public void writeExternal(@NotNull ObjectOutput objectOutput) {
        objectOutput.writeByte(this.f40048b);
        objectOutput.writeInt(this.f40047a.size());
        for (Object writeObject : this.f40047a) {
            objectOutput.writeObject(writeObject);
        }
    }

    public h() {
        this(r.j(), 0);
    }
}
