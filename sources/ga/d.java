package ga;

import android.content.Context;
import ja.b;
import ka.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lga/d;", "", "a", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final a f25386a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0016"}, d2 = {"Lga/d$a;", "", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "appointmentListJSON", "Lga/b;", "appointmentSchedulerOperations", "Lka/e;", "a", "Lja/a;", "appointmentSchedulerLog", "", "b", "c", "", "KEY_TYPE", "Ljava/lang/String;", "SCHEDULE_TYPE", "TAG", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(@NotNull Context context, @NotNull JSONObject jSONObject, @NotNull b bVar) throws IllegalArgumentException {
            try {
                String string = jSONObject.getString(SessionDescription.ATTR_TYPE);
                if (string.equals("scheduleSlotList")) {
                    return new e(context, jSONObject, bVar);
                }
                throw new IllegalArgumentException("Invalid JSON Type. Type should be 'scheduleSlotList'. Current type: " + string);
            } catch (Exception e10) {
                b bVar2 = b.f26250b;
                bVar2.c("LPAppointmentList", "Failed to initialize appointment scheduler. " + e10);
                throw new IllegalArgumentException(e10);
            }
        }

        public final void b(@NotNull ja.a aVar) {
            b.f26250b.a(aVar);
        }

        public final void c(@NotNull ja.a aVar) {
            b.f26250b.e(aVar);
        }
    }
}
