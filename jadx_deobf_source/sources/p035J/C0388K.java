package p035J;

import java.util.concurrent.CancellationException;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p034I2.C0365n;
import p150p2.C1949h;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0388K extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: g */
    public static final C0388K f828g = new C0388K(2);

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        C0394Q c0394q = (C0394Q) obj;
        Throwable cancellationException = (Throwable) obj2;
        AbstractC0011i.m26e(c0394q, "msg");
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        c0394q.f857b.m822K(new C0365n(cancellationException, false));
        return C1949h.f5410a;
    }
}
