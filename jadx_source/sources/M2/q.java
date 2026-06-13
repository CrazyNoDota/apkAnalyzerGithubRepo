package M2;

import I2.C0063t;
import I2.InterfaceC0053i;
import I2.Q;
import I2.a0;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;

/* JADX INFO: loaded from: classes.dex */
public final class q extends A2.j implements z2.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f1201g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n nVar) {
        super(2);
        this.f1201g = nVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        InterfaceC0673g interfaceC0673g = (InterfaceC0673g) obj2;
        InterfaceC0674h key = interfaceC0673g.getKey();
        InterfaceC0673g interfaceC0673gN = this.f1201g.f1195j.n(key);
        if (key != C0063t.f725g) {
            return Integer.valueOf(interfaceC0673g != interfaceC0673gN ? Integer.MIN_VALUE : iIntValue + 1);
        }
        Q q3 = (Q) interfaceC0673gN;
        Q parent = (Q) interfaceC0673g;
        while (true) {
            if (parent != null) {
                if (parent == q3 || !(parent instanceof N2.t)) {
                    break;
                }
                InterfaceC0053i interfaceC0053i = (InterfaceC0053i) a0.f691g.get((a0) parent);
                parent = interfaceC0053i != null ? interfaceC0053i.getParent() : null;
            } else {
                parent = null;
                break;
            }
        }
        if (parent == q3) {
            if (q3 != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + q3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
