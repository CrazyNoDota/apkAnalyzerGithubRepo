package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import p003A2.AbstractC0011i;
import p009C0.C0098d;
import p024G0.C0214f;
import p095b.AbstractActivityC1001l;
import p096b0.C1021n;
import p096b0.C1022o;
import p103d.C1310f;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends AbstractActivityC1001l {

    /* JADX INFO: renamed from: A */
    public ResultReceiver f2945A;

    /* JADX INFO: renamed from: x */
    public C0098d f2946x;

    /* JADX INFO: renamed from: y */
    public C0098d f2947y;

    /* JADX INFO: renamed from: z */
    public ResultReceiver f2948z;

    @Override // p095b.AbstractActivityC1001l, p155r.AbstractActivityC2004e, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        this.f2946x = m2191i(new C0214f(11), new C1021n(this));
        this.f2947y = m2191i(new C0214f(11), new C1022o(11, this));
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f2948z = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
                return;
            } else {
                if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                    this.f2945A = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
                    return;
                }
                return;
            }
        }
        AbstractC1197q0.m2554f("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f2948z = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            C0098d c0098d = this.f2946x;
            AbstractC0011i.m26e(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            AbstractC0011i.m25d(intentSender, "pendingIntent.intentSender");
            c0098d.m417H(new C1310f(intentSender, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f2945A = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            C0098d c0098d2 = this.f2947y;
            AbstractC0011i.m26e(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            AbstractC0011i.m25d(intentSender2, "pendingIntent.intentSender");
            c0098d2.m417H(new C1310f(intentSender2, null, 0, 0));
        }
    }

    @Override // p095b.AbstractActivityC1001l, p155r.AbstractActivityC2004e, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f2948z;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f2945A;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
    }
}
