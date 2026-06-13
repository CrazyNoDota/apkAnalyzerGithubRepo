package p180y1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: y1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2173h {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f5855a;

    public C2173h(Context context, String str) {
        this.f5855a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4006a() {
        try {
            long j3 = this.f5855a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f5855a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f5855a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f5855a.edit().putStringSet(key, hashSet).putLong("fire-count", j3 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m4007b() {
        try {
            SharedPreferences.Editor editorEdit = this.f5855a.edit();
            int i3 = 0;
            for (Map.Entry<String, ?> entry : this.f5855a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM4009d = m4009d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM4009d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM4009d);
                        i3++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i3 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i3);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized ArrayList m4008c() {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f5855a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m4009d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C2166a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f5855a.edit().putLong("fire-global", jCurrentTimeMillis).commit();
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m4009d(long j3) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j3).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j3));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized String m4010e(String str) {
        for (Map.Entry<String, ?> entry : this.f5855a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m4011f(String str) {
        try {
            String strM4010e = m4010e(str);
            if (strM4010e == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f5855a.getStringSet(strM4010e, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f5855a.edit().remove(strM4010e).commit();
            } else {
                this.f5855a.edit().putStringSet(strM4010e, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m4012g(long j3) {
        if (!this.f5855a.contains("fire-global")) {
            this.f5855a.edit().putLong("fire-global", j3).commit();
            return true;
        }
        long j4 = this.f5855a.getLong("fire-global", -1L);
        synchronized (this) {
            if (m4009d(j4).equals(m4009d(j3))) {
                return false;
            }
            this.f5855a.edit().putLong("fire-global", j3).commit();
            return true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m4013h(String str, long j3) {
        String strM4009d = m4009d(j3);
        if (this.f5855a.getString("last-used-date", "").equals(strM4009d)) {
            String strM4010e = m4010e(strM4009d);
            if (strM4010e == null) {
                return;
            }
            if (strM4010e.equals(str)) {
                return;
            }
            m4014i(str, strM4009d);
            return;
        }
        long j4 = this.f5855a.getLong("fire-count", 0L);
        if (j4 + 1 == 30) {
            m4006a();
            j4 = this.f5855a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f5855a.getStringSet(str, new HashSet()));
        hashSet.add(strM4009d);
        this.f5855a.edit().putStringSet(str, hashSet).putLong("fire-count", j4 + 1).putString("last-used-date", strM4009d).commit();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m4014i(String str, String str2) {
        m4011f(str2);
        HashSet hashSet = new HashSet(this.f5855a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f5855a.edit().putStringSet(str, hashSet).commit();
    }
}
