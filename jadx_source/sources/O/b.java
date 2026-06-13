package O;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q2.AbstractC0645d;
import q2.AbstractC0651j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1289c;

    public b(ViewGroup viewGroup) {
        A2.i.e(viewGroup, "container");
        this.f1287a = viewGroup;
        this.f1288b = new ArrayList();
        this.f1289c = new ArrayList();
    }

    public final void a(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (!pVar.f1329a) {
                pVar.f1329a = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).getClass();
            AbstractC0651j.O(arrayList2, null);
        }
        List listS = AbstractC0645d.S(AbstractC0645d.U(arrayList2));
        int size2 = listS.size();
        for (int i4 = 0; i4 < size2; i4++) {
            o oVar = (o) listS.get(i4);
            oVar.getClass();
            ViewGroup viewGroup = this.f1287a;
            A2.i.e(viewGroup, "container");
            if (!oVar.f1328a) {
                oVar.b(viewGroup);
            }
            oVar.f1328a = true;
        }
    }
}
