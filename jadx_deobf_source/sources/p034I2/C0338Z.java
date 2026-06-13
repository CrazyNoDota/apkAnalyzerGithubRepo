package p034I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0554b;
import p052N2.C0563k;
import p052N2.C0575w;

/* JADX INFO: renamed from: I2.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C0338Z extends AbstractC0554b {

    /* JADX INFO: renamed from: b */
    public final AbstractC0334V f726b;

    /* JADX INFO: renamed from: c */
    public C0342b0 f727c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0340a0 f728d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC0326M f729e;

    public C0338Z(AbstractC0334V abstractC0334V, C0340a0 c0340a0, InterfaceC0326M interfaceC0326M) {
        this.f728d = c0340a0;
        this.f729e = interfaceC0326M;
        this.f726b = abstractC0334V;
    }

    @Override // p052N2.AbstractC0554b
    /* JADX INFO: renamed from: b */
    public final void mo802b(Object obj, Object obj2) {
        C0563k c0563k = (C0563k) obj;
        boolean z3 = obj2 == null;
        C0563k c0563k2 = this.f726b;
        C0563k c0563k3 = z3 ? c0563k2 : this.f727c;
        if (c0563k3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0563k.f1306f;
            while (!atomicReferenceFieldUpdater.compareAndSet(c0563k, this, c0563k3)) {
                if (atomicReferenceFieldUpdater.get(c0563k) != this) {
                    return;
                }
            }
            if (z3) {
                C0563k c0563k4 = this.f727c;
                AbstractC0011i.m23b(c0563k4);
                c0563k2.m1100h(c0563k4);
            }
        }
    }

    @Override // p052N2.AbstractC0554b
    /* JADX INFO: renamed from: c */
    public final C0575w mo803c(Object obj) {
        if (this.f728d.m817E() == this.f729e) {
            return null;
        }
        return AbstractC0553a.f1287e;
    }
}
