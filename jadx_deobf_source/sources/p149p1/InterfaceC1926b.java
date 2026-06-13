package p149p1;

import java.util.Set;
import p006B1.InterfaceC0075a;

/* JADX INFO: renamed from: p1.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1926b {
    /* JADX INFO: renamed from: a */
    default Object mo3010a(Class cls) {
        return mo3014e(C1940p.m3806a(cls));
    }

    /* JADX INFO: renamed from: b */
    default Set mo3011b(C1940p c1940p) {
        return (Set) mo3015f(c1940p).get();
    }

    /* JADX INFO: renamed from: c */
    default InterfaceC0075a mo3012c(Class cls) {
        return mo3013d(C1940p.m3806a(cls));
    }

    /* JADX INFO: renamed from: d */
    InterfaceC0075a mo3013d(C1940p c1940p);

    /* JADX INFO: renamed from: e */
    default Object mo3014e(C1940p c1940p) {
        InterfaceC0075a interfaceC0075aMo3013d = mo3013d(c1940p);
        if (interfaceC0075aMo3013d == null) {
            return null;
        }
        return interfaceC0075aMo3013d.get();
    }

    /* JADX INFO: renamed from: f */
    InterfaceC0075a mo3015f(C1940p c1940p);
}
