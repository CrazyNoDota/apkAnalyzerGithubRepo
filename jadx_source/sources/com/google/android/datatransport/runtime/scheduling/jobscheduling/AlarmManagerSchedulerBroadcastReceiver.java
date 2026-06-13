package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import B0.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import k2.C0507h;
import r0.i;
import r0.o;
import x0.C0725j;
import x0.RunnableC0716a;
import x0.RunnableC0721f;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2819a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i3 = intent.getExtras().getInt("attemptNumber");
        o.b(context);
        C0507h c0507hA = i.a();
        c0507hA.x(queryParameter);
        c0507hA.f4601i = a.b(iIntValue);
        if (queryParameter2 != null) {
            c0507hA.f4600h = Base64.decode(queryParameter2, 0);
        }
        C0725j c0725j = o.a().f5365d;
        i iVarR = c0507hA.r();
        RunnableC0716a runnableC0716a = new RunnableC0716a();
        c0725j.getClass();
        c0725j.e.execute(new RunnableC0721f(c0725j, iVarR, i3, runnableC0716a));
    }
}
