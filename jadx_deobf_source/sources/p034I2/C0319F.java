package p034I2;

/* JADX INFO: renamed from: I2.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0319F implements InterfaceC0326M {

    /* JADX INFO: renamed from: f */
    public final boolean f699f;

    public C0319F(boolean z3) {
        this.f699f = z3;
    }

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: b */
    public final boolean mo779b() {
        return this.f699f;
    }

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: f */
    public final C0342b0 mo780f() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f699f ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
