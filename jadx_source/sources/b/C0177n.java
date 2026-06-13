package b;

import android.util.Log;
import java.util.ListIterator;
import p2.C0638h;
import q2.C0643b;

/* JADX INFO: renamed from: b.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0177n extends A2.j implements z2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ F0.m f2741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0177n(F0.m mVar, int i3) {
        super(0);
        this.f2740g = i3;
        this.f2741h = mVar;
    }

    @Override // z2.a
    public final Object a() {
        Object objPrevious;
        switch (this.f2740g) {
            case 0:
                this.f2741h.a();
                return C0638h.f5170a;
            case 1:
                F0.m mVar = this.f2741h;
                O.h hVar = (O.h) mVar.f298d;
                if (hVar == null) {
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
                    hVar = (O.h) objPrevious;
                }
                mVar.f298d = null;
                if (hVar != null) {
                    boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                    O.k kVar = hVar.f1313b;
                    if (zIsLoggable) {
                        Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + kVar);
                    }
                    O.a aVar = kVar.f1317d;
                    if (aVar != null) {
                        aVar.f1285c = false;
                        aVar.a(false);
                        kVar.i();
                        throw null;
                    }
                    kVar.f1317d = null;
                }
                return C0638h.f5170a;
            default:
                this.f2741h.a();
                return C0638h.f5170a;
        }
    }
}
