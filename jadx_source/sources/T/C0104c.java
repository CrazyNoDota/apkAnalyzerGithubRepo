package T;

import java.util.ArrayList;

/* JADX INFO: renamed from: T.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104c extends s {
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f1726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f1729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f1730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1732o;

    public static void c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    @Override // T.s
    public final void a() {
        ArrayList arrayList = this.f1724g;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            A2.h.o(arrayList.get(size));
            throw null;
        }
        ArrayList arrayList2 = this.e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            if (arrayList2.get(size2) != null) {
                throw new ClassCastException();
            }
            if (this.f1780a != null) {
                throw null;
            }
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f1723f;
        int size3 = arrayList3.size() - 1;
        if (size3 >= 0) {
            arrayList3.get(size3).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList4 = this.f1725h;
        int size4 = arrayList4.size() - 1;
        if (size4 >= 0) {
            A2.h.o(arrayList4.get(size4));
            throw null;
        }
        arrayList4.clear();
        if (b()) {
            ArrayList arrayList5 = this.f1727j;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                int size6 = arrayList6.size() - 1;
                if (size6 >= 0) {
                    A2.h.o(arrayList6.get(size6));
                    throw null;
                }
            }
            ArrayList arrayList7 = this.f1726i;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                int size8 = arrayList8.size() - 1;
                if (size8 >= 0) {
                    arrayList8.get(size8).getClass();
                    throw new ClassCastException();
                }
            }
            ArrayList arrayList9 = this.f1728k;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                int size10 = arrayList10.size() - 1;
                if (size10 >= 0) {
                    A2.h.o(arrayList10.get(size10));
                    throw null;
                }
            }
            c(this.f1731n);
            c(this.f1730m);
            c(this.f1729l);
            c(this.f1732o);
            ArrayList arrayList11 = this.f1781b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // T.s
    public final boolean b() {
        return (this.f1723f.isEmpty() && this.f1725h.isEmpty() && this.f1724g.isEmpty() && this.e.isEmpty() && this.f1730m.isEmpty() && this.f1731n.isEmpty() && this.f1729l.isEmpty() && this.f1732o.isEmpty() && this.f1727j.isEmpty() && this.f1726i.isEmpty() && this.f1728k.isEmpty()) ? false : true;
    }
}
