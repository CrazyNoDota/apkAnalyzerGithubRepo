package p069S1;

import android.util.SparseArray;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import java.util.Iterator;

/* JADX INFO: renamed from: S1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0702a implements InterfaceC0703b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0704c f1688a;

    public C0702a(C0704c c0704c) {
        this.f1688a = c0704c;
    }

    @Override // p069S1.InterfaceC0703b
    /* JADX INFO: renamed from: a */
    public final void mo1323a() {
        C0704c c0704c = this.f1688a;
        Iterator it = c0704c.f1712v.iterator();
        while (it.hasNext()) {
            ((InterfaceC0703b) it.next()).mo1323a();
        }
        while (true) {
            C1495q c1495q = c0704c.f1709s;
            SparseArray sparseArray = c1495q.f4083q;
            if (sparseArray.size() <= 0) {
                break;
            }
            c1495q.f4071B.mo1714l(sparseArray.keyAt(0));
        }
        while (true) {
            C1494p c1494p = c0704c.f1710t;
            SparseArray sparseArray2 = c1494p.f4061n;
            if (sparseArray2.size() <= 0) {
                c0704c.f1701k.f2197b = null;
                return;
            } else {
                c1494p.f4068u.mo1714l(sparseArray2.keyAt(0));
            }
        }
    }

    @Override // p069S1.InterfaceC0703b
    /* JADX INFO: renamed from: b */
    public final void mo1324b() {
    }
}
