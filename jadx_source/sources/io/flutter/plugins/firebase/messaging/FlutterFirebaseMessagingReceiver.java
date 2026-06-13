package io.flutter.plugins.firebase.messaging;

import I1.B;
import I1.G;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.p;
import h2.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseMessagingReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f3935a = new HashMap();

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z3;
        Log.d("FLTFireMsgReceiver", "broadcast received for message");
        if (M0.a.e == null) {
            Context applicationContext = context.getApplicationContext();
            Log.d("FLTFireContextHolder", "received application context.");
            M0.a.e = applicationContext;
        }
        if (intent.getExtras() == null) {
            Log.d("FLTFireMsgReceiver", "broadcast received but intent contained no extras to process RemoteMessage. Operation cancelled.");
            return;
        }
        B b3 = new B(intent.getExtras());
        if (b3.c() != null) {
            f3935a.put(b3.b(), b3);
            G gC = G.c();
            gC.getClass();
            gC.d().edit().putString(b3.b(), new JSONObject(T2.a.I(b3)).toString()).apply();
            String strReplace = gC.d().getString("notification_ids", "") + b3.b() + ",";
            ArrayList arrayList = new ArrayList(Arrays.asList(strReplace.split(",")));
            if (arrayList.size() > 100) {
                String str = (String) arrayList.get(0);
                gC.d().edit().remove(str).apply();
                strReplace = strReplace.replace(str + ",", "");
            }
            gC.d().edit().putString("notification_ids", strReplace).apply();
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if ((keyguardManager == null || !keyguardManager.isKeyguardLocked()) && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                    if (p.f2567l == null) {
                        p.f2567l = new p();
                    }
                    p.f2567l.d(b3);
                    return;
                }
            }
        }
        Intent intent2 = new Intent(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
        intent2.putExtra("notification", b3);
        List list = FlutterFirebaseMessagingBackgroundService.f3933m;
        Bundle extras = intent2.getExtras();
        Objects.requireNonNull(extras);
        Bundle bundle = ((B) extras.get("notification")).f508a;
        String string = bundle.getString("google.original_priority");
        if (string == null) {
            string = bundle.getString("google.priority");
        }
        if ("high".equals(string)) {
            z3 = true;
        } else {
            "normal".equals(string);
            z3 = false;
        }
        ComponentName componentName = new ComponentName(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
        synchronized (a.f3936k) {
            o oVarB = a.b(context, componentName, true, 2020, z3);
            oVarB.b(2020);
            try {
                oVarB.a(intent2);
            } catch (IllegalStateException e) {
                if (!z3) {
                    throw e;
                }
                a.b(context, componentName, true, 2020, false).a(intent2);
            }
        }
    }
}
