package p087Y0;

import java.util.logging.Logger;
import p009C0.C0098d;
import p084X0.InterfaceC0817a;
import p084X0.InterfaceC0829m;

/* JADX INFO: renamed from: Y0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0841e implements InterfaceC0829m {

    /* JADX INFO: renamed from: a */
    public static final Logger f2056a = Logger.getLogger(C0841e.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C0841e f2057b = new C0841e();

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: a */
    public final Class mo1530a() {
        return InterfaceC0817a.class;
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: b */
    public final Object mo1531b(C0098d c0098d) {
        return new C0840d(c0098d);
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: c */
    public final Class mo1532c() {
        return InterfaceC0817a.class;
    }
}
