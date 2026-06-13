package g2;

import I1.RunnableC0033h;
import I1.RunnableC0038m;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: g2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0339f implements b2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0336c f3483g;

    public /* synthetic */ C0339f(C0336c c0336c, int i3) {
        this.f3482f = i3;
        this.f3483g = c0336c;
    }

    @Override // b2.c
    public final void b(Object obj, z1.g gVar) {
        switch (this.f3482f) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                final String str = (String) arrayList2.get(0);
                final Boolean bool = (Boolean) arrayList2.get(1);
                C0340g c0340g = new C0340g(arrayList, gVar, 0);
                this.f3483g.getClass();
                final W0.i iVar = new W0.i();
                final int i3 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W0.i iVar2 = iVar;
                        Boolean bool2 = bool;
                        String str2 = str;
                        switch (i3) {
                            case 0:
                                HashMap map = C0336c.f3474h;
                                try {
                                    m1.g.e(str2).k(bool2);
                                    iVar2.b(null);
                                } catch (Exception e) {
                                    iVar2.a(e);
                                    return;
                                }
                                break;
                            default:
                                HashMap map2 = C0336c.f3474h;
                                try {
                                    m1.g gVarE = m1.g.e(str2);
                                    boolean zBooleanValue = bool2.booleanValue();
                                    gVarE.a();
                                    if (gVarE.e.compareAndSet(!zBooleanValue, zBooleanValue)) {
                                        boolean z3 = F0.c.f258j.f259f.get();
                                        if (zBooleanValue && z3) {
                                            gVarE.j(true);
                                        } else if (!zBooleanValue && z3) {
                                            gVarE.j(false);
                                        }
                                    }
                                    iVar2.b(null);
                                } catch (Exception e3) {
                                    iVar2.a(e3);
                                }
                                break;
                        }
                    }
                });
                C0336c.e(iVar, c0340g);
                break;
            case 1:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj;
                final String str2 = (String) arrayList4.get(0);
                final Boolean bool2 = (Boolean) arrayList4.get(1);
                C0340g c0340g2 = new C0340g(arrayList3, gVar, 1);
                this.f3483g.getClass();
                final W0.i iVar2 = new W0.i();
                final int i4 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W0.i iVar22 = iVar2;
                        Boolean bool22 = bool2;
                        String str22 = str2;
                        switch (i4) {
                            case 0:
                                HashMap map = C0336c.f3474h;
                                try {
                                    m1.g.e(str22).k(bool22);
                                    iVar22.b(null);
                                } catch (Exception e) {
                                    iVar22.a(e);
                                    return;
                                }
                                break;
                            default:
                                HashMap map2 = C0336c.f3474h;
                                try {
                                    m1.g gVarE = m1.g.e(str22);
                                    boolean zBooleanValue = bool22.booleanValue();
                                    gVarE.a();
                                    if (gVarE.e.compareAndSet(!zBooleanValue, zBooleanValue)) {
                                        boolean z3 = F0.c.f258j.f259f.get();
                                        if (zBooleanValue && z3) {
                                            gVarE.j(true);
                                        } else if (!zBooleanValue && z3) {
                                            gVarE.j(false);
                                        }
                                    }
                                    iVar22.b(null);
                                } catch (Exception e3) {
                                    iVar22.a(e3);
                                }
                                break;
                        }
                    }
                });
                C0336c.e(iVar2, c0340g2);
                break;
            case 2:
                ArrayList arrayList5 = new ArrayList();
                String str3 = (String) ((ArrayList) obj).get(0);
                C0340g c0340g3 = new C0340g(arrayList5, gVar, 2);
                this.f3483g.getClass();
                W0.i iVar3 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0038m(str3, 4, iVar3));
                C0336c.e(iVar3, c0340g3);
                break;
            case 3:
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = (ArrayList) obj;
                String str4 = (String) arrayList7.get(0);
                k kVar = (k) arrayList7.get(1);
                C0340g c0340g4 = new C0340g(arrayList6, gVar, 3);
                C0336c c0336c = this.f3483g;
                c0336c.getClass();
                W0.i iVar4 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new M1.b(c0336c, kVar, str4, iVar4));
                C0336c.e(iVar4, c0340g4);
                break;
            case 4:
                C0340g c0340g5 = new C0340g(new ArrayList(), gVar, 4);
                final C0336c c0336c2 = this.f3483g;
                c0336c2.getClass();
                final W0.i iVar5 = new W0.i();
                final int i5 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<m1.g> arrayList8;
                        int i6 = 1;
                        switch (i5) {
                            case 0:
                                W0.i iVar6 = iVar5;
                                HashMap map = C0336c.f3474h;
                                C0336c c0336c3 = c0336c2;
                                c0336c3.getClass();
                                try {
                                    m1.h hVarA = m1.h.a(c0336c3.f3475f);
                                    if (hVarA == null) {
                                        iVar6.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        iVar6.b(C0336c.c(hVarA));
                                    }
                                    return;
                                } catch (Exception e) {
                                    iVar6.a(e);
                                    return;
                                }
                            default:
                                C0336c c0336c4 = c0336c2;
                                W0.i iVar7 = iVar5;
                                HashMap map2 = C0336c.f3474h;
                                c0336c4.getClass();
                                try {
                                    if (c0336c4.f3476g) {
                                        M0.a.b(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        c0336c4.f3476g = true;
                                    }
                                    synchronized (m1.g.f4861k) {
                                        arrayList8 = new ArrayList(m1.g.f4862l.values());
                                        break;
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    for (m1.g gVar2 : arrayList8) {
                                        W0.i iVar8 = new W0.i();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0033h(c0336c4, gVar2, iVar8, i6));
                                        arrayList9.add((l) M0.a.b(iVar8.f1900a));
                                    }
                                    iVar7.b(arrayList9);
                                    return;
                                } catch (Exception e3) {
                                    iVar7.a(e3);
                                    return;
                                }
                        }
                    }
                });
                C0336c.e(iVar5, c0340g5);
                break;
            default:
                C0340g c0340g6 = new C0340g(new ArrayList(), gVar, 5);
                final C0336c c0336c3 = this.f3483g;
                c0336c3.getClass();
                final W0.i iVar6 = new W0.i();
                final int i6 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: g2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<m1.g> arrayList8;
                        int i62 = 1;
                        switch (i6) {
                            case 0:
                                W0.i iVar62 = iVar6;
                                HashMap map = C0336c.f3474h;
                                C0336c c0336c32 = c0336c3;
                                c0336c32.getClass();
                                try {
                                    m1.h hVarA = m1.h.a(c0336c32.f3475f);
                                    if (hVarA == null) {
                                        iVar62.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        iVar62.b(C0336c.c(hVarA));
                                    }
                                    return;
                                } catch (Exception e) {
                                    iVar62.a(e);
                                    return;
                                }
                            default:
                                C0336c c0336c4 = c0336c3;
                                W0.i iVar7 = iVar6;
                                HashMap map2 = C0336c.f3474h;
                                c0336c4.getClass();
                                try {
                                    if (c0336c4.f3476g) {
                                        M0.a.b(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        c0336c4.f3476g = true;
                                    }
                                    synchronized (m1.g.f4861k) {
                                        arrayList8 = new ArrayList(m1.g.f4862l.values());
                                        break;
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    for (m1.g gVar2 : arrayList8) {
                                        W0.i iVar8 = new W0.i();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0033h(c0336c4, gVar2, iVar8, i62));
                                        arrayList9.add((l) M0.a.b(iVar8.f1900a));
                                    }
                                    iVar7.b(arrayList9);
                                    return;
                                } catch (Exception e3) {
                                    iVar7.a(e3);
                                    return;
                                }
                        }
                    }
                });
                C0336c.e(iVar6, c0340g6);
                break;
        }
    }
}
