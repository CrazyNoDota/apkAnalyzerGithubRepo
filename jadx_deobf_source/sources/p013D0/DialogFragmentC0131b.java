package p013D0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import p024G0.AbstractC0223o;

/* JADX INFO: renamed from: D0.b */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC0131b extends DialogFragment {

    /* JADX INFO: renamed from: f */
    public AlertDialog f199f;

    /* JADX INFO: renamed from: g */
    public DialogInterface.OnCancelListener f200g;

    /* JADX INFO: renamed from: h */
    public AlertDialog f201h;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f200g;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f199f;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f201h == null) {
            Activity activity = getActivity();
            AbstractC0223o.m636f(activity);
            this.f201h = new AlertDialog.Builder(activity).create();
        }
        return this.f201h;
    }
}
