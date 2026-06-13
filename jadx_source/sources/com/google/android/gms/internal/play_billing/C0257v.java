package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0257v extends AbstractC0260w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0257v f3097g = new C0257v(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0257v f3098h = new C0257v(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3099f;

    public /* synthetic */ C0257v(int i3) {
        this.f3099f = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0260w
    public final int a(AbstractC0260w abstractC0260w) {
        switch (this.f3099f) {
            case 0:
                return abstractC0260w == this ? 0 : 1;
            default:
                return abstractC0260w == this ? 0 : -1;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0260w
    public final void b(StringBuilder sb) {
        switch (this.f3099f) {
            case 0:
                throw new AssertionError();
            default:
                sb.append("(-∞");
                return;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0260w
    public final void c(StringBuilder sb) {
        switch (this.f3099f) {
            case 0:
                sb.append("+∞)");
                return;
            default:
                throw new AssertionError();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.f3099f) {
            case 0:
                return ((AbstractC0260w) obj) == this ? 0 : 1;
            default:
                return ((AbstractC0260w) obj) == this ? 0 : -1;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0260w
    public final int hashCode() {
        switch (this.f3099f) {
        }
        return System.identityHashCode(this);
    }

    public final String toString() {
        switch (this.f3099f) {
            case 0:
                return "+∞";
            default:
                return "-∞";
        }
    }
}
