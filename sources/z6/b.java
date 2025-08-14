package z6;

import android.content.Context;
import android.content.Intent;
import p2.a;
import sa.r0;
import sa.z;

public class b {
    public static void a(Context context, gb.b bVar) {
        Intent intent = new Intent("LP_ON_AGENT_AVATAR_TAPPED_INTENT_ACTION");
        intent.putExtra("LP_AGENT_DATA_INTENT_PARCELABLE_EXTRA", bVar);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void b(Context context, gb.b bVar) {
        Intent intent = new Intent("LP_ON_AGENT_DETAILS_CHANGED_INTENT_ACTION");
        intent.putExtra("LP_AGENT_DATA_INTENT_PARCELABLE_EXTRA", bVar);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void c(Context context, boolean z10) {
        Intent intent = new Intent("LP_ON_AGENT_TYPING_INTENT_ACTION");
        intent.putExtra("LP_AGENT_IS_TYPING_INTENT_BOOLEAN_EXTRA", z10);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void d(Context context, boolean z10) {
        Intent intent = new Intent("LP_ON_CONNECTION_CHANGED_INTENT_ACTION");
        intent.putExtra("LP_IS_CONNECTED_INTENT_BOOLEAN_EXTRA", z10);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void e(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CONVERSATION_FRAGMENT_CLOSED_INTENT_ACTION"));
    }

    public static void f(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CONVERSATION_MARKED_AS_NORMAL_INTENT_ACTION"));
    }

    public static void g(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CONVERSATION_MARKED_AS_URGENT_INTENT_ACTION"));
    }

    public static void h(Context context, g7.a aVar) {
        Intent intent = new Intent("LP_ON_CONVERSATION_RESOLVED_INTENT_ACTION");
        intent.putExtra("LP_CONVERSATION_DATA_INTENT_PARCELABLE_EXTRA", aVar);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void i(Context context, g7.a aVar) {
        Intent intent = new Intent("LP_ON_CONVERSATION_STARTED_INTENT_ACTION");
        intent.putExtra("LP_CONVERSATION_DATA_INTENT_PARCELABLE_EXTRA", aVar);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void j(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CSAT_DISMISSED_INTENT_ACTION"));
    }

    public static void k(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CSAT_LAUNCHED_INTENT_ACTION"));
    }

    public static void l(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_CSAT_SKIPPED_INTENT_ACTION"));
    }

    public static void m(Context context, String str, Integer num) {
        Intent intent = new Intent("LP_ON_CSAT_SUBMITTED_INTENT_ACTION");
        intent.putExtra("LP_CONVERSATION_ID_INTENT_STRING_EXTRA", str);
        intent.putExtra("LP_CSAT_STAR_RATING_INTENT_INT_EXTRA", num);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void n(Context context, z zVar, String str) {
        Intent intent = new Intent("LP_ON_ERROR_TYPE_INTENT_ACTION");
        intent.putExtra("LP_ON_ERROR_MESSAGE_INTENT_STRING_EXTRA", str);
        intent.putExtra("LP_ON_ERROR_INTENT_INT_EXTRA", zVar.ordinal());
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void o(Context context, r0 r0Var, String str) {
        Intent intent = new Intent("LP_ON_ERROR_INTENT_ACTION");
        intent.putExtra("LP_ON_ERROR_MESSAGE_INTENT_STRING_EXTRA", str);
        intent.putExtra("LP_ON_ERROR_TASK_TYPE_INTENT_INT_EXTRA", r0Var.ordinal());
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void p(Context context, boolean z10) {
        Intent intent = new Intent("LP_ON_OFFLINE_HOURS_CHANGES_INTENT_ACTION");
        intent.putExtra("LP_IS_OFFLINE_HOURS_ON_INTENT_BOOLEAN_EXTRA", z10);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void q(Context context, String str) {
        Intent intent = new Intent("LP_ON_STRUCTURED_CONTENT_LINK_CLICKED");
        intent.putExtra("LP_LINK_URI_EXTRA", str);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void r(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_TOKEN_EXPIRED_INTENT_ACTION"));
    }

    public static void s(Context context, g7.b bVar) {
        Intent intent = new Intent("LP_ON_USER_ACTION_ON_PREVENTED_PERMISSION");
        intent.putExtra("LP_PERMISSION_TYPE_EXTRA", bVar.ordinal());
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void t(Context context, g7.b bVar, boolean z10) {
        Intent intent = new Intent("LP_ON_USER_DENIED_PERMISSION");
        intent.putExtra("LP_PERMISSION_TYPE_EXTRA", bVar.ordinal());
        intent.putExtra("LP_PERMISSION_DO_NOT_SHOW_AGAIN_EXTRA", z10);
        a.b(context.getApplicationContext()).d(intent);
    }

    public static void u(Context context) {
        a.b(context.getApplicationContext()).d(new Intent("LP_ON_UNAUTHENTICATED_USER_EXPIRED_INTENT_ACTION"));
    }
}
