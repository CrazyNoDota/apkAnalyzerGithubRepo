package S1;

import android.util.SparseArray;
import io.flutter.plugin.platform.p;
import io.flutter.plugin.platform.q;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1618a;

    public a(c cVar) {
        this.f1618a = cVar;
    }

    @Override // S1.b
    public final void a() {
        c cVar = this.f1618a;
        Iterator it = cVar.f1641v.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        while (true) {
            q qVar = cVar.f1638s;
            SparseArray sparseArray = qVar.f3904q;
            if (sparseArray.size() <= 0) {
                break;
            }
            qVar.f3892B.l(sparseArray.keyAt(0));
        }
        while (true) {
            p pVar = cVar.f1639t;
            SparseArray sparseArray2 = pVar.f3882n;
            if (sparseArray2.size() <= 0) {
                cVar.f1630k.f2095b = null;
                return;
            } else {
                pVar.f3889u.l(sparseArray2.keyAt(0));
            }
        }
    }

    @Override // S1.b
    public final void b() {
    }
}
