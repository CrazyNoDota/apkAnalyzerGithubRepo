package p179y0;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import p005B0.AbstractC0074a;
import p144o0.EnumC1906d;
import p156r0.C2032i;

/* JADX INFO: renamed from: y0.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2160e implements InterfaceC2161f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f5828f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2032i f5829g;

    public /* synthetic */ C2160e(long j3, C2032i c2032i) {
        this.f5828f = j3;
        this.f5829g = c2032i;
    }

    @Override // p179y0.InterfaceC2161f
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f5828f));
        C2032i c2032i = this.f5829g;
        String str = c2032i.f5597a;
        EnumC1906d enumC1906d = c2032i.f5599c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC0074a.m293a(enumC1906d))}) < 1) {
            contentValues.put("backend_name", c2032i.f5597a);
            contentValues.put("priority", Integer.valueOf(AbstractC0074a.m293a(enumC1906d)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
