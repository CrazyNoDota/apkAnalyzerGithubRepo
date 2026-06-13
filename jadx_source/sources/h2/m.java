package h2;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;

/* JADX INFO: loaded from: classes.dex */
public final class m extends JobServiceEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.flutter.plugins.firebase.messaging.a f3548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobParameters f3550c;

    public m(io.flutter.plugins.firebase.messaging.a aVar) {
        super(aVar);
        this.f3549b = new Object();
        this.f3548a = aVar;
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f3550c = jobParameters;
        this.f3548a.a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        AsyncTaskC0351h asyncTaskC0351h = this.f3548a.f3940h;
        if (asyncTaskC0351h != null) {
            asyncTaskC0351h.cancel(false);
        }
        synchronized (this.f3549b) {
            this.f3550c = null;
        }
        return true;
    }
}
