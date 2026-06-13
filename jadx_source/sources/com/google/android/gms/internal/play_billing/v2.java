package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class v2 extends t2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w2 f3103m;

    public v2(w2 w2Var) {
        this.f3103m = w2Var;
    }

    @Override // com.google.android.gms.internal.play_billing.t2
    public final String b() {
        u2 u2Var = (u2) this.f3103m.f3105f.get();
        return u2Var == null ? "Completer object has been garbage collected, future will fail soon" : k.d0.b("tag=[", String.valueOf(u2Var.f3093a), "]");
    }
}
