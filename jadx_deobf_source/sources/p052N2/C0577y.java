package p052N2;

import p003A2.AbstractC0012j;
import p034I2.InterfaceC0354h0;
import p157r2.InterfaceC2045g;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: N2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0577y extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: h */
    public static final C0577y f1330h = new C0577y(2, 0);

    /* JADX INFO: renamed from: i */
    public static final C0577y f1331i = new C0577y(2, 1);

    /* JADX INFO: renamed from: j */
    public static final C0577y f1332j = new C0577y(2, 2);

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f1333g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0577y(int i3, int i4) {
        super(i3);
        this.f1333g = i4;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        switch (this.f1333g) {
            case 0:
                InterfaceC2045g interfaceC2045g = (InterfaceC2045g) obj2;
                if (!(interfaceC2045g instanceof InterfaceC0354h0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? interfaceC2045g : Integer.valueOf(iIntValue + 1);
            case 1:
                InterfaceC0354h0 interfaceC0354h0 = (InterfaceC0354h0) obj;
                InterfaceC2045g interfaceC2045g2 = (InterfaceC2045g) obj2;
                if (interfaceC0354h0 != null) {
                    return interfaceC0354h0;
                }
                if (interfaceC2045g2 instanceof InterfaceC0354h0) {
                    return (InterfaceC0354h0) interfaceC2045g2;
                }
                return null;
            default:
                return (C0552A) obj;
        }
    }
}
