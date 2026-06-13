package h2;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: renamed from: h2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355l implements InterfaceC0354k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobWorkItem f3546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f3547b;

    public C0355l(m mVar, JobWorkItem jobWorkItem) {
        this.f3547b = mVar;
        this.f3546a = jobWorkItem;
    }

    @Override // h2.InterfaceC0354k
    public final void a() {
        synchronized (this.f3547b.f3549b) {
            JobParameters jobParameters = this.f3547b.f3550c;
            if (jobParameters != null) {
                try {
                    jobParameters.completeWork(this.f3546a);
                } catch (IllegalArgumentException e) {
                    Log.e("JobServiceEngineImpl", "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!", e);
                } catch (SecurityException e3) {
                    Log.e("JobServiceEngineImpl", "SecurityException: Failed to run mParams.completeWork(mJobWork)!", e3);
                }
            }
        }
    }

    @Override // h2.InterfaceC0354k
    public final Intent getIntent() {
        return this.f3546a.getIntent();
    }
}
