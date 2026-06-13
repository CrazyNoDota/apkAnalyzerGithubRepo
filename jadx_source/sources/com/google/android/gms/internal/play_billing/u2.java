package com.google.android.gms.internal.play_billing;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f3093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w2 f3094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x2 f3095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3096d;

    public final void finalize() {
        x2 x2Var;
        w2 w2Var = this.f3094b;
        if (w2Var != null) {
            v2 v2Var = w2Var.f3106g;
            if (!v2Var.isDone()) {
                if (t2.f3083k.C(v2Var, null, new C0247r1(new C0211f0("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f3093a)), 2)))) {
                    t2.c(v2Var);
                }
            }
        }
        if (this.f3096d || (x2Var = this.f3095c) == null) {
            return;
        }
        x2Var.h(null);
    }
}
