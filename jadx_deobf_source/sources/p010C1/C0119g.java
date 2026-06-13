package p010C1;

import p014D1.C0146b;
import p081W0.C0805i;

/* JADX INFO: renamed from: C1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0119g implements InterfaceC0122j {

    /* JADX INFO: renamed from: a */
    public final C0123k f181a;

    /* JADX INFO: renamed from: b */
    public final C0805i f182b;

    public C0119g(C0123k c0123k, C0805i c0805i) {
        this.f181a = c0123k;
        this.f182b = c0805i;
    }

    @Override // p010C1.InterfaceC0122j
    /* JADX INFO: renamed from: a */
    public final boolean mo474a(C0146b c0146b) {
        if (c0146b.f233b != 4 || this.f181a.m477a(c0146b)) {
            return false;
        }
        String str = c0146b.f234c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f182b.m1495b(new C0113a(str, c0146b.f236e, c0146b.f237f));
        return true;
    }

    @Override // p010C1.InterfaceC0122j
    /* JADX INFO: renamed from: b */
    public final boolean mo475b(Exception exc) {
        this.f182b.m1496c(exc);
        return true;
    }
}
