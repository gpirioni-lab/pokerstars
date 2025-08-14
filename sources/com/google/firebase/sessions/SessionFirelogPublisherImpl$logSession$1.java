package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", l = {64, 72, 73}, m = "invokeSuspend")
final class SessionFirelogPublisherImpl$logSession$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ SessionDetails $sessionDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ SessionFirelogPublisherImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SessionFirelogPublisherImpl$logSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, SessionDetails sessionDetails, d<? super SessionFirelogPublisherImpl$logSession$1> dVar) {
        super(2, dVar);
        this.this$0 = sessionFirelogPublisherImpl;
        this.$sessionDetails = sessionDetails;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SessionFirelogPublisherImpl$logSession$1(this.this$0, this.$sessionDetails, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SessionFirelogPublisherImpl$logSession$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00f0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x006d
            if (r1 == r4) goto L_0x0069
            if (r1 == r3) goto L_0x0048
            if (r1 != r2) goto L_0x0040
            java.lang.Object r0 = r13.L$7
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r13.L$6
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r13.L$5
            com.google.firebase.sessions.ProcessDetails r2 = (com.google.firebase.sessions.ProcessDetails) r2
            java.lang.Object r3 = r13.L$4
            com.google.firebase.sessions.settings.SessionsSettings r3 = (com.google.firebase.sessions.settings.SessionsSettings) r3
            java.lang.Object r4 = r13.L$3
            com.google.firebase.sessions.SessionDetails r4 = (com.google.firebase.sessions.SessionDetails) r4
            java.lang.Object r5 = r13.L$2
            com.google.firebase.FirebaseApp r5 = (com.google.firebase.FirebaseApp) r5
            java.lang.Object r6 = r13.L$1
            com.google.firebase.sessions.SessionEvents r6 = (com.google.firebase.sessions.SessionEvents) r6
            java.lang.Object r7 = r13.L$0
            com.google.firebase.sessions.SessionFirelogPublisherImpl r7 = (com.google.firebase.sessions.SessionFirelogPublisherImpl) r7
            sk.u.b(r14)
            r8 = r7
            r10 = r6
            r6 = r0
            r0 = r10
            r11 = r5
            r5 = r1
            r1 = r11
            r12 = r4
            r4 = r2
            r2 = r12
            goto L_0x00fb
        L_0x0040:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0048:
            java.lang.Object r1 = r13.L$6
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r13.L$5
            com.google.firebase.sessions.ProcessDetails r3 = (com.google.firebase.sessions.ProcessDetails) r3
            java.lang.Object r4 = r13.L$4
            com.google.firebase.sessions.settings.SessionsSettings r4 = (com.google.firebase.sessions.settings.SessionsSettings) r4
            java.lang.Object r5 = r13.L$3
            com.google.firebase.sessions.SessionDetails r5 = (com.google.firebase.sessions.SessionDetails) r5
            java.lang.Object r6 = r13.L$2
            com.google.firebase.FirebaseApp r6 = (com.google.firebase.FirebaseApp) r6
            java.lang.Object r7 = r13.L$1
            com.google.firebase.sessions.SessionEvents r7 = (com.google.firebase.sessions.SessionEvents) r7
            java.lang.Object r8 = r13.L$0
            com.google.firebase.sessions.SessionFirelogPublisherImpl r8 = (com.google.firebase.sessions.SessionFirelogPublisherImpl) r8
            sk.u.b(r14)
            goto L_0x00d4
        L_0x0069:
            sk.u.b(r14)
            goto L_0x007b
        L_0x006d:
            sk.u.b(r14)
            com.google.firebase.sessions.SessionFirelogPublisherImpl r14 = r13.this$0
            r13.label = r4
            java.lang.Object r14 = r14.shouldLogSession(r13)
            if (r14 != r0) goto L_0x007b
            return r0
        L_0x007b:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L_0x0105
            com.google.firebase.sessions.SessionFirelogPublisherImpl r14 = r13.this$0
            com.google.firebase.sessions.SessionEvents r1 = com.google.firebase.sessions.SessionEvents.INSTANCE
            com.google.firebase.FirebaseApp r4 = r14.firebaseApp
            com.google.firebase.sessions.SessionDetails r5 = r13.$sessionDetails
            com.google.firebase.sessions.SessionFirelogPublisherImpl r6 = r13.this$0
            com.google.firebase.sessions.settings.SessionsSettings r6 = r6.sessionSettings
            com.google.firebase.sessions.ProcessDetailsProvider r7 = com.google.firebase.sessions.ProcessDetailsProvider.INSTANCE
            com.google.firebase.sessions.SessionFirelogPublisherImpl r8 = r13.this$0
            com.google.firebase.FirebaseApp r8 = r8.firebaseApp
            android.content.Context r8 = r8.getApplicationContext()
            com.google.firebase.sessions.ProcessDetails r8 = r7.getCurrentProcessDetails(r8)
            com.google.firebase.sessions.SessionFirelogPublisherImpl r9 = r13.this$0
            com.google.firebase.FirebaseApp r9 = r9.firebaseApp
            android.content.Context r9 = r9.getApplicationContext()
            java.util.List r7 = r7.getAppProcessDetails(r9)
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r9 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.INSTANCE
            r13.L$0 = r14
            r13.L$1 = r1
            r13.L$2 = r4
            r13.L$3 = r5
            r13.L$4 = r6
            r13.L$5 = r8
            r13.L$6 = r7
            r13.label = r3
            java.lang.Object r3 = r9.getRegisteredSubscribers$com_google_firebase_firebase_sessions(r13)
            if (r3 != r0) goto L_0x00ca
            return r0
        L_0x00ca:
            r10 = r8
            r8 = r14
            r14 = r3
            r3 = r10
            r11 = r7
            r7 = r1
            r1 = r11
            r12 = r6
            r6 = r4
            r4 = r12
        L_0x00d4:
            java.util.Map r14 = (java.util.Map) r14
            com.google.firebase.sessions.SessionFirelogPublisherImpl r9 = r13.this$0
            r13.L$0 = r8
            r13.L$1 = r7
            r13.L$2 = r6
            r13.L$3 = r5
            r13.L$4 = r4
            r13.L$5 = r3
            r13.L$6 = r1
            r13.L$7 = r14
            r13.label = r2
            java.lang.Object r2 = r9.getFirebaseInstallationId(r13)
            if (r2 != r0) goto L_0x00f1
            return r0
        L_0x00f1:
            r0 = r7
            r10 = r6
            r6 = r14
            r14 = r2
            r2 = r5
            r5 = r1
            r1 = r10
            r11 = r4
            r4 = r3
            r3 = r11
        L_0x00fb:
            r7 = r14
            java.lang.String r7 = (java.lang.String) r7
            com.google.firebase.sessions.SessionEvent r14 = r0.buildSession(r1, r2, r3, r4, r5, r6, r7)
            r8.attemptLoggingSessionEvent(r14)
        L_0x0105:
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
