package p176x0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import p005B0.AbstractC0074a;
import p091a.AbstractC0872a;
import p144o0.EnumC1906d;
import p156r0.C2032i;
import p179y0.C2163h;
import p179y0.InterfaceC2159d;

/* JADX INFO: renamed from: x0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2136d {

    /* JADX INFO: renamed from: a */
    public final Context f5765a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2159d f5766b;

    /* JADX INFO: renamed from: c */
    public final C2134b f5767c;

    public C2136d(Context context, InterfaceC2159d interfaceC2159d, C2134b c2134b) {
        this.f5765a = context;
        this.f5766b = interfaceC2159d;
        this.f5767c = c2134b;
    }

    /* JADX INFO: renamed from: a */
    public final void m3985a(C2032i c2032i, int i3, boolean z3) {
        Context context = this.f5765a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(c2032i.f5597a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        EnumC1906d enumC1906d = c2032i.f5599c;
        adler32.update(byteBufferAllocate.putInt(AbstractC0074a.m293a(enumC1906d)).array());
        byte[] bArr = c2032i.f5598b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z3) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i4 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i4 >= i3) {
                        AbstractC0872a.m1664n("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c2032i);
                        return;
                    }
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseM3992a = ((C2163h) this.f5766b).m3992a();
        String strValueOf = String.valueOf(AbstractC0074a.m293a(enumC1906d));
        String str = c2032i.f5597a;
        Cursor cursorRawQuery = sQLiteDatabaseM3992a.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, strValueOf});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C2134b c2134b = this.f5767c;
            builder.setMinimumLatency(c2134b.m3984a(enumC1906d, jLongValue, i3));
            Set set = ((C2135c) c2134b.f5761b.get(enumC1906d)).f5764c;
            if (set.contains(EnumC2137e.f5768f)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC2137e.f5770h)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC2137e.f5769g)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i3);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", AbstractC0074a.m293a(enumC1906d));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {c2032i, Integer.valueOf(value), Long.valueOf(c2134b.m3984a(enumC1906d, jLongValue, i3)), lValueOf, Integer.valueOf(i3)};
            String strM1651g0 = AbstractC0872a.m1651g0("JobInfoScheduler");
            if (Log.isLoggable(strM1651g0, 3)) {
                Log.d(strM1651g0, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
