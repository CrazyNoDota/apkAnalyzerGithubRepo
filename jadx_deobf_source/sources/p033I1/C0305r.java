package p033I1;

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
import p005B0.AbstractC0074a;
import p046M0.AbstractC0511a;
import p081W0.C0813q;
import p081W0.InterfaceC0803g;
import p091a.AbstractC0872a;
import p108e1.C1338n;
import p144o0.C1905c;
import p156r0.C2031h;
import p156r0.C2032i;
import p156r0.C2034k;
import p166u0.C2095a;
import p166u0.C2096b;
import p166u0.C2098d;
import p166u0.C2099e;
import p166u0.C2100f;
import p166u0.C2101g;
import p166u0.EnumC2097c;
import p172w0.C2117a;
import p179y0.C2156a;
import p179y0.C2157b;
import p179y0.C2163h;
import p179y0.InterfaceC2161f;
import p182z0.InterfaceC2178b;

/* JADX INFO: renamed from: I1.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0305r implements InterfaceC0803g, InterfaceC2178b, InterfaceC2161f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f666f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f667g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f668h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f669i;

    public /* synthetic */ C0305r(Object obj, Object obj2, Object obj3, int i3) {
        this.f666f = i3;
        this.f667g = obj;
        this.f668h = obj2;
        this.f669i = obj3;
    }

    @Override // p081W0.InterfaceC0803g
    /* JADX INFO: renamed from: a */
    public C0813q mo406a(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f667g;
        String str = (String) this.f668h;
        C0274F c0274f = (C0274F) this.f669i;
        String str2 = (String) obj;
        C0275G c0275gM2959e = FirebaseMessaging.m2959e(firebaseMessaging.f3422c);
        String strM2962f = firebaseMessaging.m2962f();
        String strM765a = firebaseMessaging.f3429j.m765a();
        synchronized (c0275gM2959e) {
            String strM708a = C0274F.m708a(str2, strM765a, System.currentTimeMillis());
            if (strM708a != null) {
                SharedPreferences.Editor editorEdit = c0275gM2959e.f563a.edit();
                editorEdit.putString(C0275G.m710a(strM2962f, str), strM708a);
                editorEdit.commit();
            }
        }
        if (c0274f == null || !str2.equals(c0274f.f559a)) {
            firebaseMessaging.m2964h(str2);
        }
        return AbstractC0511a.m1033r(str2);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p179y0.InterfaceC2161f
    public Object apply(Object obj) {
        String str;
        int i3;
        int i4;
        long jInsert;
        EnumC2097c enumC2097c;
        EnumC2097c enumC2097c2;
        String str2 = "bytes";
        int i5 = 5;
        int i6 = 4;
        int i7 = 3;
        EnumC2097c enumC2097c3 = EnumC2097c.f5699i;
        int i8 = 2;
        Object obj2 = this.f669i;
        int i9 = 0;
        Object obj3 = this.f668h;
        Object obj4 = this.f667g;
        int i10 = 1;
        switch (this.f666f) {
            case 2:
                Cursor cursor = (Cursor) obj;
                C2163h c2163h = (C2163h) obj4;
                c2163h.getClass();
                while (cursor.moveToNext()) {
                    long j3 = cursor.getLong(0);
                    int i11 = cursor.getInt(7) != 0 ? i10 : 0;
                    C1338n c1338n = new C1338n();
                    c1338n.f3506e = new HashMap();
                    String string = cursor.getString(i10);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c1338n.f3502a = string;
                    c1338n.f3504c = Long.valueOf(cursor.getLong(i8));
                    c1338n.f3505d = Long.valueOf(cursor.getLong(3));
                    if (i11 != 0) {
                        String string2 = cursor.getString(4);
                        c1338n.f3503b = new C2034k(string2 == null ? C2163h.f5832k : new C1905c(string2), cursor.getBlob(5));
                        str = str2;
                        i3 = i10;
                        i4 = 6;
                    } else {
                        String string3 = cursor.getString(4);
                        C1905c c1905c = string3 == null ? C2163h.f5832k : new C1905c(string3);
                        Cursor cursorQuery = c2163h.m3992a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j3)}, null, null, "sequence_num");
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
                            c1338n.f3503b = new C2034k(c1905c, bArr);
                            i4 = 6;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(i4)) {
                        c1338n.f3507f = Integer.valueOf(cursor.getInt(i4));
                    }
                    ((ArrayList) obj3).add(new C2157b(j3, (C2032i) obj2, c1338n.m3017i()));
                    i10 = i3;
                    str2 = str;
                    i8 = 2;
                }
                return null;
            case 3:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C2163h c2163h2 = (C2163h) obj4;
                long jSimpleQueryForLong = c2163h2.m3992a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c2163h2.m3992a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C2156a c2156a = c2163h2.f5836i;
                long j4 = c2156a.f5820a;
                C2031h c2031h = (C2031h) obj3;
                String str3 = c2031h.f5591a;
                if (jSimpleQueryForLong >= j4) {
                    c2163h2.m3995e(1L, enumC2097c3, str3);
                    return -1L;
                }
                C2032i c2032i = (C2032i) obj2;
                Long lM3989b = C2163h.m3989b(sQLiteDatabase, c2032i);
                if (lM3989b != null) {
                    jInsert = lM3989b.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c2032i.f5597a);
                    contentValues.put("priority", Integer.valueOf(AbstractC0074a.m293a(c2032i.f5599c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = c2032i.f5598b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                C2034k c2034k = c2031h.f5593c;
                byte[] bArr4 = c2034k.f5607b;
                int length3 = bArr4.length;
                int i13 = c2156a.f5824e;
                boolean z3 = length3 <= i13;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str3);
                contentValues2.put("timestamp_ms", Long.valueOf(c2031h.f5594d));
                contentValues2.put("uptime_ms", Long.valueOf(c2031h.f5595e));
                contentValues2.put("payload_encoding", c2034k.f5606a.f5315a);
                contentValues2.put("code", c2031h.f5592b);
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
                for (Map.Entry entry : Collections.unmodifiableMap(c2031h.f5596f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                Cursor cursor2 = (Cursor) obj;
                C2163h c2163h3 = (C2163h) obj4;
                c2163h3.getClass();
                while (true) {
                    HashMap map = (HashMap) obj3;
                    if (cursor2.moveToNext()) {
                        String string4 = cursor2.getString(i9);
                        int i15 = cursor2.getInt(1);
                        EnumC2097c enumC2097c4 = EnumC2097c.f5697g;
                        if (i15 != 0) {
                            if (i15 == 1) {
                                enumC2097c4 = EnumC2097c.f5698h;
                            } else if (i15 == 2) {
                                enumC2097c = enumC2097c3;
                                enumC2097c2 = enumC2097c;
                            } else if (i15 == i7) {
                                enumC2097c4 = EnumC2097c.f5700j;
                            } else if (i15 == i6) {
                                enumC2097c4 = EnumC2097c.f5701k;
                            } else if (i15 == i5) {
                                enumC2097c4 = EnumC2097c.f5702l;
                            } else if (i15 == 6) {
                                enumC2097c4 = EnumC2097c.f5703m;
                            } else {
                                AbstractC0872a.m1664n("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i15));
                            }
                            enumC2097c2 = enumC2097c3;
                            enumC2097c = enumC2097c4;
                        } else {
                            enumC2097c2 = enumC2097c3;
                            enumC2097c = enumC2097c4;
                        }
                        long j5 = cursor2.getLong(2);
                        if (!map.containsKey(string4)) {
                            map.put(string4, new ArrayList());
                        }
                        ((List) map.get(string4)).add(new C2098d(j5, enumC2097c));
                        enumC2097c3 = enumC2097c2;
                        i5 = 5;
                        i6 = 4;
                        i7 = 3;
                        i9 = 0;
                    } else {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            C0271C c0271c = (C0271C) obj2;
                            if (!it.hasNext()) {
                                long jMo0a = c2163h3.f5834g.mo0a();
                                SQLiteDatabase sQLiteDatabaseM3992a = c2163h3.m3992a();
                                sQLiteDatabaseM3992a.beginTransaction();
                                try {
                                    Cursor cursorRawQuery = sQLiteDatabaseM3992a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                                    try {
                                        cursorRawQuery.moveToNext();
                                        C2101g c2101g = new C2101g(cursorRawQuery.getLong(0), jMo0a);
                                        cursorRawQuery.close();
                                        sQLiteDatabaseM3992a.setTransactionSuccessful();
                                        sQLiteDatabaseM3992a.endTransaction();
                                        c0271c.f547g = c2101g;
                                        c0271c.f549i = new C2096b(new C2100f(c2163h3.m3992a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c2163h3.m3992a().compileStatement("PRAGMA page_count").simpleQueryForLong(), C2156a.f5819f.f5820a));
                                        c0271c.f546f = (String) c2163h3.f5837j.get();
                                        return new C2095a((C2101g) c0271c.f547g, Collections.unmodifiableList((ArrayList) c0271c.f548h), (C2096b) c0271c.f549i, (String) c0271c.f546f);
                                    } catch (Throwable th2) {
                                        cursorRawQuery.close();
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    sQLiteDatabaseM3992a.endTransaction();
                                    throw th3;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i16 = C2099e.f5708c;
                            new ArrayList();
                            ((ArrayList) c0271c.f548h).add(new C2099e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
                break;
        }
    }

    @Override // p182z0.InterfaceC2178b
    /* JADX INFO: renamed from: e */
    public Object mo746e() {
        C2117a c2117a = (C2117a) this.f667g;
        C2163h c2163h = (C2163h) c2117a.f5738d;
        c2163h.getClass();
        C2032i c2032i = (C2032i) this.f668h;
        C2031h c2031h = (C2031h) this.f669i;
        String strM1651g0 = AbstractC0872a.m1651g0("SQLiteEventStore");
        if (Log.isLoggable(strM1651g0, 3)) {
            Log.d(strM1651g0, "Storing event with priority=" + c2032i.f5599c + ", name=" + c2031h.f5591a + " for destination " + c2032i.f5597a);
        }
        ((Long) c2163h.m3993c(new C0305r(c2163h, c2031h, c2032i, 3))).getClass();
        c2117a.f5735a.m3985a(c2032i, 1, false);
        return null;
    }
}
