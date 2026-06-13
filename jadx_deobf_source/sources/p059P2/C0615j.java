package p059P2;

import p034I2.AbstractC0374w;

/* JADX INFO: renamed from: P2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0615j extends AbstractRunnableC0613h {

    /* JADX INFO: renamed from: h */
    public final Runnable f1429h;

    public C0615j(Runnable runnable, long j3, C0614i c0614i) {
        super(j3, c0614i);
        this.f1429h = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1429h.run();
        } finally {
            this.f1427g.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f1429h;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0374w.m870b(runnable));
        sb.append(", ");
        sb.append(this.f1426f);
        sb.append(", ");
        sb.append(this.f1427g);
        sb.append(']');
        return sb.toString();
    }
}
