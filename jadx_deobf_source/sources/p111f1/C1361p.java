package p111f1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p009C0.C0098d;
import p084X0.AbstractC0818b;
import p084X0.C0827k;
import p084X0.InterfaceC0826j;
import p084X0.InterfaceC0829m;
import p133l1.C1767a;

/* JADX INFO: renamed from: f1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1361p implements InterfaceC0829m {

    /* JADX INFO: renamed from: a */
    public static final Logger f3585a = Logger.getLogger(C1361p.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f3586b = {0};

    /* JADX INFO: renamed from: c */
    public static final C1361p f3587c = new C1361p();

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: a */
    public final Class mo1530a() {
        return InterfaceC0826j.class;
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: b */
    public final Object mo1531b(C0098d c0098d) throws GeneralSecurityException {
        Iterator it = ((ConcurrentHashMap) c0098d.f125h).values().iterator();
        while (it.hasNext()) {
            for (C0827k c0827k : (List) it.next()) {
                AbstractC0818b abstractC0818b = c0827k.f2041h;
                if (abstractC0818b instanceof AbstractC1359n) {
                    AbstractC1359n abstractC1359n = (AbstractC1359n) abstractC0818b;
                    byte[] bArr = c0827k.f2036c;
                    C1767a c1767aM3668a = C1767a.m3668a(bArr == null ? null : Arrays.copyOf(bArr, bArr.length));
                    if (!c1767aM3668a.equals(abstractC1359n.mo3030b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + abstractC1359n.mo3031c() + " has wrong output prefix (" + abstractC1359n.mo3030b() + ") instead of (" + c1767aM3668a + ")");
                    }
                }
            }
        }
        return new C1360o(c0098d);
    }

    @Override // p084X0.InterfaceC0829m
    /* JADX INFO: renamed from: c */
    public final Class mo1532c() {
        return InterfaceC0826j.class;
    }
}
