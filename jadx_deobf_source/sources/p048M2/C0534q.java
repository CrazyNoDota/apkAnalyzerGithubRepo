package p048M2;

import p003A2.AbstractC0012j;
import p034I2.C0340a0;
import p034I2.C0371t;
import p034I2.InterfaceC0330Q;
import p034I2.InterfaceC0355i;
import p052N2.C0572t;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2046h;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0534q extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0531n f1251g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0534q(C0531n c0531n) {
        super(2);
        this.f1251g = c0531n;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        InterfaceC2045g interfaceC2045g = (InterfaceC2045g) obj2;
        InterfaceC2046h key = interfaceC2045g.getKey();
        InterfaceC2045g interfaceC2045gMo832n = this.f1251g.f1245j.mo832n(key);
        if (key != C0371t.f767g) {
            return Integer.valueOf(interfaceC2045g != interfaceC2045gMo832n ? Integer.MIN_VALUE : iIntValue + 1);
        }
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC2045gMo832n;
        InterfaceC0330Q parent = (InterfaceC0330Q) interfaceC2045g;
        while (true) {
            if (parent != null) {
                if (parent == interfaceC0330Q || !(parent instanceof C0572t)) {
                    break;
                }
                InterfaceC0355i interfaceC0355i = (InterfaceC0355i) C0340a0.f732g.get((C0340a0) parent);
                parent = interfaceC0355i != null ? interfaceC0355i.getParent() : null;
            } else {
                parent = null;
                break;
            }
        }
        if (parent == interfaceC0330Q) {
            if (interfaceC0330Q != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + interfaceC0330Q + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
