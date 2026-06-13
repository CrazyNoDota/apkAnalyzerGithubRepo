package p010C1;

import p014D1.C0146b;
import p081W0.C0805i;

/* JADX INFO: renamed from: C1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0120h implements InterfaceC0122j {

    /* JADX INFO: renamed from: a */
    public final C0805i f183a;

    public C0120h(C0805i c0805i) {
        this.f183a = c0805i;
    }

    @Override // p010C1.InterfaceC0122j
    /* JADX INFO: renamed from: a */
    public final boolean mo474a(C0146b c0146b) {
        int i3 = c0146b.f233b;
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            return false;
        }
        this.f183a.m1497d(c0146b.f232a);
        return true;
    }

    @Override // p010C1.InterfaceC0122j
    /* JADX INFO: renamed from: b */
    public final boolean mo475b(Exception exc) {
        return false;
    }
}
