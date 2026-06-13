package D0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class b extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertDialog f186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DialogInterface.OnCancelListener f187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlertDialog f188h;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f187g;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f186f;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f188h == null) {
            Activity activity = getActivity();
            G0.o.f(activity);
            this.f188h = new AlertDialog.Builder(activity).create();
        }
        return this.f188h;
    }
}
