package I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class N extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O f555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f556b;

    public N(O o3, O o4) {
        this.f556b = o3;
        this.f555a = o4;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        this.f556b.f560f.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        try {
            O o3 = this.f555a;
            if (o3 == null) {
                return;
            }
            if (o3.d()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                O o4 = this.f555a;
                o4.f563i.f552f.schedule(o4, 0L, TimeUnit.SECONDS);
                context.unregisterReceiver(this);
                this.f555a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
