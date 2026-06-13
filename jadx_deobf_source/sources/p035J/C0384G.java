package p035J;

import java.io.Serializable;
import p003A2.C0017o;
import p003A2.C0019q;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2199l;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.G */
/* JADX INFO: loaded from: classes.dex */
public final class C0384G extends AbstractC2085f implements InterfaceC2199l {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f813j = 0;

    /* JADX INFO: renamed from: k */
    public int f814k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0392O f815l;

    /* JADX INFO: renamed from: m */
    public Object f816m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f817n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Serializable f818o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0384G(C0019q c0019q, C0392O c0392o, C0017o c0017o, InterfaceC2042d interfaceC2042d) {
        super(1, interfaceC2042d);
        this.f817n = c0019q;
        this.f815l = c0392o;
        this.f818o = c0017o;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [t2.f, z2.p] */
    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        InterfaceC2042d interfaceC2042d = (InterfaceC2042d) obj;
        switch (this.f813j) {
            case 0:
                return new C0384G((C0019q) this.f817n, this.f815l, (C0017o) this.f818o, interfaceC2042d).mo884l(C1949h.f5410a);
            default:
                return new C0384G(this.f815l, (InterfaceC2047i) this.f817n, (InterfaceC2203p) this.f818o, interfaceC2042d).mo884l(C1949h.f5410a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Type inference failed for: r6v2, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo884l(java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0384G.mo884l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0384G(C0392O c0392o, InterfaceC2047i interfaceC2047i, InterfaceC2203p interfaceC2203p, InterfaceC2042d interfaceC2042d) {
        super(1, interfaceC2042d);
        this.f815l = c0392o;
        this.f817n = interfaceC2047i;
        this.f818o = (AbstractC2085f) interfaceC2203p;
    }
}
