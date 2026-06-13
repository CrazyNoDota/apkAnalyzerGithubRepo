package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends S {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Q f2922h = new Q(C0257v.f3098h, C0257v.f3097g);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0260w f2923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0260w f2924g;

    public Q(AbstractC0260w abstractC0260w, AbstractC0260w abstractC0260w2) {
        this.f2923f = abstractC0260w;
        this.f2924g = abstractC0260w2;
        if (abstractC0260w.a(abstractC0260w2) > 0 || abstractC0260w == C0257v.f3097g || abstractC0260w2 == C0257v.f3098h) {
            StringBuilder sb = new StringBuilder(16);
            abstractC0260w.b(sb);
            sb.append("..");
            abstractC0260w2.c(sb);
            throw new IllegalArgumentException("Invalid range: ".concat(sb.toString()));
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Q) {
            Q q3 = (Q) obj;
            if (this.f2923f.equals(q3.f2923f) && this.f2924g.equals(q3.f2924g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2924g.hashCode() + (this.f2923f.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.f2923f.b(sb);
        sb.append("..");
        this.f2924g.c(sb);
        return sb.toString();
    }
}
