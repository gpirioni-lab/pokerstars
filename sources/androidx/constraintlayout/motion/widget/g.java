package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class g {

    /* renamed from: b  reason: collision with root package name */
    static HashMap<String, Constructor<? extends d>> f3314b;

    /* renamed from: a  reason: collision with root package name */
    private HashMap<Integer, ArrayList<d>> f3315a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends d>> hashMap = new HashMap<>();
        f3314b = hashMap;
        try {
            hashMap.put("KeyAttribute", e.class.getConstructor(new Class[0]));
            f3314b.put("KeyPosition", h.class.getConstructor(new Class[0]));
            f3314b.put("KeyCycle", f.class.getConstructor(new Class[0]));
            f3314b.put("KeyTimeCycle", j.class.getConstructor(new Class[0]));
            f3314b.put("KeyTrigger", k.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e10) {
            Log.e("KeyFrames", "unable to load", e10);
        }
    }

    public g() {
    }

    public void a(m mVar) {
        ArrayList arrayList = this.f3315a.get(-1);
        if (arrayList != null) {
            mVar.a(arrayList);
        }
    }

    public void b(d dVar) {
        if (!this.f3315a.containsKey(Integer.valueOf(dVar.f3271b))) {
            this.f3315a.put(Integer.valueOf(dVar.f3271b), new ArrayList());
        }
        ArrayList arrayList = this.f3315a.get(Integer.valueOf(dVar.f3271b));
        if (arrayList != null) {
            arrayList.add(dVar);
        }
    }

    public ArrayList<d> c(int i10) {
        return this.f3315a.get(Integer.valueOf(i10));
    }

    public g(Context context, XmlPullParser xmlPullParser) {
        HashMap<String, a> hashMap;
        HashMap<String, a> hashMap2;
        d dVar;
        Exception e10;
        d dVar2 = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f3314b.containsKey(name)) {
                        try {
                            Constructor constructor = f3314b.get(name);
                            if (constructor != null) {
                                dVar = (d) constructor.newInstance(new Object[0]);
                                try {
                                    dVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    b(dVar);
                                } catch (Exception e11) {
                                    e10 = e11;
                                }
                                dVar2 = dVar;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception e12) {
                            Exception exc = e12;
                            dVar = dVar2;
                            e10 = exc;
                            Log.e("KeyFrames", "unable to create ", e10);
                            dVar2 = dVar;
                            eventType = xmlPullParser.next();
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (!(dVar2 == null || (hashMap2 = dVar2.f3274e) == null)) {
                            a.h(context, xmlPullParser, hashMap2);
                        }
                    } else if (!(!name.equalsIgnoreCase("CustomMethod") || dVar2 == null || (hashMap = dVar2.f3274e) == null)) {
                        a.h(context, xmlPullParser, hashMap);
                    }
                } else if (eventType == 3) {
                    if ("KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }
}
