package p041K2;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: K2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0455g extends C0456h {

    /* JADX INFO: renamed from: a */
    public final Throwable f1053a;

    public C0455g(Throwable th) {
        this.f1053a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0455g) {
            if (AbstractC0011i.m22a(this.f1053a, ((C0455g) obj).f1053a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f1053a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p041K2.C0456h
    public final String toString() {
        return "Closed(" + this.f1053a + ')';
    }
}
