package I1;

import a.AbstractC0119a;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o0.C0622c;
import w0.C0711a;
import y0.C0729a;
import y0.C0730b;
import y0.C0736h;
import y0.InterfaceC0734f;
import z0.InterfaceC0744b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements W0.g, InterfaceC0744b, InterfaceC0734f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f631i;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, int i3) {
        this.f628f = i3;
        this.f629g = obj;
        this.f630h = obj2;
        this.f631i = obj3;
    }

    @Override // W0.g
    public W0.q a(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f629g;
        String str = (String) this.f630h;
        F f2 = (F) this.f631i;
        String str2 = (String) obj;
        G gE = FirebaseMessaging.e(firebaseMessaging.f3274c);
        String strF = firebaseMessaging.f();
        String strA = firebaseMessaging.f3280j.a();
        synchronized (gE) {
            String strA2 = F.a(str2, strA, System.currentTimeMillis());
            if (strA2 != null) {
                SharedPreferences.Editor editorEdit = gE.f529a.edit();
                editorEdit.putString(G.a(strF, str), strA2);
                editorEdit.commit();
            }
        }
        if (f2 == null || !str2.equals(f2.f525a)) {
            firebaseMessaging.h(str2);
        }
        return M0.a.r(str2);
    }

    /* JADX WARN: Finally extract failed */
    @Override // y0.InterfaceC0734f
    public Object apply(Object obj) {
        String str;
        int i3;
        int i4;
        long jInsert;
        u0.c cVar;
        u0.c cVar2;
        String str2 = "bytes";
        int i5 = 5;
        int i6 = 4;
        int i7 = 3;
        u0.c cVar3 = u0.c.f5444i;
        int i8 = 2;
        Object obj2 = this.f631i;
        int i9 = 0;
        Object obj3 = this.f630h;
        Object obj4 = this.f629g;
        int i10 = 1;
        switch (this.f628f) {
            case 2:
                Cursor cursor = (Cursor) obj;
                C0736h c0736h = (C0736h) obj4;
                c0736h.getClass();
                while (cursor.moveToNext()) {
                    long j3 = cursor.getLong(0);
                    int i11 = cursor.getInt(7) != 0 ? i10 : 0;
                    e1.n nVar = new e1.n();
                    nVar.e = new HashMap();
                    String string = cursor.getString(i10);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    nVar.f3353a = string;
                    nVar.f3355c = Long.valueOf(cursor.getLong(i8));
                    nVar.f3356d = Long.valueOf(cursor.getLong(3));
                    if (i11 != 0) {
                        String string2 = cursor.getString(4);
                        nVar.f3354b = new r0.k(string2 == null ? C0736h.f5569k : new C0622c(string2), cursor.getBlob(5));
                        str = str2;
                        i3 = i10;
                        i4 = 6;
                    } else {
                        String string3 = cursor.getString(4);
                        C0622c c0622c = string3 == null ? C0736h.f5569k : new C0622c(string3);
                        Cursor cursorQuery = c0736h.a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j3)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList.add(blob);
                                length += blob.length;
                                break;
                            }
                            byte[] bArr = new byte[length];
                            str = str2;
                            int i12 = 0;
                            int length2 = 0;
                            while (i12 < arrayList.size()) {
                                byte[] bArr2 = (byte[]) arrayList.get(i12);
                                ArrayList arrayList2 = arrayList;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i12++;
                                arrayList = arrayList2;
                            }
                            i3 = 1;
                            cursorQuery.close();
                            nVar.f3354b = new r0.k(c0622c, bArr);
                            i4 = 6;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(i4)) {
                        nVar.f3357f = Integer.valueOf(cursor.getInt(i4));
                    }
                    ((ArrayList) obj3).add(new C0730b(j3, (r0.i) obj2, nVar.i()));
                    i10 = i3;
                    str2 = str;
                    i8 = 2;
                }
                return null;
            case 3:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C0736h c0736h2 = (C0736h) obj4;
                long jSimpleQueryForLong = c0736h2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c0736h2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C0729a c0729a = c0736h2.f5573i;
                long j4 = c0729a.f5558a;
                r0.h hVar = (r0.h) obj3;
                String str3 = hVar.f5341a;
                if (jSimpleQueryForLong >= j4) {
                    c0736h2.e(1L, cVar3, str3);
                    return -1L;
                }
                r0.i iVar = (r0.i) obj2;
                Long lB = C0736h.b(sQLiteDatabase, iVar);
                if (lB != null) {
                    jInsert = lB.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", iVar.f5346a);
                    contentValues.put("priority", Integer.valueOf(B0.a.a(iVar.f5348c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = iVar.f5347b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                r0.k kVar = hVar.f5343c;
                byte[] bArr4 = kVar.f5356b;
                int length3 = bArr4.length;
                int i13 = c0729a.e;
                boolean z3 = length3 <= i13;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str3);
                contentValues2.put("timestamp_ms", Long.valueOf(hVar.f5344d));
                contentValues2.put("uptime_ms", Long.valueOf(hVar.e));
                contentValues2.put("payload_encoding", kVar.f5355a.f5080a);
                contentValues2.put("code", hVar.f5342b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z3));
                contentValues2.put("payload", z3 ? bArr4 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z3) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i13));
                    for (int i14 = 1; i14 <= iCeil; i14++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i14 - 1) * i13, Math.min(i14 * i13, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i14));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(hVar.f5345f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                Cursor cursor2 = (Cursor) obj;
                C0736h c0736h3 = (C0736h) obj4;
                c0736h3.getClass();
                while (true) {
                    HashMap map = (HashMap) obj3;
                    if (cursor2.moveToNext()) {
                        String string4 = cursor2.getString(i9);
                        int i15 = cursor2.getInt(1);
                        u0.c cVar4 = u0.c.f5442g;
                        if (i15 != 0) {
                            if (i15 == 1) {
                                cVar4 = u0.c.f5443h;
                            } else if (i15 == 2) {
                                cVar = cVar3;
                                cVar2 = cVar;
                            } else if (i15 == i7) {
                                cVar4 = u0.c.f5445j;
                            } else if (i15 == i6) {
                                cVar4 = u0.c.f5446k;
                            } else if (i15 == i5) {
                                cVar4 = u0.c.f5447l;
                            } else if (i15 == 6) {
                                cVar4 = u0.c.f5448m;
                            } else {
                                AbstractC0119a.n("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i15));
                            }
                            cVar2 = cVar3;
                            cVar = cVar4;
                        } else {
                            cVar2 = cVar3;
                            cVar = cVar4;
                        }
                        long j5 = cursor2.getLong(2);
                        if (!map.containsKey(string4)) {
                            map.put(string4, new ArrayList());
                        }
                        ((List) map.get(string4)).add(new u0.d(j5, cVar));
                        cVar3 = cVar2;
                        i5 = 5;
                        i6 = 4;
                        i7 = 3;
                        i9 = 0;
                    } else {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            C c3 = (C) obj2;
                            if (!it.hasNext()) {
                                long jA = c0736h3.f5571g.a();
                                SQLiteDatabase sQLiteDatabaseA = c0736h3.a();
                                sQLiteDatabaseA.beginTransaction();
                                try {
                                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                                    try {
                                        cursorRawQuery.moveToNext();
                                        u0.g gVar = new u0.g(cursorRawQuery.getLong(0), jA);
                                        cursorRawQuery.close();
                                        sQLiteDatabaseA.setTransactionSuccessful();
                                        sQLiteDatabaseA.endTransaction();
                                        c3.f513g = gVar;
                                        c3.f515i = new u0.b(new u0.f(c0736h3.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c0736h3.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), C0729a.f5557f.f5558a));
                                        c3.f512f = (String) c0736h3.f5574j.get();
                                        return new u0.a((u0.g) c3.f513g, Collections.unmodifiableList((ArrayList) c3.f514h), (u0.b) c3.f515i, (String) c3.f512f);
                                    } catch (Throwable th2) {
                                        cursorRawQuery.close();
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    sQLiteDatabaseA.endTransaction();
                                    throw th3;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i16 = u0.e.f5453c;
                            new ArrayList();
                            ((ArrayList) c3.f514h).add(new u0.e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
                break;
        }
    }

    @Override // z0.InterfaceC0744b
    public Object e() {
        C0711a c0711a = (C0711a) this.f629g;
        C0736h c0736h = (C0736h) c0711a.f5481d;
        c0736h.getClass();
        r0.i iVar = (r0.i) this.f630h;
        r0.h hVar = (r0.h) this.f631i;
        String strG0 = AbstractC0119a.g0("SQLiteEventStore");
        if (Log.isLoggable(strG0, 3)) {
            Log.d(strG0, "Storing event with priority=" + iVar.f5348c + ", name=" + hVar.f5341a + " for destination " + iVar.f5346a);
        }
        ((Long) c0736h.c(new r(c0736h, hVar, iVar, 3))).getClass();
        c0711a.f5478a.a(iVar, 1, false);
        return null;
    }
}
