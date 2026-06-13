package y0;

import I1.r;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import o0.C0622c;
import x0.C0724i;
import z0.C0743a;
import z0.InterfaceC0744b;
import z0.InterfaceC0745c;

/* JADX INFO: renamed from: y0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0736h implements InterfaceC0732d, InterfaceC0745c, InterfaceC0731c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0622c f5569k = new C0622c("proto");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0738j f5570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A0.a f5571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0.a f5572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0729a f5573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o2.a f5574j;

    public C0736h(A0.a aVar, A0.a aVar2, C0729a c0729a, C0738j c0738j, o2.a aVar3) {
        this.f5570f = c0738j;
        this.f5571g = aVar;
        this.f5572h = aVar2;
        this.f5573i = c0729a;
        this.f5574j = aVar3;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, r0.i iVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f5346a, String.valueOf(B0.a.a(iVar.f5348c))));
        byte[] bArr = iVar.f5347b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String h(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C0730b) it.next()).f5562a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object i(Cursor cursor, InterfaceC0734f interfaceC0734f) {
        try {
            return interfaceC0734f.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        C0738j c0738j = this.f5570f;
        Objects.requireNonNull(c0738j);
        A0.a aVar = this.f5572h;
        long jA = aVar.a();
        while (true) {
            try {
                return c0738j.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (aVar.a() >= ((long) this.f5573i.f5560c) + jA) {
                    throw new C0743a("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(InterfaceC0734f interfaceC0734f) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Object objApply = interfaceC0734f.apply(sQLiteDatabaseA);
            sQLiteDatabaseA.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5570f.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, r0.i iVar, int i3) {
        ArrayList arrayList = new ArrayList();
        Long lB = b(sQLiteDatabase, iVar);
        if (lB == null) {
            return arrayList;
        }
        i(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lB.toString()}, null, null, null, String.valueOf(i3)), new r(this, arrayList, iVar, 2));
        return arrayList;
    }

    public final void e(long j3, u0.c cVar, String str) {
        c(new C0724i(j3, str, cVar));
    }

    public final Object g(InterfaceC0744b interfaceC0744b) {
        SQLiteDatabase sQLiteDatabaseA = a();
        A0.a aVar = this.f5572h;
        long jA = aVar.a();
        while (true) {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Object objE = interfaceC0744b.e();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return objE;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (aVar.a() >= ((long) this.f5573i.f5560c) + jA) {
                    throw new C0743a("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
