package com.google.android.gms.internal.play_billing;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1215u2 {

    /* JADX INFO: renamed from: a */
    public Serializable f3234a;

    /* JADX INFO: renamed from: b */
    public C1223w2 f3235b;

    /* JADX INFO: renamed from: c */
    public C1227x2 f3236c;

    /* JADX INFO: renamed from: d */
    public boolean f3237d;

    public final void finalize() {
        C1227x2 c1227x2;
        C1223w2 c1223w2 = this.f3235b;
        if (c1223w2 != null) {
            C1219v2 c1219v2 = c1223w2.f3247g;
            if (!c1219v2.isDone()) {
                if (C1211t2.f3224k.mo2495C(c1219v2, null, new C1202r1(new C1153f0("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f3234a)), 2)))) {
                    C1211t2.m2584c(c1219v2);
                }
            }
        }
        if (this.f3237d || (c1227x2 = this.f3236c) == null) {
            return;
        }
        c1227x2.m2606h(null);
    }
}
