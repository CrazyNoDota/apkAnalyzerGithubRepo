package p125j0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import p000A.InterfaceC0000a;
import p003A2.AbstractC0011i;
import p009C0.C0098d;
import p095b.AbstractActivityC1001l;
import p096b0.C1022o;
import p113g0.C1372j;
import p125j0.AbstractC1551h;
import p125j0.C1549f;
import p125j0.C1552i;
import p154q2.C1996l;
import p158s.InterfaceC2056h;

/* JADX INFO: renamed from: j0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1552i {

    /* JADX INFO: renamed from: a */
    public final SidecarInterface f4409a;

    /* JADX INFO: renamed from: b */
    public final C1549f f4410b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f4411c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f4412d;

    /* JADX INFO: renamed from: e */
    public C0098d f4413e;

    public C1552i(Context context) {
        AbstractC0011i.m26e(context, "context");
        SidecarInterface sidecarInterfaceM3314b = AbstractC1551h.m3314b(context);
        C1549f c1549f = new C1549f();
        this.f4409a = sidecarInterfaceM3314b;
        this.f4410b = c1549f;
        this.f4411c = new LinkedHashMap();
        this.f4412d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: d */
    public final SidecarInterface m3319d() {
        return this.f4409a;
    }

    /* JADX INFO: renamed from: e */
    public final C1372j m3320e(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        IBinder iBinderM3313a = AbstractC1551h.m3313a(activity);
        if (iBinderM3313a == null) {
            return new C1372j(C1996l.f5533f);
        }
        SidecarInterface sidecarInterface = this.f4409a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderM3313a) : null;
        SidecarInterface sidecarInterface2 = this.f4409a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f4410b.m3310e(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m3321f(Activity activity) {
        SidecarInterface sidecarInterface;
        IBinder iBinderM3313a = AbstractC1551h.m3313a(activity);
        if (iBinderM3313a == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f4409a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderM3313a);
        }
        LinkedHashMap linkedHashMap = this.f4412d;
        InterfaceC0000a interfaceC0000a = (InterfaceC0000a) linkedHashMap.get(activity);
        if (interfaceC0000a != null) {
            if (activity instanceof InterfaceC2056h) {
                ((AbstractActivityC1001l) ((InterfaceC2056h) activity)).m2192j(interfaceC0000a);
            }
            linkedHashMap.remove(activity);
        }
        C0098d c0098d = this.f4413e;
        if (c0098d != null) {
            c0098d.m435l(activity);
        }
        LinkedHashMap linkedHashMap2 = this.f4411c;
        boolean z3 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinderM3313a);
        if (!z3 || (sidecarInterface = this.f4409a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [j0.g, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public final void m3322g(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f4411c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f4409a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f4409a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C0098d c0098d = this.f4413e;
        if (c0098d != null) {
            c0098d.m419K(activity, m3320e(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f4412d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof InterfaceC2056h)) {
            ?? r02 = new InterfaceC0000a() { // from class: j0.g
                @Override // p000A.InterfaceC0000a
                public final void accept(Object obj) {
                    C1552i c1552i = this.f4407a;
                    AbstractC0011i.m26e(c1552i, "this$0");
                    Activity activity2 = activity;
                    AbstractC0011i.m26e(activity2, "$activity");
                    C0098d c0098d2 = c1552i.f4413e;
                    if (c0098d2 != null) {
                        c0098d2.m419K(activity2, c1552i.m3320e(activity2));
                    }
                }
            };
            linkedHashMap2.put(activity, r02);
            ((AbstractActivityC1001l) ((InterfaceC2056h) activity)).m2189g(r02);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3323h(C1022o c1022o) {
        this.f4413e = new C0098d(c1022o);
        SidecarInterface sidecarInterface = this.f4409a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f4410b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    SidecarInterface sidecarInterfaceM3319d;
                    AbstractC0011i.m26e(sidecarDeviceState, "newDeviceState");
                    Collection<Activity> collectionValues = this.f2828a.f4411c.values();
                    C1552i c1552i = this.f2828a;
                    for (Activity activity : collectionValues) {
                        IBinder iBinderM3313a = AbstractC1551h.m3313a(activity);
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        if (iBinderM3313a != null && (sidecarInterfaceM3319d = c1552i.m3319d()) != null) {
                            windowLayoutInfo = sidecarInterfaceM3319d.getWindowLayoutInfo(iBinderM3313a);
                        }
                        C0098d c0098d = c1552i.f4413e;
                        if (c0098d != null) {
                            c0098d.m419K(activity, c1552i.f4410b.m3310e(windowLayoutInfo, sidecarDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
                    SidecarDeviceState sidecarDeviceState;
                    AbstractC0011i.m26e(iBinder, "windowToken");
                    AbstractC0011i.m26e(sidecarWindowLayoutInfo, "newLayout");
                    Activity activity = (Activity) this.f2828a.f4411c.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    C1549f c1549f = this.f2828a.f4410b;
                    SidecarInterface sidecarInterfaceM3319d = this.f2828a.m3319d();
                    if (sidecarInterfaceM3319d == null || (sidecarDeviceState = sidecarInterfaceM3319d.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    C1372j c1372jM3310e = c1549f.m3310e(sidecarWindowLayoutInfo, sidecarDeviceState);
                    C0098d c0098d = this.f2828a.f4413e;
                    if (c0098d != null) {
                        c0098d.m419K(activity, c1372jM3310e);
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3324i() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f4409a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!AbstractC0011i.m22a(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f4409a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f4409a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f4409a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!AbstractC0011i.m22a(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f4409a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!AbstractC0011i.m22a(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f4409a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!AbstractC0011i.m22a(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            AbstractC0011i.m25d(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                AbstractC0011i.m24c(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (AbstractC0011i.m22a(arrayList, (List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
