package c8;

import android.content.Context;
import android.content.Intent;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n8.f;
import t7.a;
import u7.c;
import y7.y;

public enum a {
    instance;
    
    public static final String ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_ACTION = "ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_ACTION";
    public static final String ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_EXTRA = "ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_EXTRA";
    private static final String TAG = null;
    private Map<String, List<f>> mPushMessages;
    private Map<String, Integer> mUnreadMessagesCounter;

    static {
        TAG = a.class.getSimpleName();
    }

    private void addMessageToList(String str, f fVar) {
        List list = this.mPushMessages.get(str);
        if (list == null) {
            list = new ArrayList();
            this.mPushMessages.put(str, list);
        }
        list.add(fVar);
    }

    private int addToUnreadCounters(String str, f fVar) {
        int i10;
        if (fVar.f() == -1) {
            c.f17176a.a(TAG, "No unread messages badge counter in push messages. using fallback.");
            int i11 = 0;
            if (this.mUnreadMessagesCounter.containsKey(str)) {
                i11 = this.mUnreadMessagesCounter.get(str).intValue();
            }
            i10 = i11 + 1;
        } else {
            c.f17176a.a(TAG, "Got unread messages badge counter in push messages. Using it!");
            i10 = fVar.f();
        }
        this.mUnreadMessagesCounter.put(str, Integer.valueOf(i10));
        c cVar = c.f17176a;
        String str2 = TAG;
        cVar.a(str2, "Unread messages badge counter: " + i10);
        return i10;
    }

    private void sendUpdateIntent(Context context, int i10) {
        Intent intent = new Intent(ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_ACTION);
        intent.putExtra(ACTION_LP_UPDATE_NUM_UNREAD_MESSAGES_EXTRA, i10);
        context.sendBroadcast(intent);
    }

    private void showNotification(Context context, String str, boolean z10, int i10, int i11) {
        String str2;
        List list = this.mPushMessages.get(str);
        if (z10 && list != null && !list.isEmpty()) {
            f fVar = (f) list.get(list.size() - 1);
            String g10 = fVar.g();
            if (i10 > 1) {
                str2 = i10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + context.getString(y.lp_new_messages);
            } else {
                str2 = fVar.i();
            }
            new t7.a(context, g10, str2).c(i11).e();
        }
    }

    public void addMessageAndDisplayNotification(Context context, String str, f fVar, boolean z10, int i10) {
        c cVar = c.f17176a;
        String str2 = TAG;
        cVar.a(str2, "addMessageAndDisplayNotification " + cVar.m(fVar));
        int addMessageToCounter = addMessageToCounter(str, fVar);
        sendUpdateIntent(context, addMessageToCounter);
        cVar.a(str2, "addMessage after formatting: " + cVar.m(fVar));
        showNotification(context, str, z10, addMessageToCounter, i10);
    }

    public int addMessageToCounter(String str, f fVar) {
        addMessageToList(str, fVar);
        return addToUnreadCounters(str, fVar);
    }

    public void clear() {
        c.f17176a.a(TAG, "Clearing all data");
        this.mPushMessages.clear();
        this.mUnreadMessagesCounter.clear();
    }

    public void clearMessagesForBrand(Context context, String str) {
        c cVar = c.f17176a;
        String str2 = TAG;
        cVar.i(str2, "Clearing notification messages for brand " + str);
        this.mPushMessages.remove(str);
        this.mUnreadMessagesCounter.remove(str);
        sendUpdateIntent(context, 0);
        a.C0240a.d(context, str);
    }

    public int getNumUnreadMessages(String str) {
        if (this.mUnreadMessagesCounter.containsKey(str)) {
            return this.mUnreadMessagesCounter.get(str).intValue();
        }
        return 0;
    }
}
