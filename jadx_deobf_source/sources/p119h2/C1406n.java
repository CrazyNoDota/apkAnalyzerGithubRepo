package p119h2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p008C.AbstractC0080d;

/* JADX INFO: renamed from: h2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1406n extends AbstractC1407o {

    /* JADX INFO: renamed from: d */
    public final JobInfo f3707d;

    /* JADX INFO: renamed from: e */
    public final JobScheduler f3708e;

    public C1406n(Context context, ComponentName componentName, int i3) {
        super(componentName);
        m3061b(i3);
        this.f3707d = new JobInfo.Builder(i3, componentName).setOverrideDeadline(0L).build();
        this.f3708e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // p119h2.AbstractC1407o
    /* JADX INFO: renamed from: a */
    public final void mo3056a(Intent intent) {
        this.f3708e.enqueue(this.f3707d, AbstractC0080d.m326g(intent));
    }
}
