package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0208e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0208e0 f2994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0208e0 f2995d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RuntimeException f2997b;

    static {
        if (AbstractC0241p0.f3050i) {
            f2995d = null;
            f2994c = null;
        } else {
            f2995d = new C0208e0(false, null);
            f2994c = new C0208e0(true, null);
        }
    }

    public C0208e0(boolean z3, RuntimeException runtimeException) {
        this.f2996a = z3;
        this.f2997b = runtimeException;
    }
}
