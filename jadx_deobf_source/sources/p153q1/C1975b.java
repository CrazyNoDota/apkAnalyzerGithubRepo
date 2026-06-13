package p153q1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p033I1.RunnableC0300m;
import p096b0.C1021n;
import p156r0.C2032i;
import p166u0.EnumC2097c;
import p176x0.C2142j;
import p179y0.C2160e;
import p179y0.C2163h;
import p182z0.InterfaceC2178b;

/* JADX INFO: renamed from: q1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1975b implements InterfaceC1981h, InterfaceC2178b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5493f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f5494g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f5495h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f5496i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5497j;

    public /* synthetic */ C1975b(ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g, Object obj, long j3, TimeUnit timeUnit, int i3) {
        this.f5493f = i3;
        this.f5494g = scheduledExecutorServiceC1980g;
        this.f5497j = obj;
        this.f5495h = j3;
        this.f5496i = timeUnit;
    }

    @Override // p153q1.InterfaceC1981h
    /* JADX INFO: renamed from: a */
    public ScheduledFuture mo3810a(final C1021n c1021n) {
        switch (this.f5493f) {
            case 0:
                ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g = (ScheduledExecutorServiceC1980g) this.f5494g;
                scheduledExecutorServiceC1980g.getClass();
                return scheduledExecutorServiceC1980g.f5515g.schedule(new RunnableC1978e(scheduledExecutorServiceC1980g, (Runnable) this.f5497j, c1021n, 1), this.f5495h, (TimeUnit) this.f5496i);
            default:
                final ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g2 = (ScheduledExecutorServiceC1980g) this.f5494g;
                scheduledExecutorServiceC1980g2.getClass();
                final Callable callable = (Callable) this.f5497j;
                return scheduledExecutorServiceC1980g2.f5515g.schedule(new Callable() { // from class: q1.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ScheduledExecutorServiceC1980g scheduledExecutorServiceC1980g3 = scheduledExecutorServiceC1980g2;
                        scheduledExecutorServiceC1980g3.getClass();
                        return scheduledExecutorServiceC1980g3.f5514f.submit(new RunnableC0300m(callable, 10, c1021n));
                    }
                }, this.f5495h, (TimeUnit) this.f5496i);
        }
    }

    @Override // p182z0.InterfaceC2178b
    /* JADX INFO: renamed from: e */
    public Object mo746e() {
        C2142j c2142j = (C2142j) this.f5494g;
        C2163h c2163h = (C2163h) c2142j.f5787c;
        c2163h.getClass();
        Iterable iterable = (Iterable) this.f5497j;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C2163h.m3990h(iterable);
            SQLiteDatabase sQLiteDatabaseM3992a = c2163h.m3992a();
            sQLiteDatabaseM3992a.beginTransaction();
            try {
                sQLiteDatabaseM3992a.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseM3992a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        c2163h.m3995e(cursorRawQuery.getInt(0), EnumC2097c.f5701k, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseM3992a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseM3992a.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseM3992a.endTransaction();
            }
        }
        c2163h.m3993c(new C2160e(c2142j.f5791g.mo0a() + this.f5495h, (C2032i) this.f5496i));
        return null;
    }

    public /* synthetic */ C1975b(C2142j c2142j, Iterable iterable, C2032i c2032i, long j3) {
        this.f5493f = 2;
        this.f5494g = c2142j;
        this.f5497j = iterable;
        this.f5496i = c2032i;
        this.f5495h = j3;
    }
}
