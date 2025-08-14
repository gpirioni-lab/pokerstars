package com.pokerstars.mpbba.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class NavigatorScreenNode implements Serializable, NavigatorScreenDescription {
    static final long serialVersionUID = 1;
    private final ArrayList<NavigatorScreenNode> children;
    private int currentChild;
    @Nullable
    private NavigatorScreenNode parent;
    private final ArrayList<NavigatorScreenNode> pushed;
    @Nullable
    private NavigatorUtils.ScreenData screenData;

    public NavigatorScreenNode() {
        this.children = new ArrayList<>();
        this.pushed = new ArrayList<>();
        this.parent = null;
        this.screenData = null;
        this.currentChild = 0;
    }

    private void addPendingScreenChangeRequest(@NonNull Navigator.PresentationChangeType presentationChangeType, @Nullable String str, @Nullable String str2) {
        if (str != null) {
            PlatformApplicationImpl.navigator().addPendingScreenChangeRequest(new Navigator.PresentationChange(presentationChangeType, str, str2));
        }
    }

    private NavigatorScreenNode addToList(ArrayList<NavigatorScreenNode> arrayList, NavigatorUtils.ScreenData screenData2) {
        NavigatorScreenNode navigatorScreenNode = new NavigatorScreenNode(this, screenData2);
        arrayList.add(navigatorScreenNode);
        addPendingScreenChangeRequest(Navigator.PresentationChangeType.PRESENT, screenData2.getTag(), navigatorScreenNode.getScreenName());
        return navigatorScreenNode;
    }

    private void clearList(ArrayList<NavigatorScreenNode> arrayList) {
        Iterator<NavigatorScreenNode> it = arrayList.iterator();
        while (it.hasNext()) {
            NavigatorScreenNode next = it.next();
            next.clearAllNodes();
            addPendingScreenChangeRequest(Navigator.PresentationChangeType.DISMISS, next.getScreenDataTag(), next.getScreenName());
        }
        arrayList.clear();
    }

    private boolean dataIsDismissWithSameTag(NavigatorUtils.ScreenData screenData2) {
        String tag;
        if (screenData2 == null || this.screenData == null || screenData2.getType() != ScreenType.DISMISS || (tag = screenData2.getTag()) == null) {
            return false;
        }
        return tag.equals(this.screenData.getTag());
    }

    @Nullable
    private NavigatorScreenNode findScreenWithDataInList(ArrayList<NavigatorScreenNode> arrayList, NavigatorUtils.ScreenData screenData2) {
        Iterator<NavigatorScreenNode> it = arrayList.iterator();
        while (it.hasNext()) {
            NavigatorScreenNode findScreenWithData = it.next().findScreenWithData(screenData2);
            if (findScreenWithData != null) {
                return findScreenWithData;
            }
        }
        return null;
    }

    @Nullable
    private NavigatorScreenNode findScreenWithTagInList(ArrayList<NavigatorScreenNode> arrayList, String str) {
        Iterator<NavigatorScreenNode> it = arrayList.iterator();
        while (it.hasNext()) {
            NavigatorScreenNode findScreenWithTag = it.next().findScreenWithTag(str);
            if (findScreenWithTag != null) {
                return findScreenWithTag;
            }
        }
        return null;
    }

    private void getListString(StringBuilder sb2, String str, ArrayList<NavigatorScreenNode> arrayList) {
        if (arrayList.size() > 0) {
            sb2.append(str);
            sb2.append("(");
            boolean z10 = true;
            Iterator<NavigatorScreenNode> it = arrayList.iterator();
            while (it.hasNext()) {
                NavigatorScreenNode next = it.next();
                if (!z10) {
                    sb2.append(";");
                }
                z10 = false;
                sb2.append(next.toString());
            }
            sb2.append(")");
        }
    }

    private void logRemove(String str) {
        if (this.parent == null) {
            NavigatorImpl.log("ScreenTreeNodes Removing " + str + " before -  " + toString());
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ScreenTreeNodes Current node - ");
        getScreenDataString(sb2);
        NavigatorImpl.log(sb2.toString());
    }

    private void logRemoveAfter() {
        if (this.parent == null) {
            NavigatorImpl.log("ScreenTreeNodes after - " + toString());
        }
    }

    private boolean removeFromList(ArrayList<NavigatorScreenNode> arrayList, String str) {
        Iterator<NavigatorScreenNode> it = arrayList.iterator();
        while (it.hasNext()) {
            NavigatorScreenNode next = it.next();
            if (next.getScreenDataTag().equals(str)) {
                StringBuilder sb2 = new StringBuilder();
                getScreenDataString(sb2);
                NavigatorImpl.log("ScreenTreeNodes Removing " + next.toString() + " from " + sb2.toString());
                arrayList.remove(next);
                addPendingScreenChangeRequest(Navigator.PresentationChangeType.DISMISS, str, next.getScreenName());
                return true;
            } else if (next.remove(str)) {
                return true;
            }
        }
        return false;
    }

    public NavigatorScreenNode addChild(NavigatorUtils.ScreenData screenData2) {
        return addToList(this.children, screenData2);
    }

    public NavigatorScreenNode addPushed(NavigatorUtils.ScreenData screenData2) {
        return addToList(this.pushed, screenData2);
    }

    public NavigatorScreenNode childAt(int i10) {
        return this.children.get(i10);
    }

    public void clearAllNodes() {
        clearList(this.children);
        clearList(this.pushed);
    }

    public NavigatorScreenNode findPushedScreenWithTag(String str) {
        return findScreenWithTagInList(this.pushed, str);
    }

    public NavigatorScreenNode findScreenWithData(NavigatorUtils.ScreenData screenData2) {
        if (screenData2 != null && (screenData2.equals(this.screenData) || dataIsDismissWithSameTag(screenData2))) {
            return this;
        }
        NavigatorScreenNode findScreenWithDataInList = findScreenWithDataInList(this.pushed, screenData2);
        if (findScreenWithDataInList == null) {
            return findScreenWithDataInList(this.children, screenData2);
        }
        return findScreenWithDataInList;
    }

    @Nullable
    public NavigatorScreenNode findScreenWithTag(@Nullable String str) {
        String screenTag = getScreenTag();
        if (screenTag != null && screenTag.equals(str)) {
            return this;
        }
        NavigatorScreenNode findPushedScreenWithTag = findPushedScreenWithTag(str);
        if (findPushedScreenWithTag == null) {
            return findScreenWithTagInList(this.children, str);
        }
        return findPushedScreenWithTag;
    }

    public boolean getActivityBaseNodes(String str, ArrayList<NavigatorScreenNode> arrayList) {
        boolean z10 = false;
        if (str != null) {
            Iterator<NavigatorScreenNode> it = getChildren().iterator();
            while (it.hasNext()) {
                NavigatorScreenNode next = it.next();
                NavigatorUtils.ScreenData screenData2 = next.getScreenData();
                if (screenData2 != null && str.equals(screenData2.getActivityId())) {
                    arrayList.add(next);
                }
                boolean z11 = !arrayList.isEmpty();
                if (!z11) {
                    z10 = next.getActivityBaseNodes(str, arrayList);
                } else {
                    z10 = z11;
                }
            }
            if (!z10) {
                Iterator<NavigatorScreenNode> it2 = getPushed().iterator();
                while (it2.hasNext()) {
                    NavigatorScreenNode next2 = it2.next();
                    if (!z10) {
                        z10 = next2.getActivityBaseNodes(str, arrayList);
                    }
                }
            }
        }
        return z10;
    }

    @NonNull
    public ArrayList<NavigatorScreenNode> getChildren() {
        return this.children;
    }

    public int getCurrentChild() {
        return this.currentChild;
    }

    public NavigatorScreenNode getPrevNode() {
        NavigatorScreenNode navigatorScreenNode = this.parent;
        if (navigatorScreenNode == null) {
            return null;
        }
        for (int size = navigatorScreenNode.pushed.size() - 1; size > 0; size--) {
            if (this.parent.pushed.get(size) == this) {
                return this.parent.pushed.get(size - 1);
            }
        }
        if (!PlatformApplicationImpl.navigator().isRootNavigatorNode(this.parent)) {
            return this.parent;
        }
        return null;
    }

    public int getPriority() {
        NavigatorUtils.ScreenData screenData2 = getScreenData();
        if (screenData2 != null) {
            return screenData2.getPriority();
        }
        return 0;
    }

    @NonNull
    public ArrayList<NavigatorScreenNode> getPushed() {
        return this.pushed;
    }

    @Nullable
    public NavigatorUtils.ScreenData getScreenData() {
        return this.screenData;
    }

    public void getScreenDataString(StringBuilder sb2) {
        NavigatorUtils.ScreenData screenData2 = this.screenData;
        if (screenData2 != null) {
            sb2.append(screenData2.getActivityId());
            sb2.append("-");
            sb2.append(this.screenData.getType().name());
            sb2.append("-");
            sb2.append(getScreenDataTag());
            String screenName = getScreenName();
            if (screenName != null) {
                sb2.append("-");
                sb2.append(screenName);
                return;
            }
            return;
        }
        sb2.append("Root");
    }

    @Nullable
    public String getScreenDataTag() {
        NavigatorUtils.ScreenData screenData2 = this.screenData;
        if (screenData2 != null) {
            return screenData2.getTag();
        }
        return null;
    }

    @Nullable
    public String getScreenName() {
        NavigatorUtils.ScreenData screenData2 = getScreenData();
        if (screenData2 != null) {
            return screenData2.getScreenName();
        }
        return null;
    }

    @Nullable
    public String getScreenTag() {
        NavigatorUtils.ScreenData screenData2 = this.screenData;
        if (screenData2 != null) {
            return screenData2.getTag();
        }
        return null;
    }

    @NonNull
    public ScreenType getType() {
        NavigatorUtils.ScreenData screenData2 = this.screenData;
        return screenData2 != null ? screenData2.getType() : ScreenType.INVALID;
    }

    public boolean remove(String str) {
        logRemove(str);
        boolean removeFromList = removeFromList(this.pushed, str);
        if (!removeFromList) {
            removeFromList = removeFromList(this.children, str);
        }
        logRemoveAfter();
        return removeFromList;
    }

    public void setCurrentChild(int i10) {
        this.currentChild = i10;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        getScreenDataString(sb2);
        if (this.pushed.size() + this.children.size() > 0) {
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
            if (this.children.size() > 1) {
                sb2.append(" current child ");
                sb2.append(this.currentChild);
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            getListString(sb2, "Pushed", this.pushed);
            getListString(sb2, "Children", this.children);
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        }
        return sb2.toString();
    }

    public boolean treeHasSecondLevelChildElement(NavigatorScreenNode navigatorScreenNode) {
        boolean z10;
        NavigatorScreenNode navigatorScreenNode2 = this;
        boolean z11 = false;
        while (!z11 && navigatorScreenNode2 != navigatorScreenNode) {
            NavigatorScreenNode parent2 = navigatorScreenNode2.getParent();
            if (parent2 == navigatorScreenNode || !parent2.getChildren().contains(navigatorScreenNode2)) {
                z10 = false;
            } else {
                z10 = true;
            }
            boolean z12 = z10;
            navigatorScreenNode2 = parent2;
            z11 = z12;
        }
        return z11;
    }

    @Nullable
    public NavigatorScreenNode getParent() {
        return this.parent;
    }

    private NavigatorScreenNode(@Nullable NavigatorScreenNode navigatorScreenNode, @Nullable NavigatorUtils.ScreenData screenData2) {
        this.children = new ArrayList<>();
        this.pushed = new ArrayList<>();
        this.currentChild = 0;
        this.screenData = screenData2;
        this.parent = navigatorScreenNode;
    }
}
