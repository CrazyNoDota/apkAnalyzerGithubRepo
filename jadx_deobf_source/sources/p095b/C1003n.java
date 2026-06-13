package p095b;

import android.util.Log;
import java.util.ListIterator;
import p003A2.AbstractC0012j;
import p021F0.C0178m;
import p053O.C0579a;
import p053O.C0586h;
import p053O.C0589k;
import p150p2.C1949h;
import p154q2.C1986b;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: b.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1003n extends AbstractC0012j implements InterfaceC2188a {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f2874g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0178m f2875h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1003n(C0178m c0178m, int i3) {
        super(0);
        this.f2874g = i3;
        this.f2875h = c0178m;
    }

    @Override // p184z2.InterfaceC2188a
    /* JADX INFO: renamed from: a */
    public final Object mo901a() {
        Object objPrevious;
        switch (this.f2874g) {
            case 0:
                this.f2875h.m561a();
                return C1949h.f5410a;
            case 1:
                C0178m c0178m = this.f2875h;
                C0586h c0586h = (C0586h) c0178m.f319d;
                if (c0586h == null) {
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
                    c0586h = (C0586h) objPrevious;
                }
                c0178m.f319d = null;
                if (c0586h != null) {
                    boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                    C0589k c0589k = c0586h.f1365b;
                    if (zIsLoggable) {
                        Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + c0589k);
                    }
                    C0579a c0579a = c0589k.f1369d;
                    if (c0579a != null) {
                        c0579a.f1337c = false;
                        c0579a.m1117a(false);
                        c0589k.m1133i();
                        throw null;
                    }
                    c0589k.f1369d = null;
                }
                return C1949h.f5410a;
            default:
                this.f2875h.m561a();
                return C1949h.f5410a;
        }
    }
}
