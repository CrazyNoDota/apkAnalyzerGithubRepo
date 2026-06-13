package I1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f532f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PowerManager.WakeLock f534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f535i;

    public I(FirebaseInstanceId firebaseInstanceId, long j3) {
        z1.b.a();
        this.f535i = firebaseInstanceId;
        this.f533g = j3;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f534h = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public Context a() {
        m1.g gVar = ((FirebaseInstanceId) this.f535i).f3261b;
        gVar.a();
        return gVar.f4863a;
    }

    public boolean b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.f535i).f3274c.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean c() throws IOException {
        switch (this.f532f) {
            case 0:
                try {
                    if (((FirebaseMessaging) this.f535i).a() == null) {
                        Log.e("FirebaseMessaging", "Token retrieval failed: null");
                        return false;
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Token successfully retrieved");
                    }
                    return true;
                } catch (IOException e) {
                    String message = e.getMessage();
                    if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                        if (e.getMessage() != null) {
                            throw e;
                        }
                        Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                        return false;
                    }
                    Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
                    return false;
                } catch (SecurityException unused) {
                    Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
                    return false;
                }
            default:
                FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f535i;
                if (!firebaseInstanceId.l(firebaseInstanceId.i(x.c(firebaseInstanceId.f3261b), "*"))) {
                    return true;
                }
                try {
                } catch (IOException e3) {
                    String message2 = e3.getMessage();
                    if ("SERVICE_NOT_AVAILABLE".equals(message2) || "INTERNAL_SERVER_ERROR".equals(message2) || "InternalServerError".equals(message2)) {
                        String message3 = e3.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message3).length() + 52);
                        sb.append("Token retrieval failed: ");
                        sb.append(message3);
                        sb.append(". Will retry token retrieval");
                        Log.w("FirebaseInstanceId", sb.toString());
                    } else {
                        if (e3.getMessage() != null) {
                            throw e3;
                        }
                        Log.w("FirebaseInstanceId", "Token retrieval failed without exception message. Will retry token retrieval");
                    }
                } catch (SecurityException unused2) {
                    Log.w("FirebaseInstanceId", "Token retrieval failed with SecurityException. Will retry token retrieval");
                }
                if (firebaseInstanceId.c() == null) {
                    Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                    return false;
                }
                if (!Log.isLoggable("FirebaseInstanceId", 3)) {
                    return true;
                }
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
                return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[Catch: all -> 0x008a, IOException -> 0x008c, TRY_ENTER, TryCatch #11 {IOException -> 0x008c, blocks: (B:8:0x001d, B:11:0x0021, B:12:0x0022, B:14:0x0028, B:16:0x002b, B:22:0x0041, B:23:0x0042, B:25:0x0050, B:27:0x005e, B:30:0x0066, B:35:0x0070, B:43:0x008e, B:45:0x0094, B:47:0x0097, B:51:0x009b, B:52:0x009c, B:58:0x00b2), top: B:149:0x001d, outer: #6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.I.run():void");
    }

    public I(FirebaseMessaging firebaseMessaging, long j3) {
        new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new L0.a("firebase-iid-executor"));
        this.f535i = firebaseMessaging;
        this.f533g = j3;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f3274c.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f534h = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }
}
