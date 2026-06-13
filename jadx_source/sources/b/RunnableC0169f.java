package b;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: renamed from: b.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0169f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f2706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0170g f2707h;

    public RunnableC0169f(C0170g c0170g, int i3, IntentSender.SendIntentException sendIntentException) {
        this.f2707h = c0170g;
        this.f2705f = i3;
        this.f2706g = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2707h.a(this.f2705f, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f2706g));
    }
}
