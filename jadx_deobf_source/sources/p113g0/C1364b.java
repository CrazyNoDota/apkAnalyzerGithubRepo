package p113g0;

import p117h0.InterfaceC1390a;

/* JADX INFO: renamed from: g0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1364b implements InterfaceC1370h {

    /* JADX INFO: renamed from: h */
    public static final C1364b f3591h;

    /* JADX INFO: renamed from: i */
    public static final C1364b f3592i;

    /* JADX INFO: renamed from: j */
    public static final C1364b f3593j;

    /* JADX INFO: renamed from: k */
    public static final C1364b f3594k;

    /* JADX INFO: renamed from: l */
    public static final C1364b f3595l;

    /* JADX INFO: renamed from: m */
    public static final C1364b f3596m;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3597f;

    /* JADX INFO: renamed from: g */
    public final Object f3598g;

    static {
        int i3 = 0;
        f3591h = new C1364b("NONE", i3);
        f3592i = new C1364b("FULL", i3);
        int i4 = 1;
        f3593j = new C1364b("FLAT", i4);
        f3594k = new C1364b("HALF_OPENED", i4);
        int i5 = 2;
        f3595l = new C1364b("FOLD", i5);
        f3596m = new C1364b("HINGE", i5);
    }

    public /* synthetic */ C1364b(String str, int i3) {
        this.f3597f = i3;
        this.f3598g = str;
    }

    public String toString() {
        switch (this.f3597f) {
            case 0:
                return (String) this.f3598g;
            case 1:
                return (String) this.f3598g;
            case 2:
                return (String) this.f3598g;
            default:
                return super.toString();
        }
    }

    public C1364b(InterfaceC1390a interfaceC1390a) {
        this.f3597f = 3;
        int i3 = C1375m.f3620b;
        this.f3598g = interfaceC1390a;
    }
}
