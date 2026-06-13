package p071T;

import java.util.ArrayList;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: T.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0737c extends AbstractC0753s {

    /* JADX INFO: renamed from: e */
    public ArrayList f1803e;

    /* JADX INFO: renamed from: f */
    public ArrayList f1804f;

    /* JADX INFO: renamed from: g */
    public ArrayList f1805g;

    /* JADX INFO: renamed from: h */
    public ArrayList f1806h;

    /* JADX INFO: renamed from: i */
    public ArrayList f1807i;

    /* JADX INFO: renamed from: j */
    public ArrayList f1808j;

    /* JADX INFO: renamed from: k */
    public ArrayList f1809k;

    /* JADX INFO: renamed from: l */
    public ArrayList f1810l;

    /* JADX INFO: renamed from: m */
    public ArrayList f1811m;

    /* JADX INFO: renamed from: n */
    public ArrayList f1812n;

    /* JADX INFO: renamed from: o */
    public ArrayList f1813o;

    /* JADX INFO: renamed from: c */
    public static void m1351c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    @Override // p071T.AbstractC0753s
    /* JADX INFO: renamed from: a */
    public final void mo1352a() {
        ArrayList arrayList = this.f1805g;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            AbstractC0010h.m20o(arrayList.get(size));
            throw null;
        }
        ArrayList arrayList2 = this.f1803e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            if (arrayList2.get(size2) != null) {
                throw new ClassCastException();
            }
            if (this.f1865a != null) {
                throw null;
            }
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f1804f;
        int size3 = arrayList3.size() - 1;
        if (size3 >= 0) {
            arrayList3.get(size3).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList4 = this.f1806h;
        int size4 = arrayList4.size() - 1;
        if (size4 >= 0) {
            AbstractC0010h.m20o(arrayList4.get(size4));
            throw null;
        }
        arrayList4.clear();
        if (mo1353b()) {
            ArrayList arrayList5 = this.f1808j;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                int size6 = arrayList6.size() - 1;
                if (size6 >= 0) {
                    AbstractC0010h.m20o(arrayList6.get(size6));
                    throw null;
                }
            }
            ArrayList arrayList7 = this.f1807i;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                int size8 = arrayList8.size() - 1;
                if (size8 >= 0) {
                    arrayList8.get(size8).getClass();
                    throw new ClassCastException();
                }
            }
            ArrayList arrayList9 = this.f1809k;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                int size10 = arrayList10.size() - 1;
                if (size10 >= 0) {
                    AbstractC0010h.m20o(arrayList10.get(size10));
                    throw null;
                }
            }
            m1351c(this.f1812n);
            m1351c(this.f1811m);
            m1351c(this.f1810l);
            m1351c(this.f1813o);
            ArrayList arrayList11 = this.f1866b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // p071T.AbstractC0753s
    /* JADX INFO: renamed from: b */
    public final boolean mo1353b() {
        return (this.f1804f.isEmpty() && this.f1806h.isEmpty() && this.f1805g.isEmpty() && this.f1803e.isEmpty() && this.f1811m.isEmpty() && this.f1812n.isEmpty() && this.f1810l.isEmpty() && this.f1813o.isEmpty() && this.f1808j.isEmpty() && this.f1807i.isEmpty() && this.f1809k.isEmpty()) ? false : true;
    }
}
