package p021F0;

import android.util.Log;
import java.util.ListIterator;
import p009C0.RunnableC0104j;
import p013D0.C0130a;
import p017E0.InterfaceC0150a;
import p024G0.AbstractC0223o;
import p053O.C0586h;
import p053O.C0589k;
import p154q2.C1986b;

/* JADX INFO: renamed from: F0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0178m {

    /* JADX INFO: renamed from: a */
    public boolean f316a;

    /* JADX INFO: renamed from: b */
    public Object f317b;

    /* JADX INFO: renamed from: c */
    public Object f318c;

    /* JADX INFO: renamed from: d */
    public Object f319d;

    /* JADX INFO: renamed from: e */
    public Object f320e;

    /* JADX INFO: renamed from: f */
    public Object f321f;

    /* JADX INFO: renamed from: a */
    public void m561a() {
        Object objPrevious;
        C0586h c0586h = (C0586h) this.f319d;
        if (c0586h == null) {
            C1986b c1986b = (C1986b) this.f318c;
            c1986b.getClass();
            ListIterator listIterator = c1986b.listIterator(c1986b.f5531h);
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((C0586h) objPrevious).f1364a) {
                        break;
                    }
                }
            }
            c0586h = (C0586h) objPrevious;
        }
        this.f319d = null;
        if (c0586h == null) {
            ((Runnable) this.f317b).run();
            return;
        }
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        C0589k c0589k = c0586h.f1365b;
        if (zIsLoggable) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + c0589k);
        }
        c0589k.m1133i();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void m562b(C0130a c0130a) {
        ((C0169d) this.f321f).f298m.post(new RunnableC0104j(this, c0130a, 2, false));
    }

    /* JADX INFO: renamed from: c */
    public void m563c(C0130a c0130a) {
        C0176k c0176k = (C0176k) ((C0169d) this.f321f).f295j.get((C0166a) this.f318c);
        if (c0176k != null) {
            AbstractC0223o.m632b(c0176k.f313k.f298m);
            InterfaceC0150a interfaceC0150a = c0176k.f304b;
            interfaceC0150a.mo512k("onSignInFailed for " + interfaceC0150a.getClass().getName() + " with " + String.valueOf(c0130a));
            c0176k.m559o(c0130a, null);
        }
    }
}
