package I2;

import r2.AbstractC0667a;
import r2.C0671e;
import r2.C0676j;
import r2.InterfaceC0672f;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: I2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0062s extends AbstractC0667a implements InterfaceC0672f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f723g = new r(C0671e.f5372f, C0061q.f720g);

    public AbstractC0062s() {
        super(C0671e.f5372f);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [A2.j, z2.l] */
    @Override // r2.AbstractC0667a, r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        A2.i.e(interfaceC0674h, "key");
        boolean z3 = interfaceC0674h instanceof r;
        C0676j c0676j = C0676j.f5373f;
        if (z3) {
            r rVar = (r) interfaceC0674h;
            InterfaceC0674h interfaceC0674h2 = this.f5366f;
            if ((interfaceC0674h2 == rVar || rVar.f722g == interfaceC0674h2) && ((InterfaceC0673g) rVar.f721f.j(this)) != null) {
                return c0676j;
            }
        } else if (C0671e.f5372f == interfaceC0674h) {
            return c0676j;
        }
        return this;
    }

    public abstract void g(InterfaceC0675i interfaceC0675i, Runnable runnable);

    public boolean h() {
        return !(this instanceof j0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [A2.j, z2.l] */
    @Override // r2.AbstractC0667a, r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        InterfaceC0673g interfaceC0673g;
        A2.i.e(interfaceC0674h, "key");
        if (!(interfaceC0674h instanceof r)) {
            if (C0671e.f5372f == interfaceC0674h) {
                return this;
            }
            return null;
        }
        r rVar = (r) interfaceC0674h;
        InterfaceC0674h interfaceC0674h2 = this.f5366f;
        if ((interfaceC0674h2 == rVar || rVar.f722g == interfaceC0674h2) && (interfaceC0673g = (InterfaceC0673g) rVar.f721f.j(this)) != null) {
            return interfaceC0673g;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0066w.b(this);
    }
}
