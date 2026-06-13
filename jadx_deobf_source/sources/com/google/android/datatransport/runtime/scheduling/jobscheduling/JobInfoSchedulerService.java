package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p005B0.AbstractC0074a;
import p033I1.RunnableC0300m;
import p131k2.C1744h;
import p156r0.C2032i;
import p156r0.C2038o;
import p176x0.C2142j;
import p176x0.RunnableC2138f;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f2956f = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i3 = jobParameters.getExtras().getInt("priority");
        int i4 = jobParameters.getExtras().getInt("attemptNumber");
        C2038o.m3897b(getApplicationContext());
        C1744h c1744hM3894a = C2032i.m3894a();
        c1744hM3894a.m3663x(string);
        c1744hM3894a.f4816i = AbstractC0074a.m294b(i3);
        if (string2 != null) {
            c1744hM3894a.f4815h = Base64.decode(string2, 0);
        }
        C2142j c2142j = C2038o.m3896a().f5617d;
        C2032i c2032iM3658r = c1744hM3894a.m3658r();
        RunnableC0300m runnableC0300m = new RunnableC0300m(this, 12, jobParameters);
        c2142j.getClass();
        c2142j.f5789e.execute(new RunnableC2138f(c2142j, c2032iM3658r, i4, runnableC0300m));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
