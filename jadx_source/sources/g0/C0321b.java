package g0;

import h0.InterfaceC0342a;

/* JADX INFO: renamed from: g0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321b implements InterfaceC0327h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0321b f3437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0321b f3438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0321b f3439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0321b f3440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0321b f3441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0321b f3442m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3444g;

    static {
        int i3 = 0;
        f3437h = new C0321b("NONE", i3);
        f3438i = new C0321b("FULL", i3);
        int i4 = 1;
        f3439j = new C0321b("FLAT", i4);
        f3440k = new C0321b("HALF_OPENED", i4);
        int i5 = 2;
        f3441l = new C0321b("FOLD", i5);
        f3442m = new C0321b("HINGE", i5);
    }

    public /* synthetic */ C0321b(String str, int i3) {
        this.f3443f = i3;
        this.f3444g = str;
    }

    public String toString() {
        switch (this.f3443f) {
            case 0:
                return (String) this.f3444g;
            case 1:
                return (String) this.f3444g;
            case 2:
                return (String) this.f3444g;
            default:
                return super.toString();
        }
    }

    public C0321b(InterfaceC0342a interfaceC0342a) {
        this.f3443f = 3;
        int i3 = C0332m.f3466b;
        this.f3444g = interfaceC0342a;
    }
}
