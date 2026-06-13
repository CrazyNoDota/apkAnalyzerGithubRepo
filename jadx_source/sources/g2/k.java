package g2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3491d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f3497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f3499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f3500n;

    public static k a(ArrayList arrayList) {
        k kVar = new k();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        kVar.f3488a = str;
        String str2 = (String) arrayList.get(1);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        kVar.f3489b = str2;
        String str3 = (String) arrayList.get(2);
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        kVar.f3490c = str3;
        String str4 = (String) arrayList.get(3);
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        kVar.f3491d = str4;
        kVar.e = (String) arrayList.get(4);
        kVar.f3492f = (String) arrayList.get(5);
        kVar.f3493g = (String) arrayList.get(6);
        kVar.f3494h = (String) arrayList.get(7);
        kVar.f3495i = (String) arrayList.get(8);
        kVar.f3496j = (String) arrayList.get(9);
        kVar.f3497k = (String) arrayList.get(10);
        kVar.f3498l = (String) arrayList.get(11);
        kVar.f3499m = (String) arrayList.get(12);
        kVar.f3500n = (String) arrayList.get(13);
        return kVar;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(this.f3488a);
        arrayList.add(this.f3489b);
        arrayList.add(this.f3490c);
        arrayList.add(this.f3491d);
        arrayList.add(this.e);
        arrayList.add(this.f3492f);
        arrayList.add(this.f3493g);
        arrayList.add(this.f3494h);
        arrayList.add(this.f3495i);
        arrayList.add(this.f3496j);
        arrayList.add(this.f3497k);
        arrayList.add(this.f3498l);
        arrayList.add(this.f3499m);
        arrayList.add(this.f3500n);
        return arrayList;
    }
}
