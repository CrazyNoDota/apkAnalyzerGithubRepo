package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f2562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2564c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f2565d;

    public o(p pVar, q qVar) {
        this.f2565d = pVar;
        this.f2562a = qVar;
    }

    public final void a(boolean z3) {
        if (z3 == this.f2563b) {
            return;
        }
        this.f2563b = z3;
        int i3 = z3 ? 1 : -1;
        p pVar = this.f2565d;
        int i4 = pVar.f2571c;
        pVar.f2571c = i3 + i4;
        if (!pVar.f2572d) {
            pVar.f2572d = true;
            while (true) {
                try {
                    int i5 = pVar.f2571c;
                    if (i4 == i5) {
                        break;
                    } else {
                        i4 = i5;
                    }
                } finally {
                    pVar.f2572d = false;
                }
            }
        }
        if (this.f2563b) {
            pVar.b(this);
        }
    }
}
