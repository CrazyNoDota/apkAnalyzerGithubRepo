package p052N2;

import p003A2.AbstractC0012j;
import p028H0.C0248b;
import p034I2.AbstractC0374w;
import p150p2.C1949h;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: N2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0568p extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC2199l f1319g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f1320h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC2047i f1321i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0568p(InterfaceC2199l interfaceC2199l, Object obj, InterfaceC2047i interfaceC2047i) {
        super(1);
        this.f1319g = interfaceC2199l;
        this.f1320h = obj;
        this.f1321i = interfaceC2047i;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        C0248b c0248bM1080a = AbstractC0553a.m1080a(this.f1319g, this.f1320h, null);
        if (c0248bM1080a != null) {
            AbstractC0374w.m872d(c0248bM1080a, this.f1321i);
        }
        return C1949h.f5410a;
    }
}
