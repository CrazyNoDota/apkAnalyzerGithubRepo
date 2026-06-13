package p101c1;

import java.util.logging.Logger;
import p009C0.C0098d;
import p084X0.InterfaceC0819c;
import p084X0.InterfaceC0829m;

/* JADX INFO: renamed from: c1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1052g implements InterfaceC0829m {

    /* JADX INFO: renamed from: a */
    public static final Logger f2936a = Logger.getLogger(C1052g.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C1052g f2937b = new C1052g();

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: a */
    public final Class mo1530a() {
        return InterfaceC0819c.class;
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: b */
    public final Object mo1531b(C0098d c0098d) {
        return new C1051f(c0098d);
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: c */
    public final Class mo1532c() {
        return InterfaceC0819c.class;
    }
}
