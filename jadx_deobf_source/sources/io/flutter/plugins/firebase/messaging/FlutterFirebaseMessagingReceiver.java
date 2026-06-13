package io.flutter.plugins.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.C0979p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import p033I1.C0270B;
import p033I1.C0275G;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p119h2.AbstractC1407o;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseMessagingReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final HashMap f4115a = new HashMap();

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z3;
        Log.d("FLTFireMsgReceiver", "broadcast received for message");
        if (AbstractC0511a.f1193e == null) {
            Context applicationContext = context.getApplicationContext();
            Log.d("FLTFireContextHolder", "received application context.");
            AbstractC0511a.f1193e = applicationContext;
        }
        if (intent.getExtras() == null) {
            Log.d("FLTFireMsgReceiver", "broadcast received but intent contained no extras to process RemoteMessage. Operation cancelled.");
            return;
        }
        C0270B c0270b = new C0270B(intent.getExtras());
        if (c0270b.m684c() != null) {
            f4115a.put(c0270b.m683b(), c0270b);
            C0275G c0275gM711c = C0275G.m711c();
            c0275gM711c.getClass();
            c0275gM711c.m715d().edit().putString(c0270b.m683b(), new JSONObject(AbstractC0776a.m1415I(c0270b)).toString()).apply();
            String strReplace = c0275gM711c.m715d().getString("notification_ids", "") + c0270b.m683b() + ",";
            ArrayList arrayList = new ArrayList(Arrays.asList(strReplace.split(",")));
            if (arrayList.size() > 100) {
                String str = (String) arrayList.get(0);
                c0275gM711c.m715d().edit().remove(str).apply();
                strReplace = strReplace.replace(str + ",", "");
            }
            c0275gM711c.m715d().edit().putString("notification_ids", strReplace).apply();
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if ((keyguardManager == null || !keyguardManager.isKeyguardLocked()) && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                    if (C0979p.f2693l == null) {
                        C0979p.f2693l = new C0979p();
                    }
                    C0979p.f2693l.m2129d(c0270b);
                    return;
                }
            }
        }
        Intent intent2 = new Intent(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
        intent2.putExtra("notification", c0270b);
        List list = FlutterFirebaseMessagingBackgroundService.f4113m;
        Bundle extras = intent2.getExtras();
        Objects.requireNonNull(extras);
        Bundle bundle = ((C0270B) extras.get("notification")).f542a;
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
        synchronized (AbstractServiceC1505a.f4116k) {
            AbstractC1407o abstractC1407oM3182b = AbstractServiceC1505a.m3182b(context, componentName, true, 2020, z3);
            abstractC1407oM3182b.m3061b(2020);
            try {
                abstractC1407oM3182b.mo3056a(intent2);
            } catch (IllegalStateException e) {
                if (!z3) {
                    throw e;
                }
                AbstractServiceC1505a.m3182b(context, componentName, true, 2020, false).mo3056a(intent2);
            }
        }
    }
}
