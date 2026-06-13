package p136m0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractC1142c1;
import com.google.android.gms.internal.play_billing.AbstractC1154f1;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1063C1;
import com.google.android.gms.internal.play_billing.C1110S1;
import p069S1.C0705d;
import p098b2.C1024a;

/* JADX INFO: renamed from: m0.I */
/* JADX INFO: loaded from: classes.dex */
public final class C1791I extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f4958a;

    /* JADX INFO: renamed from: b */
    public final boolean f4959b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0705d f4960c;

    public C1791I(C0705d c0705d, boolean z3) {
        this.f4960c = c0705d;
        this.f4959b = z3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3691a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f4958a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f4959b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f4958a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m3692b(Context context) {
        if (!this.f4958a) {
            AbstractC1197q0.m2555g("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f4958a = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3693c(Bundle bundle, C1800h c1800h, int i3) {
        AbstractC1142c1 abstractC1142c1M2488r;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") == null) {
                ((C1024a) this.f4960c.f1719e).m2219A(AbstractC1788F.m3687b(23, i3, c1800h));
                return;
            }
            C1024a c1024a = (C1024a) this.f4960c.f1719e;
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i4 = AbstractC1142c1.f3131a;
            synchronized (AbstractC1142c1.class) {
                int i5 = AbstractC1142c1.f3131a;
                C1063C1 c1063c1 = C1063C1.f2997c;
                abstractC1142c1M2488r = AbstractC1154f1.m2488r();
                int i6 = AbstractC1142c1.f3131a;
            }
            c1024a.m2219A(C1110S1.m2386n(byteArray, abstractC1142c1M2488r));
        } catch (Throwable unused) {
            AbstractC1197q0.m2555g("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r12, android.content.Intent r13) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136m0.C1791I.onReceive(android.content.Context, android.content.Intent):void");
    }
}
