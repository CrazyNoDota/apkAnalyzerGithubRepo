package p024G0;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import p021F0.FragmentC0189x;

/* JADX INFO: renamed from: G0.k */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0219k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f419a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f420b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f421c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0219k(Intent intent, Object obj, int i3) {
        this.f419a = i3;
        this.f420b = intent;
        this.f421c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m626a() {
        switch (this.f419a) {
            case 0:
                Intent intent = this.f420b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f421c).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.f420b;
                if (intent2 != null) {
                    ((FragmentC0189x) this.f421c).startActivityForResult(intent2, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        try {
            try {
                m626a();
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
