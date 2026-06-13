package p095b;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p021F0.C0178m;
import p053O.AbstractC0590l;
import p053O.AbstractC0593o;
import p053O.AbstractC0594p;
import p053O.C0579a;
import p053O.C0580b;
import p053O.C0586h;
import p053O.C0589k;
import p053O.C0591m;
import p053O.DialogInterfaceOnCancelListenerC0584f;
import p150p2.C1949h;
import p154q2.AbstractC1988d;
import p154q2.AbstractC1994j;
import p154q2.C1986b;
import p183z1.C2186g;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: b.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1002m extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f2872g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0178m f2873h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1002m(C0178m c0178m, int i3) {
        super(1);
        this.f2872g = i3;
        this.f2873h = c0178m;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        switch (this.f2872g) {
            case 0:
                AbstractC0011i.m26e((C0991b) obj, "backEvent");
                C0178m c0178m = this.f2873h;
                C1986b c1986b = (C1986b) c0178m.f318c;
                c1986b.getClass();
                ListIterator listIterator = c1986b.listIterator(c1986b.f5531h);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((C0586h) objPrevious).f1364a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                C0586h c0586h = (C0586h) objPrevious;
                c0178m.f319d = c0586h;
                if (c0586h == null) {
                    return C1949h.f5410a;
                }
                boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                C0589k c0589k = c0586h.f1365b;
                if (zIsLoggable) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + c0589k);
                }
                c0589k.getClass();
                HashSet<C0580b> hashSet = new HashSet();
                C2186g c2186g = c0589k.f1367b;
                c2186g.getClass();
                ArrayList arrayList = new ArrayList();
                for (AbstractC0590l abstractC0590l : ((HashMap) c2186g.f5877h).values()) {
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((AbstractC0590l) it.next()).getClass();
                    throw null;
                }
                for (C0580b c0580b : hashSet) {
                    c0580b.getClass();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
                    }
                    boolean zIsAttachedToWindow = c0580b.f1339a.isAttachedToWindow();
                    synchronized (c0580b.f1340b) {
                        try {
                            Iterator it2 = c0580b.f1340b.iterator();
                            while (it2.hasNext()) {
                                ((AbstractC0594p) it2.next()).getClass();
                                break;
                            }
                            c0580b.m1118a(c0580b.f1340b);
                            for (AbstractC0594p abstractC0594p : AbstractC1988d.m3821T(c0580b.f1341c)) {
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + c0580b.f1339a + " is not attached to window. ") + "Cancelling running operation " + abstractC0594p);
                                }
                                abstractC0594p.m1137a(c0580b.f1339a);
                            }
                            for (AbstractC0594p abstractC0594p2 : AbstractC1988d.m3821T(c0580b.f1340b)) {
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + c0580b.f1339a + " is not attached to window. ") + "Cancelling pending operation " + abstractC0594p2);
                                }
                                abstractC0594p2.m1137a(c0580b.f1339a);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            default:
                C0991b c0991b = (C0991b) obj;
                AbstractC0011i.m26e(c0991b, "backEvent");
                C0178m c0178m2 = this.f2873h;
                C0586h c0586h2 = (C0586h) c0178m2.f319d;
                if (c0586h2 == null) {
                    C1986b c1986b2 = (C1986b) c0178m2.f318c;
                    c1986b2.getClass();
                    ListIterator listIterator2 = c1986b2.listIterator(c1986b2.f5531h);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious2 = listIterator2.previous();
                            if (((C0586h) objPrevious2).f1364a) {
                            }
                        } else {
                            objPrevious2 = null;
                        }
                    }
                    c0586h2 = (C0586h) objPrevious2;
                }
                if (c0586h2 != null) {
                    boolean zIsLoggable2 = Log.isLoggable("FragmentManager", 2);
                    C0589k c0589k2 = c0586h2.f1365b;
                    if (zIsLoggable2) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + c0589k2);
                    }
                    if (c0589k2.f1369d != null) {
                        ArrayList arrayList2 = new ArrayList(Collections.singletonList(c0589k2.f1369d));
                        HashSet<C0580b> hashSet2 = new HashSet();
                        Iterator it3 = ((C0579a) arrayList2.get(0)).f1335a.iterator();
                        while (it3.hasNext()) {
                            DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f = ((C0591m) it3.next()).f1375b;
                        }
                        for (C0580b c0580b2 : hashSet2) {
                            c0580b2.getClass();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c0991b.f2832c);
                            }
                            ArrayList arrayList3 = c0580b2.f1341c;
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                ((AbstractC0594p) it4.next()).getClass();
                                AbstractC1994j.m3824O(arrayList4, null);
                            }
                            List listM3820S = AbstractC1988d.m3820S(AbstractC1988d.m3822U(arrayList4));
                            int size = listM3820S.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                ((AbstractC0593o) listM3820S.get(i3)).m1135a(c0991b, c0580b2.f1339a);
                            }
                        }
                        Iterator it5 = c0589k2.f1371f.iterator();
                        if (it5.hasNext()) {
                            it5.next().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                return C1949h.f5410a;
        }
    }
}
