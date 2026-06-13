package p033I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.urllauncher.WebViewActivity;
import p098b2.C1024a;

/* JADX INFO: renamed from: I1.H */
/* JADX INFO: loaded from: classes.dex */
public final class C0276H extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f564a;

    /* JADX INFO: renamed from: b */
    public Object f565b;

    public /* synthetic */ C0276H(int i3) {
        this.f564a = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m717a() {
        switch (this.f564a) {
            case 0:
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity change received registered");
                }
                ((FirebaseMessaging) ((RunnableC0277I) this.f565b).f569i).f3422c.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                break;
            default:
                C1024a c1024a = FirebaseInstanceId.f3404j;
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    Log.d("FirebaseInstanceId", "Connectivity change received registered");
                }
                ((RunnableC0277I) this.f565b).m718a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f564a) {
            case 0:
                RunnableC0277I runnableC0277I = (RunnableC0277I) this.f565b;
                if (runnableC0277I != null && runnableC0277I.m719b()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    RunnableC0277I runnableC0277I2 = (RunnableC0277I) this.f565b;
                    ((FirebaseMessaging) runnableC0277I2.f569i).getClass();
                    FirebaseMessaging.m2957c(runnableC0277I2, 0L);
                    ((FirebaseMessaging) ((RunnableC0277I) this.f565b).f569i).f3422c.unregisterReceiver(this);
                    this.f565b = null;
                }
                break;
            case 1:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) this.f565b).finish();
                }
                break;
            default:
                RunnableC0277I runnableC0277I3 = (RunnableC0277I) this.f565b;
                if (runnableC0277I3 != null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) runnableC0277I3.m718a().getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        if (Log.isLoggable("FirebaseInstanceId", 3)) {
                            Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
                        }
                        RunnableC0277I runnableC0277I4 = (RunnableC0277I) this.f565b;
                        ((FirebaseInstanceId) runnableC0277I4.f569i).getClass();
                        FirebaseInstanceId.m2944e(runnableC0277I4, 0L);
                        ((RunnableC0277I) this.f565b).m718a().unregisterReceiver(this);
                        this.f565b = null;
                        break;
                    }
                }
                break;
        }
    }

    public C0276H(WebViewActivity webViewActivity) {
        this.f564a = 1;
        this.f565b = webViewActivity;
    }
}
