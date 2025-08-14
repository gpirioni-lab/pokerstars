package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j2.c;
import k2.d;

class a0 implements LayoutInflater.Factory2 {

    /* renamed from: a  reason: collision with root package name */
    final FragmentManager f5640a;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p0 f5641a;

        a(p0 p0Var) {
            this.f5641a = p0Var;
        }

        public void onViewAttachedToWindow(View view) {
            Fragment k10 = this.f5641a.k();
            this.f5641a.m();
            SpecialEffectsController.r((ViewGroup) k10.mView.getParent(), a0.this.f5640a).n();
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    a0(FragmentManager fragmentManager) {
        this.f5640a = fragmentManager;
    }

    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        p0 p0Var;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f5640a);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue((String) null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f11746a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(c.f11747b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(c.f11748c, -1);
        String string = obtainStyledAttributes.getString(c.f11749d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !w.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        if (resourceId != -1) {
            fragment = this.f5640a.m0(resourceId);
        }
        if (fragment == null && string != null) {
            fragment = this.f5640a.n0(string);
        }
        if (fragment == null && id2 != -1) {
            fragment = this.f5640a.m0(id2);
        }
        if (fragment == null) {
            fragment = this.f5640a.z0().a(context.getClassLoader(), attributeValue);
            fragment.mFromLayout = true;
            fragment.mFragmentId = resourceId != 0 ? resourceId : id2;
            fragment.mContainerId = id2;
            fragment.mTag = string;
            fragment.mInLayout = true;
            FragmentManager fragmentManager = this.f5640a;
            fragment.mFragmentManager = fragmentManager;
            fragment.mHost = fragmentManager.B0();
            fragment.onInflate(this.f5640a.B0().f(), attributeSet, fragment.mSavedFragmentState);
            p0Var = this.f5640a.j(fragment);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else if (!fragment.mInLayout) {
            fragment.mInLayout = true;
            FragmentManager fragmentManager2 = this.f5640a;
            fragment.mFragmentManager = fragmentManager2;
            fragment.mHost = fragmentManager2.B0();
            fragment.onInflate(this.f5640a.B0().f(), attributeSet, fragment.mSavedFragmentState);
            p0Var = this.f5640a.z(fragment);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        d.i(fragment, viewGroup);
        fragment.mContainer = viewGroup;
        p0Var.m();
        p0Var.j();
        View view2 = fragment.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragment.mView.getTag() == null) {
                fragment.mView.setTag(string);
            }
            fragment.mView.addOnAttachStateChangeListener(new a(p0Var));
            return fragment.mView;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }
}
