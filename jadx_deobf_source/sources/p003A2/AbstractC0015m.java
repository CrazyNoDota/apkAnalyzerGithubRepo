package p003A2;

import p022F2.InterfaceC0190a;
import p022F2.InterfaceC0192c;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: A2.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0015m extends AbstractC0005c implements InterfaceC0192c {

    /* JADX INFO: renamed from: l */
    public final boolean f18l;

    public AbstractC0015m(Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, true);
        this.f18l = false;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC0190a m33e() {
        if (this.f18l) {
            return this;
        }
        InterfaceC0190a interfaceC0190a = this.f3f;
        if (interfaceC0190a != null) {
            return interfaceC0190a;
        }
        InterfaceC0190a interfaceC0190aMo1b = mo1b();
        this.f3f = interfaceC0190aMo1b;
        return interfaceC0190aMo1b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0015m) {
            AbstractC0015m abstractC0015m = (AbstractC0015m) obj;
            return m2c().equals(abstractC0015m.m2c()) && this.f6i.equals(abstractC0015m.f6i) && this.f7j.equals(abstractC0015m.f7j) && this.f4g.equals(abstractC0015m.f4g);
        }
        if (obj instanceof InterfaceC0192c) {
            return obj.equals(m33e());
        }
        return false;
    }

    public final int hashCode() {
        return this.f7j.hashCode() + ((this.f6i.hashCode() + (m2c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC0190a interfaceC0190aM33e = m33e();
        return interfaceC0190aM33e != this ? interfaceC0190aM33e.toString() : AbstractC1664d0.m3553c(new StringBuilder("property "), this.f6i, " (Kotlin reflection is not available)");
    }
}
