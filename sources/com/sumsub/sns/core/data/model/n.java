package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.SNSException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\b\u000e\u000fB\u001f\b\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/n;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "exception", "", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "payload", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "c", "d", "Lcom/sumsub/sns/core/data/model/n$a;", "Lcom/sumsub/sns/core/data/model/n$b;", "Lcom/sumsub/sns/core/data/model/n$c;", "Lcom/sumsub/sns/core/data/model/n$d;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class n implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f33871a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f33872b;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/data/model/n$a;", "Lcom/sumsub/sns/core/data/model/n;", "", "exception", "", "payload", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends n {
        public a() {
            this((Throwable) null, (Object) null, 3, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(Throwable th2, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2, (i10 & 2) != 0 ? null : obj);
        }

        public a(Throwable th2, Object obj) {
            super(th2, obj, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/data/model/n$b;", "Lcom/sumsub/sns/core/data/model/n;", "", "exception", "", "payload", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends n {
        public b() {
            this((Throwable) null, (Object) null, 3, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(Throwable th2, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2, (i10 & 2) != 0 ? null : obj);
        }

        public b(Throwable th2, Object obj) {
            super(th2, obj, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/data/model/n$c;", "Lcom/sumsub/sns/core/data/model/n;", "", "exception", "", "payload", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends n {
        public c() {
            this((Throwable) null, (Object) null, 3, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(Throwable th2, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2, (i10 & 2) != 0 ? null : obj);
        }

        public c(Throwable th2, Object obj) {
            super(th2, obj, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/data/model/n$d;", "Lcom/sumsub/sns/core/data/model/n;", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "description", "Lcom/sumsub/sns/core/data/model/SNSException$Api;", "exception", "", "payload", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/model/SNSException$Api;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends n {

        /* renamed from: c  reason: collision with root package name */
        private final String f33873c;

        public d(String str, SNSException.Api api, Object obj) {
            super(api, obj, (DefaultConstructorMarker) null);
            this.f33873c = str;
        }

        public final String c() {
            return this.f33873c;
        }
    }

    private n(Throwable th2, Object obj) {
        this.f33871a = th2;
        this.f33872b = obj;
    }

    public /* synthetic */ n(Throwable th2, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, obj);
    }

    public final Throwable a() {
        return this.f33871a;
    }

    public final Object b() {
        return this.f33872b;
    }
}
