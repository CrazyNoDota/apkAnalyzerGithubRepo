package J;

import java.io.Serializable;
import p2.C0638h;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class G extends t2.f implements z2.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f770j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Serializable f775o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(A2.q qVar, O o3, A2.o oVar, InterfaceC0670d interfaceC0670d) {
        super(1, interfaceC0670d);
        this.f774n = qVar;
        this.f772l = o3;
        this.f775o = oVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [t2.f, z2.p] */
    @Override // z2.l
    public final Object j(Object obj) {
        InterfaceC0670d interfaceC0670d = (InterfaceC0670d) obj;
        switch (this.f770j) {
            case 0:
                return new G((A2.q) this.f774n, this.f772l, (A2.o) this.f775o, interfaceC0670d).l(C0638h.f5170a);
            default:
                return new G(this.f772l, (InterfaceC0675i) this.f774n, (z2.p) this.f775o, interfaceC0670d).l(C0638h.f5170a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Type inference failed for: r6v2, types: [t2.f, z2.p] */
    @Override // t2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J.G.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public G(O o3, InterfaceC0675i interfaceC0675i, z2.p pVar, InterfaceC0670d interfaceC0670d) {
        super(1, interfaceC0670d);
        this.f772l = o3;
        this.f774n = interfaceC0675i;
        this.f775o = (t2.f) pVar;
    }
}
