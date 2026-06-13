package y0;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import o0.EnumC0623d;

/* JADX INFO: renamed from: y0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0733e implements InterfaceC0734f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0.i f5566g;

    public /* synthetic */ C0733e(long j3, r0.i iVar) {
        this.f5565f = j3;
        this.f5566g = iVar;
    }

    @Override // y0.InterfaceC0734f
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f5565f));
        r0.i iVar = this.f5566g;
        String str = iVar.f5346a;
        EnumC0623d enumC0623d = iVar.f5348c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(B0.a.a(enumC0623d))}) < 1) {
            contentValues.put("backend_name", iVar.f5346a);
            contentValues.put("priority", Integer.valueOf(B0.a.a(enumC0623d)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
