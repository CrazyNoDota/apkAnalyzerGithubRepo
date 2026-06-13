package p053O;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.AbstractC0011i;
import p154q2.AbstractC1988d;
import p154q2.AbstractC1994j;

/* JADX INFO: renamed from: O.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0580b {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f1339a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1340b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f1341c;

    public C0580b(ViewGroup viewGroup) {
        AbstractC0011i.m26e(viewGroup, "container");
        this.f1339a = viewGroup;
        this.f1340b = new ArrayList();
        this.f1341c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m1118a(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC0594p abstractC0594p = (AbstractC0594p) arrayList.get(i3);
            if (!abstractC0594p.f1383a) {
                abstractC0594p.f1383a = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0594p) it.next()).getClass();
            AbstractC1994j.m3824O(arrayList2, null);
        }
        List listM3820S = AbstractC1988d.m3820S(AbstractC1988d.m3822U(arrayList2));
        int size2 = listM3820S.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AbstractC0593o abstractC0593o = (AbstractC0593o) listM3820S.get(i4);
            abstractC0593o.getClass();
            ViewGroup viewGroup = this.f1339a;
            AbstractC0011i.m26e(viewGroup, "container");
            if (!abstractC0593o.f1382a) {
                abstractC0593o.m1136b(viewGroup);
            }
            abstractC0593o.f1382a = true;
        }
    }
}
