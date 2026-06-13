package p136m0;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC1152f;
import com.google.android.gms.internal.play_billing.C1211t2;
import com.google.android.gms.internal.play_billing.C1215u2;
import com.google.android.gms.internal.play_billing.C1219v2;
import com.google.android.gms.internal.play_billing.C1223w2;
import p054O0.AbstractBinderC0595a;

/* JADX INFO: renamed from: m0.z */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1818z extends AbstractBinderC0595a {

    /* JADX INFO: renamed from: b */
    public final C1215u2 f5074b;

    public BinderC1818z(C1215u2 c1215u2) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 2);
        this.f5074b = c1215u2;
    }

    @Override // p054O0.AbstractBinderC0595a
    /* JADX INFO: renamed from: e */
    public final boolean mo1138e(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 != 1) {
            return false;
        }
        int i4 = parcel.readInt();
        AbstractC1152f.m2460b(parcel);
        Integer numValueOf = Integer.valueOf(i4);
        C1215u2 c1215u2 = this.f5074b;
        c1215u2.f3237d = true;
        C1223w2 c1223w2 = c1215u2.f3235b;
        if (c1223w2 != null) {
            C1219v2 c1219v2 = c1223w2.f3247g;
            c1219v2.getClass();
            if (C1211t2.f3224k.mo2495C(c1219v2, null, numValueOf)) {
                C1211t2.m2584c(c1219v2);
                c1215u2.f3234a = null;
                c1215u2.f3235b = null;
                c1215u2.f3236c = null;
            }
        }
        return true;
    }
}
