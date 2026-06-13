package r2;

import java.io.Serializable;
import z2.p;

/* JADX INFO: renamed from: r2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0669c implements InterfaceC0675i, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0675i f5370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0673g f5371g;

    public C0669c(InterfaceC0675i interfaceC0675i, InterfaceC0673g interfaceC0673g) {
        A2.i.e(interfaceC0675i, "left");
        A2.i.e(interfaceC0673g, "element");
        this.f5370f = interfaceC0675i;
        this.f5371g = interfaceC0673g;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        A2.i.e(interfaceC0674h, "key");
        InterfaceC0673g interfaceC0673g = this.f5371g;
        InterfaceC0673g interfaceC0673gN = interfaceC0673g.n(interfaceC0674h);
        InterfaceC0675i interfaceC0675i = this.f5370f;
        if (interfaceC0673gN != null) {
            return interfaceC0675i;
        }
        InterfaceC0675i interfaceC0675iC = interfaceC0675i.c(interfaceC0674h);
        return interfaceC0675iC == interfaceC0675i ? this : interfaceC0675iC == C0676j.f5373f ? interfaceC0673g : new C0669c(interfaceC0675iC, interfaceC0673g);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i == C0676j.f5373f ? this : (InterfaceC0675i) interfaceC0675i.e(this, C0668b.f5368i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, p pVar) {
        return pVar.i(this.f5370f.e(obj, pVar), this.f5371g);
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof C0669c)) {
                return false;
            }
            C0669c c0669c = (C0669c) obj;
            c0669c.getClass();
            int i3 = 2;
            C0669c c0669c2 = c0669c;
            int i4 = 2;
            while (true) {
                InterfaceC0675i interfaceC0675i = c0669c2.f5370f;
                c0669c2 = interfaceC0675i instanceof C0669c ? (C0669c) interfaceC0675i : null;
                if (c0669c2 == null) {
                    break;
                }
                i4++;
            }
            C0669c c0669c3 = this;
            while (true) {
                InterfaceC0675i interfaceC0675i2 = c0669c3.f5370f;
                c0669c3 = interfaceC0675i2 instanceof C0669c ? (C0669c) interfaceC0675i2 : null;
                if (c0669c3 == null) {
                    break;
                }
                i3++;
            }
            if (i4 != i3) {
                return false;
            }
            C0669c c0669c4 = this;
            while (true) {
                InterfaceC0673g interfaceC0673g = c0669c4.f5371g;
                if (!A2.i.a(c0669c.n(interfaceC0673g.getKey()), interfaceC0673g)) {
                    zA = false;
                    break;
                }
                InterfaceC0675i interfaceC0675i3 = c0669c4.f5370f;
                if (!(interfaceC0675i3 instanceof C0669c)) {
                    A2.i.c(interfaceC0675i3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    InterfaceC0673g interfaceC0673g2 = (InterfaceC0673g) interfaceC0675i3;
                    zA = A2.i.a(c0669c.n(interfaceC0673g2.getKey()), interfaceC0673g2);
                    break;
                }
                c0669c4 = (C0669c) interfaceC0675i3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f5371g.hashCode() + this.f5370f.hashCode();
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        A2.i.e(interfaceC0674h, "key");
        C0669c c0669c = this;
        while (true) {
            InterfaceC0673g interfaceC0673gN = c0669c.f5371g.n(interfaceC0674h);
            if (interfaceC0673gN != null) {
                return interfaceC0673gN;
            }
            InterfaceC0675i interfaceC0675i = c0669c.f5370f;
            if (!(interfaceC0675i instanceof C0669c)) {
                return interfaceC0675i.n(interfaceC0674h);
            }
            c0669c = (C0669c) interfaceC0675i;
        }
    }

    public final String toString() {
        return "[" + ((String) e("", C0668b.f5367h)) + ']';
    }
}
