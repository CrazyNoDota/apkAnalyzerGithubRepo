package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import p005B0.AbstractC0074a;
import p131k2.C1744h;
import p156r0.C2032i;
import p156r0.C2038o;
import p176x0.C2142j;
import p176x0.RunnableC2133a;
import p176x0.RunnableC2138f;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f2955a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i3 = intent.getExtras().getInt("attemptNumber");
        C2038o.m3897b(context);
        C1744h c1744hM3894a = C2032i.m3894a();
        c1744hM3894a.m3663x(queryParameter);
        c1744hM3894a.f4816i = AbstractC0074a.m294b(iIntValue);
        if (queryParameter2 != null) {
            c1744hM3894a.f4815h = Base64.decode(queryParameter2, 0);
        }
        C2142j c2142j = C2038o.m3896a().f5617d;
        C2032i c2032iM3658r = c1744hM3894a.m3658r();
        RunnableC2133a runnableC2133a = new RunnableC2133a();
        c2142j.getClass();
        c2142j.f5789e.execute(new RunnableC2138f(c2142j, c2032iM3658r, i3, runnableC2133a));
    }
}
