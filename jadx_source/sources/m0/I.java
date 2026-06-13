package m0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import b2.C0184a;
import com.google.android.gms.internal.play_billing.AbstractC0203c1;
import com.google.android.gms.internal.play_billing.AbstractC0212f1;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C1;
import com.google.android.gms.internal.play_billing.S1;

/* JADX INFO: loaded from: classes.dex */
public final class I extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S1.d f4740c;

    public I(S1.d dVar, boolean z3) {
        this.f4740c = dVar;
        this.f4739b = z3;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f4738a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f4739b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f4738a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context) {
        if (!this.f4738a) {
            AbstractC0244q0.g("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f4738a = false;
        }
    }

    public final void c(Bundle bundle, C0547h c0547h, int i3) {
        AbstractC0203c1 abstractC0203c1R;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") == null) {
                ((C0184a) this.f4740c.e).A(F.b(23, i3, c0547h));
                return;
            }
            C0184a c0184a = (C0184a) this.f4740c.e;
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i4 = AbstractC0203c1.f2990a;
            synchronized (AbstractC0203c1.class) {
                int i5 = AbstractC0203c1.f2990a;
                C1 c12 = C1.f2859c;
                abstractC0203c1R = AbstractC0212f1.r();
                int i6 = AbstractC0203c1.f2990a;
            }
            c0184a.A(S1.n(byteArray, abstractC0203c1R));
        } catch (Throwable unused) {
            AbstractC0244q0.g("BillingBroadcastManager", "Failed parsing Api failure.");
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
        throw new UnsupportedOperationException("Method not decompiled: m0.I.onReceive(android.content.Context, android.content.Intent):void");
    }
}
