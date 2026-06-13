package q1;

import I1.RunnableC0038m;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import b0.n;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import x0.C0725j;
import y0.C0733e;
import y0.C0736h;
import z0.InterfaceC0744b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h, InterfaceC0744b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f5248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5250j;

    public /* synthetic */ b(g gVar, Object obj, long j3, TimeUnit timeUnit, int i3) {
        this.f5246f = i3;
        this.f5247g = gVar;
        this.f5250j = obj;
        this.f5248h = j3;
        this.f5249i = timeUnit;
    }

    @Override // q1.h
    public ScheduledFuture a(final n nVar) {
        switch (this.f5246f) {
            case 0:
                g gVar = (g) this.f5247g;
                gVar.getClass();
                return gVar.f5268g.schedule(new e(gVar, (Runnable) this.f5250j, nVar, 1), this.f5248h, (TimeUnit) this.f5249i);
            default:
                final g gVar2 = (g) this.f5247g;
                gVar2.getClass();
                final Callable callable = (Callable) this.f5250j;
                return gVar2.f5268g.schedule(new Callable() { // from class: q1.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        g gVar3 = gVar2;
                        gVar3.getClass();
                        return gVar3.f5267f.submit(new RunnableC0038m(callable, 10, nVar));
                    }
                }, this.f5248h, (TimeUnit) this.f5249i);
        }
    }

    @Override // z0.InterfaceC0744b
    public Object e() {
        C0725j c0725j = (C0725j) this.f5247g;
        C0736h c0736h = (C0736h) c0725j.f5528c;
        c0736h.getClass();
        Iterable iterable = (Iterable) this.f5250j;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C0736h.h(iterable);
            SQLiteDatabase sQLiteDatabaseA = c0736h.a();
            sQLiteDatabaseA.beginTransaction();
            try {
                sQLiteDatabaseA.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        c0736h.e(cursorRawQuery.getInt(0), u0.c.f5446k, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseA.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseA.endTransaction();
            }
        }
        c0736h.c(new C0733e(c0725j.f5531g.a() + this.f5248h, (r0.i) this.f5249i));
        return null;
    }

    public /* synthetic */ b(C0725j c0725j, Iterable iterable, r0.i iVar, long j3) {
        this.f5246f = 2;
        this.f5247g = c0725j;
        this.f5250j = iterable;
        this.f5249i = iVar;
        this.f5248h = j3;
    }
}
