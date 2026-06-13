package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C1103Q extends AbstractC1108S {

    /* JADX INFO: renamed from: h */
    public static final C1103Q f3062h = new C1103Q(C1216v.f3239h, C1216v.f3238g);

    /* JADX INFO: renamed from: f */
    public final AbstractC1220w f3063f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1220w f3064g;

    public C1103Q(AbstractC1220w abstractC1220w, AbstractC1220w abstractC1220w2) {
        this.f3063f = abstractC1220w;
        this.f3064g = abstractC1220w2;
        if (abstractC1220w.mo2596a(abstractC1220w2) > 0 || abstractC1220w == C1216v.f3238g || abstractC1220w2 == C1216v.f3239h) {
            StringBuilder sb = new StringBuilder(16);
            abstractC1220w.mo2597b(sb);
            sb.append("..");
            abstractC1220w2.mo2598c(sb);
            throw new IllegalArgumentException("Invalid range: ".concat(sb.toString()));
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1103Q) {
            C1103Q c1103q = (C1103Q) obj;
            if (this.f3063f.equals(c1103q.f3063f) && this.f3064g.equals(c1103q.f3064g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3064g.hashCode() + (this.f3063f.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.f3063f.mo2597b(sb);
        sb.append("..");
        this.f3064g.mo2598c(sb);
        return sb.toString();
    }
}
