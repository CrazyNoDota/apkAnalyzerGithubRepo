package p115g2;

import java.util.ArrayList;

/* JADX INFO: renamed from: g2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1387k {

    /* JADX INFO: renamed from: a */
    public String f3642a;

    /* JADX INFO: renamed from: b */
    public String f3643b;

    /* JADX INFO: renamed from: c */
    public String f3644c;

    /* JADX INFO: renamed from: d */
    public String f3645d;

    /* JADX INFO: renamed from: e */
    public String f3646e;

    /* JADX INFO: renamed from: f */
    public String f3647f;

    /* JADX INFO: renamed from: g */
    public String f3648g;

    /* JADX INFO: renamed from: h */
    public String f3649h;

    /* JADX INFO: renamed from: i */
    public String f3650i;

    /* JADX INFO: renamed from: j */
    public String f3651j;

    /* JADX INFO: renamed from: k */
    public String f3652k;

    /* JADX INFO: renamed from: l */
    public String f3653l;

    /* JADX INFO: renamed from: m */
    public String f3654m;

    /* JADX INFO: renamed from: n */
    public String f3655n;

    /* JADX INFO: renamed from: a */
    public static C1387k m3052a(ArrayList arrayList) {
        C1387k c1387k = new C1387k();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        c1387k.f3642a = str;
        String str2 = (String) arrayList.get(1);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        c1387k.f3643b = str2;
        String str3 = (String) arrayList.get(2);
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        c1387k.f3644c = str3;
        String str4 = (String) arrayList.get(3);
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        c1387k.f3645d = str4;
        c1387k.f3646e = (String) arrayList.get(4);
        c1387k.f3647f = (String) arrayList.get(5);
        c1387k.f3648g = (String) arrayList.get(6);
        c1387k.f3649h = (String) arrayList.get(7);
        c1387k.f3650i = (String) arrayList.get(8);
        c1387k.f3651j = (String) arrayList.get(9);
        c1387k.f3652k = (String) arrayList.get(10);
        c1387k.f3653l = (String) arrayList.get(11);
        c1387k.f3654m = (String) arrayList.get(12);
        c1387k.f3655n = (String) arrayList.get(13);
        return c1387k;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m3053b() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(this.f3642a);
        arrayList.add(this.f3643b);
        arrayList.add(this.f3644c);
        arrayList.add(this.f3645d);
        arrayList.add(this.f3646e);
        arrayList.add(this.f3647f);
        arrayList.add(this.f3648g);
        arrayList.add(this.f3649h);
        arrayList.add(this.f3650i);
        arrayList.add(this.f3651j);
        arrayList.add(this.f3652k);
        arrayList.add(this.f3653l);
        arrayList.add(this.f3654m);
        arrayList.add(this.f3655n);
        return arrayList;
    }
}
