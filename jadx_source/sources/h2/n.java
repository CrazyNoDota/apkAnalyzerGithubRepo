package h2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class n extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JobInfo f3551d;
    public final JobScheduler e;

    public n(Context context, ComponentName componentName, int i3) {
        super(componentName);
        b(i3);
        this.f3551d = new JobInfo.Builder(i3, componentName).setOverrideDeadline(0L).build();
        this.e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // h2.o
    public final void a(Intent intent) {
        this.e.enqueue(this.f3551d, C.d.g(intent));
    }
}
