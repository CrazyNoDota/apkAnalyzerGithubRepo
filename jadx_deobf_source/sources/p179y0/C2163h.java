package p179y0;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import p001A0.InterfaceC0001a;
import p005B0.AbstractC0074a;
import p033I1.C0305r;
import p144o0.C1905c;
import p146o2.InterfaceC1913a;
import p156r0.C2032i;
import p166u0.EnumC2097c;
import p176x0.C2141i;
import p182z0.C2177a;
import p182z0.InterfaceC2178b;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: y0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2163h implements InterfaceC2159d, InterfaceC2179c, InterfaceC2158c {

    /* JADX INFO: renamed from: k */
    public static final C1905c f5832k = new C1905c("proto");

    /* JADX INFO: renamed from: f */
    public final C2165j f5833f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC0001a f5834g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0001a f5835h;

    /* JADX INFO: renamed from: i */
    public final C2156a f5836i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC1913a f5837j;

    public C2163h(InterfaceC0001a interfaceC0001a, InterfaceC0001a interfaceC0001a2, C2156a c2156a, C2165j c2165j, InterfaceC1913a interfaceC1913a) {
        this.f5833f = c2165j;
        this.f5834g = interfaceC0001a;
        this.f5835h = interfaceC0001a2;
        this.f5836i = c2156a;
        this.f5837j = interfaceC1913a;
    }

    /* JADX INFO: renamed from: b */
    public static Long m3989b(SQLiteDatabase sQLiteDatabase, C2032i c2032i) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c2032i.f5597a, String.valueOf(AbstractC0074a.m293a(c2032i.f5599c))));
        byte[] bArr = c2032i.f5598b;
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

    /* JADX INFO: renamed from: h */
    public static String m3990h(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C2157b) it.next()).f5825a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public static Object m3991i(Cursor cursor, InterfaceC2161f interfaceC2161f) {
        try {
            return interfaceC2161f.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m3992a() {
        C2165j c2165j = this.f5833f;
        Objects.requireNonNull(c2165j);
        InterfaceC0001a interfaceC0001a = this.f5835h;
        long jMo0a = interfaceC0001a.mo0a();
        while (true) {
            try {
                return c2165j.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC0001a.mo0a() >= ((long) this.f5836i.f5822c) + jMo0a) {
                    throw new C2177a("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m3993c(InterfaceC2161f interfaceC2161f) {
        SQLiteDatabase sQLiteDatabaseM3992a = m3992a();
        sQLiteDatabaseM3992a.beginTransaction();
        try {
            Object objApply = interfaceC2161f.apply(sQLiteDatabaseM3992a);
            sQLiteDatabaseM3992a.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM3992a.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5833f.close();
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m3994d(SQLiteDatabase sQLiteDatabase, C2032i c2032i, int i3) {
        ArrayList arrayList = new ArrayList();
        Long lM3989b = m3989b(sQLiteDatabase, c2032i);
        if (lM3989b == null) {
            return arrayList;
        }
        m3991i(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lM3989b.toString()}, null, null, null, String.valueOf(i3)), new C0305r(this, arrayList, c2032i, 2));
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final void m3995e(long j3, EnumC2097c enumC2097c, String str) {
        m3993c(new C2141i(j3, str, enumC2097c));
    }

    /* JADX INFO: renamed from: g */
    public final Object m3996g(InterfaceC2178b interfaceC2178b) {
        SQLiteDatabase sQLiteDatabaseM3992a = m3992a();
        InterfaceC0001a interfaceC0001a = this.f5835h;
        long jMo0a = interfaceC0001a.mo0a();
        while (true) {
            try {
                sQLiteDatabaseM3992a.beginTransaction();
                try {
                    Object objMo746e = interfaceC2178b.mo746e();
                    sQLiteDatabaseM3992a.setTransactionSuccessful();
                    return objMo746e;
                } finally {
                    sQLiteDatabaseM3992a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC0001a.mo0a() >= ((long) this.f5836i.f5822c) + jMo0a) {
                    throw new C2177a("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
