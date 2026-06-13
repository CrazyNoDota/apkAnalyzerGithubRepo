package D0;

import F0.x;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import r.C0658g;
import r.C0662k;
import r.C0664m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f192b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f193c = new d();

    public static AlertDialog d(Activity activity, int i3, G0.k kVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i3 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(G0.j.b(activity, i3));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i3 != 1 ? i3 != 2 ? i3 != 3 ? resources.getString(R.string.ok) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_enable_button) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_update_button) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, kVar);
        }
        String strC = G0.j.c(activity, i3);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", A2.h.j("Creating dialog for Google Play services availability issue. ConnectionResult=", i3), new IllegalArgumentException());
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        b bVar = new b();
        G0.o.g(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        bVar.f186f = alertDialog;
        if (onCancelListener != null) {
            bVar.f187g = onCancelListener;
        }
        bVar.show(fragmentManager, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i3, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogD = d(googleApiActivity, i3, new G0.k(super.a(i3, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogD == null) {
            return;
        }
        e(googleApiActivity, alertDialogD, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Context context, int i3, PendingIntent pendingIntent) {
        int i4;
        Log.w("GoogleApiAvailability", A2.h.i(i3, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i3 == 18) {
            new i(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i3 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i3 == 6 ? G0.j.e(context, "common_google_play_services_resolution_required_title") : G0.j.c(context, i3);
        if (strE == null) {
            strE = context.getResources().getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i3 == 6 || i3 == 19) ? G0.j.d(context, "common_google_play_services_resolution_required_text", G0.j.a(context)) : G0.j.b(context, i3);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        G0.o.f(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C0664m c0664m = new C0664m(context, null);
        c0664m.f5312m = true;
        c0664m.f5318s.flags |= 16;
        c0664m.e = C0664m.b(strE);
        C0662k c0662k = new C0662k();
        c0662k.f5300b = C0664m.b(strD);
        c0664m.d(c0662k);
        PackageManager packageManager = context.getPackageManager();
        if (K0.b.f955b == null) {
            K0.b.f955b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (K0.b.f955b.booleanValue()) {
            c0664m.f5318s.icon = context.getApplicationInfo().icon;
            c0664m.f5309j = 2;
            if (K0.b.c(context)) {
                c0664m.f5302b.add(new C0658g(resources.getString(kz.oigroup.sapar.R.string.common_open_on_phone), pendingIntent));
            } else {
                c0664m.f5306g = pendingIntent;
            }
        } else {
            c0664m.f5318s.icon = R.drawable.stat_sys_warning;
            c0664m.f5318s.tickerText = C0664m.b(resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_ticker));
            c0664m.f5318s.when = System.currentTimeMillis();
            c0664m.f5306g = pendingIntent;
            c0664m.f5305f = C0664m.b(strD);
        }
        if (K0.b.b()) {
            if (!K0.b.b()) {
                throw new IllegalStateException();
            }
            synchronized (f192b) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(C.d.e(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            c0664m.f5316q = "com.google.android.gms.availability";
        }
        Notification notificationA = c0664m.a();
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            f.f195a.set(false);
            i4 = 10436;
        } else {
            i4 = 39789;
        }
        notificationManager.notify(i4, notificationA);
    }

    public final void g(Activity activity, x xVar, int i3, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i3, new G0.k(super.a(i3, activity, "d"), xVar, 1), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
