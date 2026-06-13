package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1216v extends AbstractC1220w {

    /* JADX INFO: renamed from: g */
    public static final C1216v f3238g = new C1216v(0);

    /* JADX INFO: renamed from: h */
    public static final C1216v f3239h = new C1216v(1);

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3240f;

    public /* synthetic */ C1216v(int i3) {
        this.f3240f = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1220w
    /* JADX INFO: renamed from: a */
    public final int mo2596a(AbstractC1220w abstractC1220w) {
        switch (this.f3240f) {
            case 0:
                return abstractC1220w == this ? 0 : 1;
            default:
                return abstractC1220w == this ? 0 : -1;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1220w
    /* JADX INFO: renamed from: b */
    public final void mo2597b(StringBuilder sb) {
        switch (this.f3240f) {
            case 0:
                throw new AssertionError();
            default:
                sb.append("(-∞");
                return;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1220w
    /* JADX INFO: renamed from: c */
    public final void mo2598c(StringBuilder sb) {
        switch (this.f3240f) {
            case 0:
                sb.append("+∞)");
                return;
            default:
                throw new AssertionError();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.f3240f) {
            case 0:
                return ((AbstractC1220w) obj) == this ? 0 : 1;
            default:
                return ((AbstractC1220w) obj) == this ? 0 : -1;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1220w
    public final int hashCode() {
        switch (this.f3240f) {
        }
        return System.identityHashCode(this);
    }

    public final String toString() {
        switch (this.f3240f) {
            case 0:
                return "+∞";
            default:
                return "-∞";
        }
    }
}
