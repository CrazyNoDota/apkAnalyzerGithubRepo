package b;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p2.C0638h;
import q2.AbstractC0645d;
import q2.AbstractC0651j;
import q2.C0643b;

/* JADX INFO: renamed from: b.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0176m extends A2.j implements z2.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ F0.m f2739h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0176m(F0.m mVar, int i3) {
        super(1);
        this.f2738g = i3;
        this.f2739h = mVar;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        switch (this.f2738g) {
            case 0:
                A2.i.e((C0165b) obj, "backEvent");
                F0.m mVar = this.f2739h;
                C0643b c0643b = (C0643b) mVar.f297c;
                c0643b.getClass();
                ListIterator listIterator = c0643b.listIterator(c0643b.f5284h);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((O.h) objPrevious).f1312a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                O.h hVar = (O.h) objPrevious;
                mVar.f298d = hVar;
                if (hVar == null) {
                    return C0638h.f5170a;
                }
                boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                O.k kVar = hVar.f1313b;
                if (zIsLoggable) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + kVar);
                }
                kVar.getClass();
                HashSet<O.b> hashSet = new HashSet();
                z1.g gVar = kVar.f1315b;
                gVar.getClass();
                ArrayList arrayList = new ArrayList();
                for (O.l lVar : ((HashMap) gVar.f5613h).values()) {
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((O.l) it.next()).getClass();
                    throw null;
                }
                for (O.b bVar : hashSet) {
                    bVar.getClass();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
                    }
                    boolean zIsAttachedToWindow = bVar.f1287a.isAttachedToWindow();
                    synchronized (bVar.f1288b) {
                        try {
                            Iterator it2 = bVar.f1288b.iterator();
                            while (it2.hasNext()) {
                                ((O.p) it2.next()).getClass();
                                break;
                            }
                            bVar.a(bVar.f1288b);
                            for (O.p pVar : AbstractC0645d.T(bVar.f1289c)) {
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + bVar.f1287a + " is not attached to window. ") + "Cancelling running operation " + pVar);
                                }
                                pVar.a(bVar.f1287a);
                            }
                            for (O.p pVar2 : AbstractC0645d.T(bVar.f1288b)) {
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + bVar.f1287a + " is not attached to window. ") + "Cancelling pending operation " + pVar2);
                                }
                                pVar2.a(bVar.f1287a);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            default:
                C0165b c0165b = (C0165b) obj;
                A2.i.e(c0165b, "backEvent");
                F0.m mVar2 = this.f2739h;
                O.h hVar2 = (O.h) mVar2.f298d;
                if (hVar2 == null) {
                    C0643b c0643b2 = (C0643b) mVar2.f297c;
                    c0643b2.getClass();
                    ListIterator listIterator2 = c0643b2.listIterator(c0643b2.f5284h);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious2 = listIterator2.previous();
                            if (((O.h) objPrevious2).f1312a) {
                            }
                        } else {
                            objPrevious2 = null;
                        }
                    }
                    hVar2 = (O.h) objPrevious2;
                }
                if (hVar2 != null) {
                    boolean zIsLoggable2 = Log.isLoggable("FragmentManager", 2);
                    O.k kVar2 = hVar2.f1313b;
                    if (zIsLoggable2) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + kVar2);
                    }
                    if (kVar2.f1317d != null) {
                        ArrayList arrayList2 = new ArrayList(Collections.singletonList(kVar2.f1317d));
                        HashSet<O.b> hashSet2 = new HashSet();
                        Iterator it3 = ((O.a) arrayList2.get(0)).f1283a.iterator();
                        while (it3.hasNext()) {
                            O.f fVar = ((O.m) it3.next()).f1322b;
                        }
                        for (O.b bVar2 : hashSet2) {
                            bVar2.getClass();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c0165b.f2700c);
                            }
                            ArrayList arrayList3 = bVar2.f1289c;
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                ((O.p) it4.next()).getClass();
                                AbstractC0651j.O(arrayList4, null);
                            }
                            List listS = AbstractC0645d.S(AbstractC0645d.U(arrayList4));
                            int size = listS.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                ((O.o) listS.get(i3)).a(c0165b, bVar2.f1287a);
                            }
                        }
                        Iterator it5 = kVar2.f1318f.iterator();
                        if (it5.hasNext()) {
                            it5.next().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                return C0638h.f5170a;
        }
    }
}
