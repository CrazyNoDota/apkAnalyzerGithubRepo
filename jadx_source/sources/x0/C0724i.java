package x0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import y0.C0733e;
import y0.C0736h;
import y0.InterfaceC0734f;
import z0.InterfaceC0744b;

/* JADX INFO: renamed from: x0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0724i implements InterfaceC0744b, InterfaceC0734f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5525h;

    public /* synthetic */ C0724i(long j3, Object obj, Object obj2) {
        this.f5524g = obj;
        this.f5525h = obj2;
        this.f5523f = j3;
    }

    @Override // y0.InterfaceC0734f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i3 = ((u0.c) this.f5525h).f5450f;
        String string = Integer.toString(i3);
        String str = (String) this.f5524g;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, string});
        try {
            boolean z3 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j3 = this.f5523f;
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

    @Override // z0.InterfaceC0744b
    public Object e() {
        C0725j c0725j = (C0725j) this.f5524g;
        long jA = c0725j.f5531g.a() + this.f5523f;
        C0736h c0736h = (C0736h) c0725j.f5528c;
        r0.i iVar = (r0.i) this.f5525h;
        c0736h.getClass();
        c0736h.c(new C0733e(jA, iVar));
        return null;
    }
}
