package F0;

import android.util.Log;
import java.util.ListIterator;
import q2.C0643b;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f298d;
    public Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f299f;

    public void a() {
        Object objPrevious;
        O.h hVar = (O.h) this.f298d;
        if (hVar == null) {
            C0643b c0643b = (C0643b) this.f297c;
            c0643b.getClass();
            ListIterator listIterator = c0643b.listIterator(c0643b.f5284h);
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((O.h) objPrevious).f1312a) {
                        break;
                    }
                }
            }
            hVar = (O.h) objPrevious;
        }
        this.f298d = null;
        if (hVar == null) {
            ((Runnable) this.f296b).run();
            return;
        }
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        O.k kVar = hVar.f1313b;
        if (zIsLoggable) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + kVar);
        }
        kVar.i();
        throw null;
    }

    public void b(D0.a aVar) {
        ((d) this.f299f).f278m.post(new C0.j(this, aVar, 2, false));
    }

    public void c(D0.a aVar) {
        k kVar = (k) ((d) this.f299f).f275j.get((a) this.f297c);
        if (kVar != null) {
            G0.o.b(kVar.f292k.f278m);
            E0.a aVar2 = kVar.f284b;
            aVar2.k("onSignInFailed for " + aVar2.getClass().getName() + " with " + String.valueOf(aVar));
            kVar.o(aVar, null);
        }
    }
}
