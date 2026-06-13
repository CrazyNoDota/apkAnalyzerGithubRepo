package p;

import a.AbstractC0119a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0119a {
    @Override // a.AbstractC0119a
    public final boolean b(g gVar, C0628c c0628c) {
        C0628c c0628c2 = C0628c.f5093b;
        synchronized (gVar) {
            try {
                if (gVar.f5107g != c0628c) {
                    return false;
                }
                gVar.f5107g = c0628c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a.AbstractC0119a
    public final boolean c(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f5106f != obj) {
                    return false;
                }
                gVar.f5106f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a.AbstractC0119a
    public final boolean d(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f5108h != fVar) {
                    return false;
                }
                gVar.f5108h = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a.AbstractC0119a
    public final void n0(f fVar, f fVar2) {
        fVar.f5101b = fVar2;
    }

    @Override // a.AbstractC0119a
    public final void o0(f fVar, Thread thread) {
        fVar.f5100a = thread;
    }
}
