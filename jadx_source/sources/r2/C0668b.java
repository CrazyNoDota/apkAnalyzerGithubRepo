package r2;

import z2.p;

/* JADX INFO: renamed from: r2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0668b extends A2.j implements p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0668b f5367h = new C0668b(2, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0668b f5368i = new C0668b(2, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5369g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0668b(int i3, int i4) {
        super(i3);
        this.f5369g = i4;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        C0669c c0669c;
        switch (this.f5369g) {
            case 0:
                String str = (String) obj;
                InterfaceC0673g interfaceC0673g = (InterfaceC0673g) obj2;
                A2.i.e(str, "acc");
                A2.i.e(interfaceC0673g, "element");
                if (str.length() == 0) {
                    return interfaceC0673g.toString();
                }
                return str + ", " + interfaceC0673g;
            default:
                InterfaceC0675i interfaceC0675i = (InterfaceC0675i) obj;
                InterfaceC0673g interfaceC0673g2 = (InterfaceC0673g) obj2;
                A2.i.e(interfaceC0675i, "acc");
                A2.i.e(interfaceC0673g2, "element");
                InterfaceC0675i interfaceC0675iC = interfaceC0675i.c(interfaceC0673g2.getKey());
                C0676j c0676j = C0676j.f5373f;
                if (interfaceC0675iC == c0676j) {
                    return interfaceC0673g2;
                }
                C0671e c0671e = C0671e.f5372f;
                InterfaceC0672f interfaceC0672f = (InterfaceC0672f) interfaceC0675iC.n(c0671e);
                if (interfaceC0672f == null) {
                    c0669c = new C0669c(interfaceC0675iC, interfaceC0673g2);
                } else {
                    InterfaceC0675i interfaceC0675iC2 = interfaceC0675iC.c(c0671e);
                    if (interfaceC0675iC2 == c0676j) {
                        return new C0669c(interfaceC0673g2, interfaceC0672f);
                    }
                    c0669c = new C0669c(new C0669c(interfaceC0675iC2, interfaceC0673g2), interfaceC0672f);
                }
                return c0669c;
        }
    }
}
