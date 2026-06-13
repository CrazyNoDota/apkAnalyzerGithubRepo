package p013D0;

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
import p003A2.AbstractC0010h;
import p008C.AbstractC0080d;
import p021F0.FragmentC0189x;
import p024G0.AbstractC0218j;
import p024G0.AbstractC0223o;
import p024G0.DialogInterfaceOnClickListenerC0219k;
import p039K0.AbstractC0443b;
import p155r.C2006g;
import p155r.C2010k;
import p155r.C2012m;

/* JADX INFO: renamed from: D0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0133d extends AbstractC0134e {

    /* JADX INFO: renamed from: b */
    public static final Object f205b = new Object();

    /* JADX INFO: renamed from: c */
    public static final C0133d f206c = new C0133d();

    /* JADX INFO: renamed from: d */
    public static AlertDialog m481d(Activity activity, int i3, DialogInterfaceOnClickListenerC0219k dialogInterfaceOnClickListenerC0219k, DialogInterface.OnCancelListener onCancelListener) {
        if (i3 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC0218j.m622b(activity, i3));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i3 != 1 ? i3 != 2 ? i3 != 3 ? resources.getString(R.string.ok) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_enable_button) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_update_button) : resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, dialogInterfaceOnClickListenerC0219k);
        }
        String strM623c = AbstractC0218j.m623c(activity, i3);
        if (strM623c != null) {
            builder.setTitle(strM623c);
        }
        Log.w("GoogleApiAvailability", AbstractC0010h.m15j("Creating dialog for Google Play services availability issue. ConnectionResult=", i3), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: e */
    public static void m482e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC0131b dialogFragmentC0131b = new DialogFragmentC0131b();
        AbstractC0223o.m637g(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC0131b.f199f = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC0131b.f200g = onCancelListener;
        }
        dialogFragmentC0131b.show(fragmentManager, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m483c(GoogleApiActivity googleApiActivity, int i3, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM481d = m481d(googleApiActivity, i3, new DialogInterfaceOnClickListenerC0219k(super.m486a(i3, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogM481d == null) {
            return;
        }
        m482e(googleApiActivity, alertDialogM481d, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: f */
    public final void m484f(Context context, int i3, PendingIntent pendingIntent) {
        int i4;
        Log.w("GoogleApiAvailability", AbstractC0010h.m14i(i3, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i3 == 18) {
            new HandlerC0138i(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i3 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM625e = i3 == 6 ? AbstractC0218j.m625e(context, "common_google_play_services_resolution_required_title") : AbstractC0218j.m623c(context, i3);
        if (strM625e == null) {
            strM625e = context.getResources().getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_ticker);
        }
        String strM624d = (i3 == 6 || i3 == 19) ? AbstractC0218j.m624d(context, "common_google_play_services_resolution_required_text", AbstractC0218j.m621a(context)) : AbstractC0218j.m622b(context, i3);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        AbstractC0223o.m636f(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C2012m c2012m = new C2012m(context, null);
        c2012m.f5561m = true;
        c2012m.f5567s.flags |= 16;
        c2012m.f5553e = C2012m.m3846b(strM625e);
        C2010k c2010k = new C2010k();
        c2010k.f5548b = C2012m.m3846b(strM624d);
        c2012m.m3849d(c2010k);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC0443b.f999b == null) {
            AbstractC0443b.f999b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC0443b.f999b.booleanValue()) {
            c2012m.f5567s.icon = context.getApplicationInfo().icon;
            c2012m.f5558j = 2;
            if (AbstractC0443b.m913c(context)) {
                c2012m.f5550b.add(new C2006g(resources.getString(kz.oigroup.sapar.R.string.common_open_on_phone), pendingIntent));
            } else {
                c2012m.f5555g = pendingIntent;
            }
        } else {
            c2012m.f5567s.icon = R.drawable.stat_sys_warning;
            c2012m.f5567s.tickerText = C2012m.m3846b(resources.getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_ticker));
            c2012m.f5567s.when = System.currentTimeMillis();
            c2012m.f5555g = pendingIntent;
            c2012m.f5554f = C2012m.m3846b(strM624d);
        }
        if (AbstractC0443b.m912b()) {
            if (!AbstractC0443b.m912b()) {
                throw new IllegalStateException();
            }
            synchronized (f205b) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(kz.oigroup.sapar.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(AbstractC0080d.m324e(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            c2012m.f5565q = "com.google.android.gms.availability";
        }
        Notification notificationM3847a = c2012m.m3847a();
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            AbstractC0135f.f208a.set(false);
            i4 = 10436;
        } else {
            i4 = 39789;
        }
        notificationManager.notify(i4, notificationM3847a);
    }

    /* JADX INFO: renamed from: g */
    public final void m485g(Activity activity, FragmentC0189x fragmentC0189x, int i3, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM481d = m481d(activity, i3, new DialogInterfaceOnClickListenerC0219k(super.m486a(i3, activity, "d"), fragmentC0189x, 1), onCancelListener);
        if (alertDialogM481d == null) {
            return;
        }
        m482e(activity, alertDialogM481d, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
