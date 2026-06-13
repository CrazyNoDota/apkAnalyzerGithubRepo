package G2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public static List N(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return l.f5286f;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return M0.a.v(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
