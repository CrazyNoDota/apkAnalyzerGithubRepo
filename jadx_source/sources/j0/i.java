package j0;

import A2.i;
import C0.d;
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
import b.AbstractActivityC0175l;
import b0.o;
import g0.C0329j;
import j0.f;
import j0.h;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SidecarInterface f4212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f4214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4215d;
    public C0.d e;

    public i(Context context) {
        A2.i.e(context, "context");
        SidecarInterface sidecarInterfaceB = h.b(context);
        f fVar = new f();
        this.f4212a = sidecarInterfaceB;
        this.f4213b = fVar;
        this.f4214c = new LinkedHashMap();
        this.f4215d = new LinkedHashMap();
    }

    public final SidecarInterface d() {
        return this.f4212a;
    }

    public final C0329j e(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        IBinder iBinderA = h.a(activity);
        if (iBinderA == null) {
            return new C0329j(l.f5286f);
        }
        SidecarInterface sidecarInterface = this.f4212a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderA) : null;
        SidecarInterface sidecarInterface2 = this.f4212a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f4213b.e(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Activity activity) {
        SidecarInterface sidecarInterface;
        IBinder iBinderA = h.a(activity);
        if (iBinderA == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f4212a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderA);
        }
        LinkedHashMap linkedHashMap = this.f4215d;
        A.a aVar = (A.a) linkedHashMap.get(activity);
        if (aVar != null) {
            if (activity instanceof s.h) {
                ((AbstractActivityC0175l) ((s.h) activity)).j(aVar);
            }
            linkedHashMap.remove(activity);
        }
        C0.d dVar = this.e;
        if (dVar != null) {
            dVar.l(activity);
        }
        LinkedHashMap linkedHashMap2 = this.f4214c;
        boolean z3 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinderA);
        if (!z3 || (sidecarInterface = this.f4212a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [j0.g, java.lang.Object] */
    public final void g(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f4214c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f4212a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f4212a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C0.d dVar = this.e;
        if (dVar != null) {
            dVar.K(activity, e(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f4215d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof s.h)) {
            ?? r02 = new A.a() { // from class: j0.g
                @Override // A.a
                public final void accept(Object obj) {
                    i iVar = this.f4210a;
                    A2.i.e(iVar, "this$0");
                    Activity activity2 = activity;
                    A2.i.e(activity2, "$activity");
                    C0.d dVar2 = iVar.e;
                    if (dVar2 != null) {
                        dVar2.K(activity2, iVar.e(activity2));
                    }
                }
            };
            linkedHashMap2.put(activity, r02);
            ((AbstractActivityC0175l) ((s.h) activity)).g(r02);
        }
    }

    public final void h(o oVar) {
        this.e = new C0.d(oVar);
        SidecarInterface sidecarInterface = this.f4212a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f4213b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    SidecarInterface sidecarInterfaceD;
                    i.e(sidecarDeviceState, "newDeviceState");
                    Collection<Activity> collectionValues = this.f2696a.f4214c.values();
                    j0.i iVar = this.f2696a;
                    for (Activity activity : collectionValues) {
                        IBinder iBinderA = h.a(activity);
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        if (iBinderA != null && (sidecarInterfaceD = iVar.d()) != null) {
                            windowLayoutInfo = sidecarInterfaceD.getWindowLayoutInfo(iBinderA);
                        }
                        d dVar = iVar.e;
                        if (dVar != null) {
                            dVar.K(activity, iVar.f4213b.e(windowLayoutInfo, sidecarDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
                    SidecarDeviceState sidecarDeviceState;
                    i.e(iBinder, "windowToken");
                    i.e(sidecarWindowLayoutInfo, "newLayout");
                    Activity activity = (Activity) this.f2696a.f4214c.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    f fVar = this.f2696a.f4213b;
                    SidecarInterface sidecarInterfaceD = this.f2696a.d();
                    if (sidecarInterfaceD == null || (sidecarDeviceState = sidecarInterfaceD.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    C0329j c0329jE = fVar.e(sidecarWindowLayoutInfo, sidecarDeviceState);
                    d dVar = this.f2696a.e;
                    if (dVar != null) {
                        dVar.K(activity, c0329jE);
                    }
                }
            }));
        }
    }

    public final boolean i() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f4212a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!A2.i.a(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f4212a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f4212a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f4212a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!A2.i.a(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f4212a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!A2.i.a(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f4212a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!A2.i.a(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                A2.i.c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            A2.i.d(rect, "displayFeature.rect");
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
                A2.i.c(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (A2.i.a(arrayList, (List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
