package p095b;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: renamed from: b.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0995f implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2837f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ IntentSender.SendIntentException f2838g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0996g f2839h;

    public RunnableC0995f(C0996g c0996g, int i3, IntentSender.SendIntentException sendIntentException) {
        this.f2839h = c0996g;
        this.f2837f = i3;
        this.f2838g = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2839h.m2183a(this.f2837f, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f2838g));
    }
}
