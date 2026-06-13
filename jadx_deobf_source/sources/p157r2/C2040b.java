package p157r2;

import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: r2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2040b extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: h */
    public static final C2040b f5619h = new C2040b(2, 0);

    /* JADX INFO: renamed from: i */
    public static final C2040b f5620i = new C2040b(2, 1);

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5621g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2040b(int i3, int i4) {
        super(i3);
        this.f5621g = i4;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        C2041c c2041c;
        switch (this.f5621g) {
            case 0:
                String str = (String) obj;
                InterfaceC2045g interfaceC2045g = (InterfaceC2045g) obj2;
                AbstractC0011i.m26e(str, "acc");
                AbstractC0011i.m26e(interfaceC2045g, "element");
                if (str.length() == 0) {
                    return interfaceC2045g.toString();
                }
                return str + ", " + interfaceC2045g;
            default:
                InterfaceC2047i interfaceC2047i = (InterfaceC2047i) obj;
                InterfaceC2045g interfaceC2045g2 = (InterfaceC2045g) obj2;
                AbstractC0011i.m26e(interfaceC2047i, "acc");
                AbstractC0011i.m26e(interfaceC2045g2, "element");
                InterfaceC2047i interfaceC2047iMo829c = interfaceC2047i.mo829c(interfaceC2045g2.getKey());
                C2048j c2048j = C2048j.f5625f;
                if (interfaceC2047iMo829c == c2048j) {
                    return interfaceC2045g2;
                }
                C2043e c2043e = C2043e.f5624f;
                InterfaceC2044f interfaceC2044f = (InterfaceC2044f) interfaceC2047iMo829c.mo832n(c2043e);
                if (interfaceC2044f == null) {
                    c2041c = new C2041c(interfaceC2047iMo829c, interfaceC2045g2);
                } else {
                    InterfaceC2047i interfaceC2047iMo829c2 = interfaceC2047iMo829c.mo829c(c2043e);
                    if (interfaceC2047iMo829c2 == c2048j) {
                        return new C2041c(interfaceC2045g2, interfaceC2044f);
                    }
                    c2041c = new C2041c(new C2041c(interfaceC2047iMo829c2, interfaceC2045g2), interfaceC2044f);
                }
                return c2041c;
        }
    }
}
