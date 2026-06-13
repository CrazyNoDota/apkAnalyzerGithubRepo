package com.google.android.gms.internal.play_billing;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1219v2 extends C1211t2 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1223w2 f3244m;

    public C1219v2(C1223w2 c1223w2) {
        this.f3244m = c1223w2;
    }

    @Override // com.google.android.gms.internal.play_billing.C1211t2
    /* JADX INFO: renamed from: b */
    public final String mo2587b() {
        C1215u2 c1215u2 = (C1215u2) this.f3244m.f3246f.get();
        return c1215u2 == null ? "Completer object has been garbage collected, future will fail soon" : AbstractC1664d0.m3552b("tag=[", String.valueOf(c1215u2.f3234a), "]");
    }
}
