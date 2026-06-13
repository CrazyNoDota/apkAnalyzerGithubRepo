package N2;

import I2.h0;
import r2.InterfaceC0673g;

/* JADX INFO: loaded from: classes.dex */
public final class y extends A2.j implements z2.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f1278h = new y(2, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f1279i = new y(2, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f1280j = new y(2, 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i3, int i4) {
        super(i3);
        this.f1281g = i4;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        switch (this.f1281g) {
            case 0:
                InterfaceC0673g interfaceC0673g = (InterfaceC0673g) obj2;
                if (!(interfaceC0673g instanceof h0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? interfaceC0673g : Integer.valueOf(iIntValue + 1);
            case 1:
                h0 h0Var = (h0) obj;
                InterfaceC0673g interfaceC0673g2 = (InterfaceC0673g) obj2;
                if (h0Var != null) {
                    return h0Var;
                }
                if (interfaceC0673g2 instanceof h0) {
                    return (h0) interfaceC0673g2;
                }
                return null;
            default:
                return (A) obj;
        }
    }
}
