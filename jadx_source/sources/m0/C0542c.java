package m0;

import I1.C0032g;
import android.content.Context;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;

/* JADX INFO: renamed from: m0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0542c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile C0548i f4748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile b0.n f4750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C0032g f4751d;
    public volatile boolean e;

    public final boolean a() {
        Context context = this.f4749b;
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            AbstractC0244q0.h("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }
}
