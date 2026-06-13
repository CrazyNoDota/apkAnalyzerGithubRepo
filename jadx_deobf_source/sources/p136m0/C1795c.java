package p136m0;

import android.content.Context;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import p033I1.C0294g;
import p096b0.C1021n;

/* JADX INFO: renamed from: m0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1795c {

    /* JADX INFO: renamed from: a */
    public volatile C1801i f4968a;

    /* JADX INFO: renamed from: b */
    public final Context f4969b;

    /* JADX INFO: renamed from: c */
    public volatile C1021n f4970c;

    /* JADX INFO: renamed from: d */
    public volatile C0294g f4971d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f4972e;

    /* JADX INFO: renamed from: a */
    public final boolean m3694a() {
        Context context = this.f4969b;
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }
}
