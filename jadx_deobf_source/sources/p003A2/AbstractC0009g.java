package p003A2;

import p022F2.InterfaceC0190a;
import p128k.AbstractC1664d0;
import p150p2.InterfaceC1942a;

/* JADX INFO: renamed from: A2.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0009g extends AbstractC0005c implements InterfaceC0008f, InterfaceC0190a, InterfaceC1942a {

    /* JADX INFO: renamed from: l */
    public final int f13l;

    /* JADX INFO: renamed from: m */
    public final int f14m;

    public AbstractC0009g(int i3, Class cls, String str, String str2, int i4) {
        this(i3, C0004b.f2f, cls, str, str2, i4);
    }

    @Override // p003A2.AbstractC0005c
    /* JADX INFO: renamed from: b */
    public final InterfaceC0190a mo1b() {
        AbstractC0020r.f23a.getClass();
        return this;
    }

    @Override // p003A2.InterfaceC0008f
    /* JADX INFO: renamed from: d */
    public final int mo5d() {
        return this.f13l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0009g) {
            AbstractC0009g abstractC0009g = (AbstractC0009g) obj;
            return this.f6i.equals(abstractC0009g.f6i) && this.f7j.equals(abstractC0009g.f7j) && this.f14m == abstractC0009g.f14m && this.f13l == abstractC0009g.f13l && this.f4g.equals(abstractC0009g.f4g) && m2c().equals(abstractC0009g.m2c());
        }
        if (!(obj instanceof AbstractC0009g)) {
            return false;
        }
        InterfaceC0190a interfaceC0190a = this.f3f;
        if (interfaceC0190a == null) {
            mo1b();
            this.f3f = this;
            interfaceC0190a = this;
        }
        return obj.equals(interfaceC0190a);
    }

    public final int hashCode() {
        m2c();
        return this.f7j.hashCode() + ((this.f6i.hashCode() + (m2c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC0190a interfaceC0190a = this.f3f;
        if (interfaceC0190a == null) {
            mo1b();
            this.f3f = this;
            interfaceC0190a = this;
        }
        if (interfaceC0190a != this) {
            return interfaceC0190a.toString();
        }
        String str = this.f6i;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC1664d0.m3552b("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC0009g(int i3, Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f13l = i3;
        this.f14m = 0;
    }
}
