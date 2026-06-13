package p033I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: I1.N */
/* JADX INFO: loaded from: classes.dex */
public final class C0282N extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public RunnableC0283O f591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC0283O f592b;

    public C0282N(RunnableC0283O runnableC0283O, RunnableC0283O runnableC0283O2) {
        this.f592b = runnableC0283O;
        this.f591a = runnableC0283O2;
    }

    /* JADX INFO: renamed from: a */
    public final void m730a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        this.f592b.f596f.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        try {
            RunnableC0283O runnableC0283O = this.f591a;
            if (runnableC0283O == null) {
                return;
            }
            if (runnableC0283O.m734d()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                RunnableC0283O runnableC0283O2 = this.f591a;
                runnableC0283O2.f599i.f588f.schedule(runnableC0283O2, 0L, TimeUnit.SECONDS);
                context.unregisterReceiver(this);
                this.f591a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
