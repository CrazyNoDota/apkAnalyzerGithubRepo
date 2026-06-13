package p063Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p034I2.C0349f;
import p034I2.InterfaceC0347e;
import p034I2.InterfaceC0364m0;
import p052N2.AbstractC0573u;
import p052N2.C0575w;
import p150p2.C1949h;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: Q2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0625c implements InterfaceC0347e, InterfaceC0364m0 {

    /* JADX INFO: renamed from: f */
    public final C0349f f1460f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0626d f1461g;

    public C0625c(C0626d c0626d, C0349f c0349f) {
        this.f1461g = c0626d;
        this.f1460f = c0349f;
    }

    @Override // p034I2.InterfaceC0364m0
    /* JADX INFO: renamed from: a */
    public final void mo850a(AbstractC0573u abstractC0573u, int i3) {
        this.f1460f.mo850a(abstractC0573u, i3);
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: f */
    public final void mo843f(Object obj, InterfaceC2199l interfaceC2199l) {
        C1949h c1949h = C1949h.f5410a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0626d.f1462g;
        C0626d c0626d = this.f1461g;
        atomicReferenceFieldUpdater.set(c0626d, null);
        this.f1460f.mo843f(c1949h, new C0624b(c0626d, 0, this));
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        return this.f1460f.f742j;
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: k */
    public final C0575w mo844k(Object obj, InterfaceC2199l interfaceC2199l) {
        C0626d c0626d = this.f1461g;
        C0624b c0624b = new C0624b(c0626d, 1, this);
        C0575w c0575wMo844k = this.f1460f.mo844k((C1949h) obj, c0624b);
        if (c0575wMo844k != null) {
            C0626d.f1462g.set(c0626d, null);
        }
        return c0575wMo844k;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        this.f1460f.mo811m(obj);
    }

    @Override // p034I2.InterfaceC0347e
    /* JADX INFO: renamed from: o */
    public final void mo845o(Object obj) {
        this.f1460f.mo845o(obj);
    }
}
