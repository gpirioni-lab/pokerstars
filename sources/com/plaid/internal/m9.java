package com.plaid.internal;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class m9<T, U> {

    public static final class a<U> extends m9 {

        /* renamed from: a  reason: collision with root package name */
        public final U f22818a;

        /* renamed from: b  reason: collision with root package name */
        public final int f22819b;

        public a(U u10, int i10) {
            super((DefaultConstructorMarker) null);
            this.f22818a = u10;
            this.f22819b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f22818a, aVar.f22818a) && this.f22819b == aVar.f22819b;
        }

        public int hashCode() {
            U u10 = this.f22818a;
            return this.f22819b + ((u10 == null ? 0 : u10.hashCode()) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("HttpError(body=");
            a10.append(this.f22818a);
            a10.append(", code=");
            a10.append(this.f22819b);
            a10.append(')');
            return a10.toString();
        }
    }

    public static final class b extends m9 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final IOException f22820a;

        public b(@NotNull IOException iOException) {
            super((DefaultConstructorMarker) null);
            this.f22820a = iOException;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.a(this.f22820a, ((b) obj).f22820a);
        }

        public int hashCode() {
            return this.f22820a.hashCode();
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("NetworkError(error=");
            a10.append(this.f22820a);
            a10.append(')');
            return a10.toString();
        }
    }

    public static final class c<T> extends m9 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final T f22821a;

        public c(@NotNull T t10) {
            super((DefaultConstructorMarker) null);
            this.f22821a = t10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f22821a, ((c) obj).f22821a);
        }

        public int hashCode() {
            return this.f22821a.hashCode();
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("Success(body=");
            a10.append(this.f22821a);
            a10.append(')');
            return a10.toString();
        }
    }

    public static final class d extends m9 {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f22822a;

        public d(Throwable th2) {
            super((DefaultConstructorMarker) null);
            this.f22822a = th2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.a(this.f22822a, ((d) obj).f22822a);
        }

        public int hashCode() {
            Throwable th2 = this.f22822a;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("UnknownError(error=");
            a10.append(this.f22822a);
            a10.append(')');
            return a10.toString();
        }
    }

    public m9() {
    }

    public /* synthetic */ m9(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a() {
        return !(this instanceof c);
    }
}
