package p026G2;

import java.util.Iterator;
import p030H2.C0252c;
import p030H2.C0260k;

/* JADX INFO: renamed from: G2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0242g implements InterfaceC0237b {

    /* JADX INFO: renamed from: a */
    public final C0252c f474a;

    /* JADX INFO: renamed from: b */
    public final C0260k f475b;

    public C0242g(C0252c c0252c, C0260k c0260k) {
        this.f474a = c0252c;
        this.f475b = c0260k;
    }

    @Override // p026G2.InterfaceC0237b
    public final Iterator iterator() {
        return new C0241f(this);
    }
}
