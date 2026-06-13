package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import p013D0.C0130a;
import p013D0.C0133d;
import p021F0.C0169d;
import p024G0.AbstractC0223o;
import p054O0.HandlerC0599e;
import p128k.AbstractC1664d0;

/* JADX INFO: loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f2957g = 0;

    /* JADX INFO: renamed from: f */
    public int f2958f = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        super.onActivityResult(i3, i4, intent);
        if (i3 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f2958f = 0;
            setResult(i4, intent);
            if (booleanExtra) {
                C0169d c0169dM544d = C0169d.m544d(this);
                if (i4 == -1) {
                    HandlerC0599e handlerC0599e = c0169dM544d.f298m;
                    handlerC0599e.sendMessage(handlerC0599e.obtainMessage(3));
                } else if (i4 == 0) {
                    c0169dM544d.m547e(new C0130a(13, null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i3 == 2) {
            this.f2958f = 0;
            setResult(i4, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f2958f = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f2958f = bundle.getInt("resolution");
        }
        if (this.f2958f != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                Log.e("GoogleApiActivity", "Activity started without extras");
                finish();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get("error_code");
            if (pendingIntent == null && num == null) {
                Log.e("GoogleApiActivity", "Activity started without resolution");
                finish();
                return;
            }
            if (pendingIntent == null) {
                AbstractC0223o.m636f(num);
                C0133d.f206c.m483c(this, num.intValue(), this);
                this.f2958f = 1;
                return;
            }
            try {
                startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                this.f2958f = 1;
            } catch (ActivityNotFoundException e) {
                if (extras.getBoolean("notify_manager", true)) {
                    C0169d.m544d(this).m547e(new C0130a(22, null), getIntent().getIntExtra("failing_client_id", -1));
                } else {
                    String strM3552b = AbstractC1664d0.m3552b("Activity not found while launching ", pendingIntent.toString(), ".");
                    if (Build.FINGERPRINT.contains("generic")) {
                        strM3552b = strM3552b.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                    }
                    Log.e("GoogleApiActivity", strM3552b, e);
                }
                this.f2958f = 1;
                finish();
            } catch (IntentSender.SendIntentException e3) {
                Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e3);
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f2958f);
        super.onSaveInstanceState(bundle);
    }
}
