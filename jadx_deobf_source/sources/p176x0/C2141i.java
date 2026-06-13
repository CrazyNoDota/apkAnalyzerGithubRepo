package p176x0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p156r0.C2032i;
import p166u0.EnumC2097c;
import p179y0.C2160e;
import p179y0.C2163h;
import p179y0.InterfaceC2161f;
import p182z0.InterfaceC2178b;

/* JADX INFO: renamed from: x0.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2141i implements InterfaceC2178b, InterfaceC2161f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f5782f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f5783g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f5784h;

    public /* synthetic */ C2141i(long j3, Object obj, Object obj2) {
        this.f5783g = obj;
        this.f5784h = obj2;
        this.f5782f = j3;
    }

    @Override // p179y0.InterfaceC2161f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i3 = ((EnumC2097c) this.f5784h).f5705f;
        String string = Integer.toString(i3);
        String str = (String) this.f5783g;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, string});
        try {
            boolean z3 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j3 = this.f5782f;
            if (z3) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j3 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i3)});
            } else {
                ContentValues contentValues = new ContentValues();
                contentValues.put("log_source", str);
                contentValues.put("reason", Integer.valueOf(i3));
                contentValues.put("events_dropped_count", Long.valueOf(j3));
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            }
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // p182z0.InterfaceC2178b
    /* JADX INFO: renamed from: e */
    public Object mo746e() {
        C2142j c2142j = (C2142j) this.f5783g;
        long jMo0a = c2142j.f5791g.mo0a() + this.f5782f;
        C2163h c2163h = (C2163h) c2142j.f5787c;
        C2032i c2032i = (C2032i) this.f5784h;
        c2163h.getClass();
        c2163h.m3993c(new C2160e(jMo0a, c2032i));
        return null;
    }
}
