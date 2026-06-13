package P2;

import I2.AbstractC0066w;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f1375h;

    public j(Runnable runnable, long j3, i iVar) {
        super(j3, iVar);
        this.f1375h = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1375h.run();
        } finally {
            this.f1373g.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f1375h;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0066w.b(runnable));
        sb.append(", ");
        sb.append(this.f1372f);
        sb.append(", ");
        sb.append(this.f1373g);
        sb.append(']');
        return sb.toString();
    }
}
