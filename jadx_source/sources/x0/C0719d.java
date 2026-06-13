package x0;

import a.AbstractC0119a;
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
import o0.EnumC0623d;
import y0.C0736h;
import y0.InterfaceC0732d;

/* JADX INFO: renamed from: x0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0719d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0732d f5507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0717b f5508c;

    public C0719d(Context context, InterfaceC0732d interfaceC0732d, C0717b c0717b) {
        this.f5506a = context;
        this.f5507b = interfaceC0732d;
        this.f5508c = c0717b;
    }

    public final void a(r0.i iVar, int i3, boolean z3) {
        Context context = this.f5506a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(iVar.f5346a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        EnumC0623d enumC0623d = iVar.f5348c;
        adler32.update(byteBufferAllocate.putInt(B0.a.a(enumC0623d)).array());
        byte[] bArr = iVar.f5347b;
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
                        AbstractC0119a.n("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", iVar);
                        return;
                    }
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseA = ((C0736h) this.f5507b).a();
        String strValueOf = String.valueOf(B0.a.a(enumC0623d));
        String str = iVar.f5346a;
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, strValueOf});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C0717b c0717b = this.f5508c;
            builder.setMinimumLatency(c0717b.a(enumC0623d, jLongValue, i3));
            Set set = ((C0718c) c0717b.f5502b.get(enumC0623d)).f5505c;
            if (set.contains(EnumC0720e.f5509f)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC0720e.f5511h)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC0720e.f5510g)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i3);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", B0.a.a(enumC0623d));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar, Integer.valueOf(value), Long.valueOf(c0717b.a(enumC0623d, jLongValue, i3)), lValueOf, Integer.valueOf(i3)};
            String strG0 = AbstractC0119a.g0("JobInfoScheduler");
            if (Log.isLoggable(strG0, 3)) {
                Log.d(strG0, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
