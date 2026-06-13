package p119h2;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: renamed from: h2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1404l implements InterfaceC1403k {

    /* JADX INFO: renamed from: a */
    public final JobWorkItem f3702a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JobServiceEngineC1405m f3703b;

    public C1404l(JobServiceEngineC1405m jobServiceEngineC1405m, JobWorkItem jobWorkItem) {
        this.f3703b = jobServiceEngineC1405m;
        this.f3702a = jobWorkItem;
    }

    @Override // p119h2.InterfaceC1403k
    /* JADX INFO: renamed from: a */
    public final void mo3060a() {
        synchronized (this.f3703b.f3705b) {
            JobParameters jobParameters = this.f3703b.f3706c;
            if (jobParameters != null) {
                try {
                    jobParameters.completeWork(this.f3702a);
                } catch (IllegalArgumentException e) {
                    Log.e("JobServiceEngineImpl", "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!", e);
                } catch (SecurityException e3) {
                    Log.e("JobServiceEngineImpl", "SecurityException: Failed to run mParams.completeWork(mJobWork)!", e3);
                }
            }
        }
    }

    @Override // p119h2.InterfaceC1403k
    public final Intent getIntent() {
        return this.f3702a.getIntent();
    }
}
