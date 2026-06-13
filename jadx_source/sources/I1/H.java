package I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import b2.C0184a;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.urllauncher.WebViewActivity;

/* JADX INFO: loaded from: classes.dex */
public final class H extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f531b;

    public /* synthetic */ H(int i3) {
        this.f530a = i3;
    }

    public void a() {
        switch (this.f530a) {
            case 0:
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity change received registered");
                }
                ((FirebaseMessaging) ((I) this.f531b).f535i).f3274c.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                break;
            default:
                C0184a c0184a = FirebaseInstanceId.f3257j;
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    Log.d("FirebaseInstanceId", "Connectivity change received registered");
                }
                ((I) this.f531b).a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f530a) {
            case 0:
                I i3 = (I) this.f531b;
                if (i3 != null && i3.b()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    I i4 = (I) this.f531b;
                    ((FirebaseMessaging) i4.f535i).getClass();
                    FirebaseMessaging.c(i4, 0L);
                    ((FirebaseMessaging) ((I) this.f531b).f535i).f3274c.unregisterReceiver(this);
                    this.f531b = null;
                }
                break;
            case 1:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) this.f531b).finish();
                }
                break;
            default:
                I i5 = (I) this.f531b;
                if (i5 != null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) i5.a().getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        if (Log.isLoggable("FirebaseInstanceId", 3)) {
                            Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
                        }
                        I i6 = (I) this.f531b;
                        ((FirebaseInstanceId) i6.f535i).getClass();
                        FirebaseInstanceId.e(i6, 0L);
                        ((I) this.f531b).a().unregisterReceiver(this);
                        this.f531b = null;
                        break;
                    }
                }
                break;
        }
    }

    public H(WebViewActivity webViewActivity) {
        this.f530a = 1;
        this.f531b = webViewActivity;
    }
}
