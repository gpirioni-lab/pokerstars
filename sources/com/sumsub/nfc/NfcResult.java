package com.sumsub.nfc;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/nfc/NfcResult;", "", "<init>", "()V", "Failed", "a", "Lcom/sumsub/nfc/NfcResult$Failed;", "Lcom/sumsub/nfc/NfcResult$a;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class NfcResult {

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/sumsub/nfc/NfcResult$Failed;", "Lcom/sumsub/nfc/NfcResult;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/nfc/NfcResult$Failed$Reason;", "a", "Lcom/sumsub/nfc/NfcResult$Failed$Reason;", "b", "()Lcom/sumsub/nfc/NfcResult$Failed$Reason;", "reason", "<init>", "(Lcom/sumsub/nfc/NfcResult$Failed$Reason;)V", "Reason", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Failed extends NfcResult {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Reason f32627a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/nfc/NfcResult$Failed$Reason;", "", "(Ljava/lang/String;I)V", "AUTH_FAILED", "READ_FAILED", "TAG_WAS_LOST", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum Reason {
            AUTH_FAILED,
            READ_FAILED,
            TAG_WAS_LOST
        }

        public Failed(@NotNull Reason reason) {
            super((DefaultConstructorMarker) null);
            this.f32627a = reason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && this.f32627a == ((Failed) obj).f32627a;
        }

        public int hashCode() {
            return this.f32627a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(reason=" + this.f32627a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/nfc/NfcResult$a;", "Lcom/sumsub/nfc/NfcResult;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "files", "<init>", "(Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends NfcResult {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<byte[]> f32628a;

        public a(@NotNull List<byte[]> list) {
            super((DefaultConstructorMarker) null);
            this.f32628a = list;
        }

        @NotNull
        public final List<byte[]> b() {
            return this.f32628a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.a(this.f32628a, ((a) obj).f32628a);
        }

        public int hashCode() {
            return this.f32628a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(files=" + this.f32628a + ')';
        }
    }

    private NfcResult() {
    }

    public /* synthetic */ NfcResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
