package I2;

import q2.C0643b;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends AbstractC0062s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f663k = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0643b f666j;

    public final void i(boolean z3) {
        long j3 = this.f664h - (z3 ? 4294967296L : 1L);
        this.f664h = j3;
        if (j3 <= 0 && this.f665i) {
            shutdown();
        }
    }

    public abstract Thread j();

    public final void k(boolean z3) {
        this.f664h = (z3 ? 4294967296L : 1L) + this.f664h;
        if (z3) {
            return;
        }
        this.f665i = true;
    }

    public abstract long l();

    public final boolean m() {
        C0643b c0643b = this.f666j;
        if (c0643b == null) {
            return false;
        }
        B b3 = (B) (c0643b.isEmpty() ? null : c0643b.removeFirst());
        if (b3 == null) {
            return false;
        }
        b3.run();
        return true;
    }

    public abstract void shutdown();
}
