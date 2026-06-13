package I2;

/* JADX INFO: loaded from: classes.dex */
public final class F implements M {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f659f;

    public F(boolean z3) {
        this.f659f = z3;
    }

    @Override // I2.M
    public final boolean b() {
        return this.f659f;
    }

    @Override // I2.M
    public final b0 f() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f659f ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
