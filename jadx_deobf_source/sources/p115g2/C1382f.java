package p115g2;

import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import p021F0.ComponentCallbacks2C0168c;
import p033I1.RunnableC0295h;
import p033I1.RunnableC0300m;
import p046M0.AbstractC0511a;
import p047M1.RunnableC0514b;
import p081W0.C0805i;
import p098b2.InterfaceC1026c;
import p137m1.C1825g;
import p137m1.C1826h;
import p183z1.C2186g;

/* JADX INFO: renamed from: g2.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1382f implements InterfaceC1026c {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3636f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1379c f3637g;

    public /* synthetic */ C1382f(C1379c c1379c, int i3) {
        this.f3636f = i3;
        this.f3637g = c1379c;
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public final void mo152b(Object obj, C2186g c2186g) {
        switch (this.f3636f) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                final String str = (String) arrayList2.get(0);
                final Boolean bool = (Boolean) arrayList2.get(1);
                C1383g c1383g = new C1383g(arrayList, c2186g, 0);
                this.f3637g.getClass();
                final C0805i c0805i = new C0805i();
                final int i3 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0805i c0805i2 = c0805i;
                        Boolean bool2 = bool;
                        String str2 = str;
                        switch (i3) {
                            case 0:
                                HashMap map = C1379c.f3628h;
                                try {
                                    C1825g.m3739e(str2).m3747k(bool2);
                                    c0805i2.m1495b(null);
                                } catch (Exception e) {
                                    c0805i2.m1494a(e);
                                    return;
                                }
                                break;
                            default:
                                HashMap map2 = C1379c.f3628h;
                                try {
                                    C1825g c1825gM3739e = C1825g.m3739e(str2);
                                    boolean zBooleanValue = bool2.booleanValue();
                                    c1825gM3739e.m3742a();
                                    if (c1825gM3739e.f5096e.compareAndSet(!zBooleanValue, zBooleanValue)) {
                                        boolean z3 = ComponentCallbacks2C0168c.f277j.f278f.get();
                                        if (zBooleanValue && z3) {
                                            c1825gM3739e.m3746j(true);
                                        } else if (!zBooleanValue && z3) {
                                            c1825gM3739e.m3746j(false);
                                        }
                                    }
                                    c0805i2.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i2.m1494a(e3);
                                }
                                break;
                        }
                    }
                });
                C1379c.m3048e(c0805i, c1383g);
                break;
            case 1:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj;
                final String str2 = (String) arrayList4.get(0);
                final Boolean bool2 = (Boolean) arrayList4.get(1);
                C1383g c1383g2 = new C1383g(arrayList3, c2186g, 1);
                this.f3637g.getClass();
                final C0805i c0805i2 = new C0805i();
                final int i4 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0805i c0805i22 = c0805i2;
                        Boolean bool22 = bool2;
                        String str22 = str2;
                        switch (i4) {
                            case 0:
                                HashMap map = C1379c.f3628h;
                                try {
                                    C1825g.m3739e(str22).m3747k(bool22);
                                    c0805i22.m1495b(null);
                                } catch (Exception e) {
                                    c0805i22.m1494a(e);
                                    return;
                                }
                                break;
                            default:
                                HashMap map2 = C1379c.f3628h;
                                try {
                                    C1825g c1825gM3739e = C1825g.m3739e(str22);
                                    boolean zBooleanValue = bool22.booleanValue();
                                    c1825gM3739e.m3742a();
                                    if (c1825gM3739e.f5096e.compareAndSet(!zBooleanValue, zBooleanValue)) {
                                        boolean z3 = ComponentCallbacks2C0168c.f277j.f278f.get();
                                        if (zBooleanValue && z3) {
                                            c1825gM3739e.m3746j(true);
                                        } else if (!zBooleanValue && z3) {
                                            c1825gM3739e.m3746j(false);
                                        }
                                    }
                                    c0805i22.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i22.m1494a(e3);
                                }
                                break;
                        }
                    }
                });
                C1379c.m3048e(c0805i2, c1383g2);
                break;
            case 2:
                ArrayList arrayList5 = new ArrayList();
                String str3 = (String) ((ArrayList) obj).get(0);
                C1383g c1383g3 = new C1383g(arrayList5, c2186g, 2);
                this.f3637g.getClass();
                C0805i c0805i3 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0300m(str3, 4, c0805i3));
                C1379c.m3048e(c0805i3, c1383g3);
                break;
            case 3:
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = (ArrayList) obj;
                String str4 = (String) arrayList7.get(0);
                C1387k c1387k = (C1387k) arrayList7.get(1);
                C1383g c1383g4 = new C1383g(arrayList6, c2186g, 3);
                C1379c c1379c = this.f3637g;
                c1379c.getClass();
                C0805i c0805i4 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0514b(c1379c, c1387k, str4, c0805i4));
                C1379c.m3048e(c0805i4, c1383g4);
                break;
            case 4:
                C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 4);
                final C1379c c1379c2 = this.f3637g;
                c1379c2.getClass();
                final C0805i c0805i5 = new C0805i();
                final int i5 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<C1825g> arrayList8;
                        int i6 = 1;
                        switch (i5) {
                            case 0:
                                C0805i c0805i6 = c0805i5;
                                HashMap map = C1379c.f3628h;
                                C1379c c1379c3 = c1379c2;
                                c1379c3.getClass();
                                try {
                                    C1826h c1826hM3748a = C1826h.m3748a(c1379c3.f3629f);
                                    if (c1826hM3748a == null) {
                                        c0805i6.m1494a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        c0805i6.m1495b(C1379c.m3047c(c1826hM3748a));
                                    }
                                    return;
                                } catch (Exception e) {
                                    c0805i6.m1494a(e);
                                    return;
                                }
                            default:
                                C1379c c1379c4 = c1379c2;
                                C0805i c0805i7 = c0805i5;
                                HashMap map2 = C1379c.f3628h;
                                c1379c4.getClass();
                                try {
                                    if (c1379c4.f3630g) {
                                        AbstractC0511a.m1024b(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        c1379c4.f3630g = true;
                                    }
                                    synchronized (C1825g.f5090k) {
                                        arrayList8 = new ArrayList(C1825g.f5091l.values());
                                        break;
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    for (C1825g c1825g : arrayList8) {
                                        C0805i c0805i8 = new C0805i();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0295h(c1379c4, c1825g, c0805i8, i6));
                                        arrayList9.add((C1388l) AbstractC0511a.m1024b(c0805i8.f1990a));
                                    }
                                    c0805i7.m1495b(arrayList9);
                                    return;
                                } catch (Exception e3) {
                                    c0805i7.m1494a(e3);
                                    return;
                                }
                        }
                    }
                });
                C1379c.m3048e(c0805i5, c1383g5);
                break;
            default:
                C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 5);
                final C1379c c1379c3 = this.f3637g;
                c1379c3.getClass();
                final C0805i c0805i6 = new C0805i();
                final int i6 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<C1825g> arrayList8;
                        int i62 = 1;
                        switch (i6) {
                            case 0:
                                C0805i c0805i62 = c0805i6;
                                HashMap map = C1379c.f3628h;
                                C1379c c1379c32 = c1379c3;
                                c1379c32.getClass();
                                try {
                                    C1826h c1826hM3748a = C1826h.m3748a(c1379c32.f3629f);
                                    if (c1826hM3748a == null) {
                                        c0805i62.m1494a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        c0805i62.m1495b(C1379c.m3047c(c1826hM3748a));
                                    }
                                    return;
                                } catch (Exception e) {
                                    c0805i62.m1494a(e);
                                    return;
                                }
                            default:
                                C1379c c1379c4 = c1379c3;
                                C0805i c0805i7 = c0805i6;
                                HashMap map2 = C1379c.f3628h;
                                c1379c4.getClass();
                                try {
                                    if (c1379c4.f3630g) {
                                        AbstractC0511a.m1024b(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        c1379c4.f3630g = true;
                                    }
                                    synchronized (C1825g.f5090k) {
                                        arrayList8 = new ArrayList(C1825g.f5091l.values());
                                        break;
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    for (C1825g c1825g : arrayList8) {
                                        C0805i c0805i8 = new C0805i();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0295h(c1379c4, c1825g, c0805i8, i62));
                                        arrayList9.add((C1388l) AbstractC0511a.m1024b(c0805i8.f1990a));
                                    }
                                    c0805i7.m1495b(arrayList9);
                                    return;
                                } catch (Exception e3) {
                                    c0805i7.m1494a(e3);
                                    return;
                                }
                        }
                    }
                });
                C1379c.m3048e(c0805i6, c1383g6);
                break;
        }
    }
}
