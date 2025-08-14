package com.pokerstars.mppoker;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpsrv.Translation;
import java.util.ArrayList;
import java.util.List;

public class TheHubFragment extends Fragment {
    private List<HubItem> hubItemsList = new ArrayList();
    private int maxColumn = 1;

    private static final class HubItem {
        String tabName;
        TextView tabView;
        PKRHubWidgetType type;
        WebWidgetView widgetView;

        public HubItem(PKRHubWidgetType pKRHubWidgetType, String str) {
            this.type = pKRHubWidgetType;
            this.tabName = str;
        }
    }

    private static float convertPixelsToDp(float f10, Context context) {
        return f10 / (((float) context.getResources().getDisplayMetrics().densityDpi) / 160.0f);
    }

    private TextView createTabTextView(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        textView.setPadding(5, 5, 5, 5);
        textView.setClickable(true);
        return textView;
    }

    private ViewGroup getTabsContainer(Context context, List<HubItem> list) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(15, 15, 15, 15);
        linearLayout.setWeightSum((float) list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            linearLayout.addView(this.hubItemsList.get(i10).tabView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        return linearLayout;
    }

    private ViewGroup getWidgetsContainer(Context context, List<HubItem> list, int i10) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        for (int i11 = 0; i11 < list.size(); i11++) {
            linearLayout.addView(this.hubItemsList.get(i11).widgetView, new LinearLayout.LayoutParams(0, -1, 1.0f));
            this.hubItemsList.get(i11).widgetView.setVisibility(8);
            if (i11 < i10) {
                toggleWidgetOn(this.hubItemsList.get(i11));
            }
        }
        return linearLayout;
    }

    private void initHubItemsList(Context context, List<HubItem> list) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(16843534, typedValue, true);
        for (HubItem next : list) {
            TextView createTabTextView = createTabTextView(context, next.tabName);
            next.tabView = createTabTextView;
            createTabTextView.setTextColor(-7829368);
            createTabTextView.setBackgroundResource(typedValue.resourceId);
            createTabTextView.setOnClickListener(new c(this, next));
            next.widgetView = new WebWidgetView(context, next.type);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initHubItemsList$0(HubItem hubItem, View view) {
        toggleWidgetOn(hubItem);
    }

    private void toggleWidgetOn(HubItem hubItem) {
        if (this.hubItemsList.size() != this.maxColumn && hubItem.widgetView.getVisibility() != 0) {
            int indexOf = this.hubItemsList.indexOf(hubItem);
            hubItem.tabView.setTextColor(-16777216);
            hubItem.widgetView.setVisibility(0);
            int i10 = indexOf - 1;
            int i11 = indexOf + 1;
            int size = this.hubItemsList.size();
            while (true) {
                if (i11 < size && this.hubItemsList.get(i11).widgetView.getVisibility() == 0) {
                    this.hubItemsList.get(i11).tabView.setTextColor(-7829368);
                    this.hubItemsList.get(i11).widgetView.setVisibility(8);
                    return;
                } else if (i10 < 0 || this.hubItemsList.get(i10).widgetView.getVisibility() != 0) {
                    i10--;
                    i11++;
                } else {
                    this.hubItemsList.get(i10).tabView.setTextColor(-7829368);
                    this.hubItemsList.get(i10).widgetView.setVisibility(8);
                    return;
                }
            }
        }
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Point point = new Point();
        if (getActivity() != null) {
            getActivity().getWindowManager().getDefaultDisplay().getSize(point);
        }
        this.maxColumn = Math.max(1, ((int) convertPixelsToDp((float) point.x, getContext())) / 400);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(-1);
        this.hubItemsList.add(new HubItem(PKRHubWidgetType.PKRHWT_Feed, Translation.translate("TXTMOB_Feed")));
        this.hubItemsList.add(new HubItem(PKRHubWidgetType.PKRHWT_Twitch, Translation.translate("TXTCLI_The_Rail")));
        this.maxColumn = Math.min(this.maxColumn, this.hubItemsList.size());
        initHubItemsList(getContext(), this.hubItemsList);
        linearLayout.addView(getTabsContainer(getContext(), this.hubItemsList), new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(getWidgetsContainer(getContext(), this.hubItemsList, this.maxColumn), new LinearLayout.LayoutParams(-1, -1));
        return linearLayout;
    }

    public void onDestroyView() {
        for (HubItem next : this.hubItemsList) {
            next.tabView = null;
            next.widgetView = null;
        }
        this.hubItemsList.clear();
        this.hubItemsList = null;
        super.onDestroyView();
    }

    public void onStart() {
        for (HubItem hubItem : this.hubItemsList) {
            hubItem.widgetView.startSession();
        }
        super.onStart();
    }
}
