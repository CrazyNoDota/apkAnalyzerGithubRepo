package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import B0.a;
import I1.RunnableC0038m;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import k2.C0507h;
import r0.i;
import r0.o;
import x0.C0725j;
import x0.RunnableC0721f;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f2820f = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i3 = jobParameters.getExtras().getInt("priority");
        int i4 = jobParameters.getExtras().getInt("attemptNumber");
        o.b(getApplicationContext());
        C0507h c0507hA = i.a();
        c0507hA.x(string);
        c0507hA.f4601i = a.b(i3);
        if (string2 != null) {
            c0507hA.f4600h = Base64.decode(string2, 0);
        }
        C0725j c0725j = o.a().f5365d;
        i iVarR = c0507hA.r();
        RunnableC0038m runnableC0038m = new RunnableC0038m(this, 12, jobParameters);
        c0725j.getClass();
        c0725j.e.execute(new RunnableC0721f(c0725j, iVarR, i4, runnableC0038m));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
