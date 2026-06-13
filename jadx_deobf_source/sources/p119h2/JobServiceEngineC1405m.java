package p119h2;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import io.flutter.plugins.firebase.messaging.AbstractServiceC1505a;

/* JADX INFO: renamed from: h2.m */
/* JADX INFO: loaded from: classes.dex */
public final class JobServiceEngineC1405m extends JobServiceEngine {

    /* JADX INFO: renamed from: a */
    public final AbstractServiceC1505a f3704a;

    /* JADX INFO: renamed from: b */
    public final Object f3705b;

    /* JADX INFO: renamed from: c */
    public JobParameters f3706c;

    public JobServiceEngineC1405m(AbstractServiceC1505a abstractServiceC1505a) {
        super(abstractServiceC1505a);
        this.f3705b = new Object();
        this.f3704a = abstractServiceC1505a;
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f3706c = jobParameters;
        this.f3704a.m3183a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        AsyncTaskC1400h asyncTaskC1400h = this.f3704a.f4120h;
        if (asyncTaskC1400h != null) {
            asyncTaskC1400h.cancel(false);
        }
        synchronized (this.f3705b) {
            this.f3706c = null;
        }
        return true;
    }
}
