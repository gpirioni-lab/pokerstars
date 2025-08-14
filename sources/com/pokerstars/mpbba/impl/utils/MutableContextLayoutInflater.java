package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.g;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import java.lang.reflect.Constructor;

public class MutableContextLayoutInflater extends LayoutInflater {
    public MutableContextLayoutInflater(Context context) {
        super(context);
    }

    public static LayoutInflater createMutableContextLayoutInflater(MutableContextWrapper mutableContextWrapper) {
        MutableContextLayoutInflater mutableContextLayoutInflater = new MutableContextLayoutInflater(mutableContextWrapper);
        g.a(mutableContextLayoutInflater, new NavigatorMutableContextLayoutInflaterFactory2(mutableContextWrapper));
        return mutableContextLayoutInflater;
    }

    public LayoutInflater cloneInContext(Context context) {
        return new MutableContextLayoutInflater(context);
    }

    public static class NavigatorMutableContextLayoutInflaterFactory2 implements LayoutInflater.Factory2 {
        private static final Class<?>[] constructorSignature = {Context.class, AttributeSet.class};
        final MutableContextWrapper mutableContextWrapper;

        public NavigatorMutableContextLayoutInflaterFactory2(MutableContextWrapper mutableContextWrapper2) {
            this.mutableContextWrapper = mutableContextWrapper2;
        }

        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            try {
                Constructor<? extends U> constructor = this.mutableContextWrapper.getClassLoader().loadClass(str).asSubclass(View.class).getConstructor(constructorSignature);
                constructor.setAccessible(true);
                return (View) constructor.newInstance(new Object[]{this.mutableContextWrapper, attributeSet});
            } catch (Throwable unused) {
                NavigatorImpl.log("MutableContextLayoutInflater - Could not create view " + str);
                return null;
            }
        }

        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return onCreateView(str, context, attributeSet);
        }
    }
}
