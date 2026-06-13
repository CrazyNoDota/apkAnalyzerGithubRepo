package p077V;

import android.content.SharedPreferences;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p128k.AbstractC1664d0;
import p130k1.AbstractC1711f;
import p143o.C1893c;

/* JADX INFO: renamed from: V.a */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesEditorC0784a implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    public final SharedPreferencesC0785b f1937a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences.Editor f1938b;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f1940d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f1939c = new CopyOnWriteArrayList();

    public SharedPreferencesEditorC0784a(SharedPreferencesC0785b sharedPreferencesC0785b, SharedPreferences.Editor editor) {
        this.f1937a = sharedPreferencesC0785b;
        this.f1938b = editor;
    }

    /* JADX INFO: renamed from: a */
    public final void m1464a() {
        if (this.f1940d.getAndSet(false)) {
            SharedPreferencesC0785b sharedPreferencesC0785b = this.f1937a;
            for (String str : ((HashMap) sharedPreferencesC0785b.getAll()).keySet()) {
                if (!this.f1939c.contains(str) && !SharedPreferencesC0785b.m1467c(str)) {
                    this.f1938b.remove(sharedPreferencesC0785b.m1468a(str));
                }
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        m1464a();
        this.f1938b.apply();
        m1465b();
        this.f1939c.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m1465b() {
        SharedPreferencesC0785b sharedPreferencesC0785b = this.f1937a;
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC0785b.f1942b) {
            Iterator it = this.f1939c.iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC0785b, (String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1466c(String str, byte[] bArr) {
        SharedPreferencesC0785b sharedPreferencesC0785b = this.f1937a;
        sharedPreferencesC0785b.getClass();
        if (SharedPreferencesC0785b.m1467c(str)) {
            throw new SecurityException(AbstractC1664d0.m3551a(str, " is a reserved key for the encryption keyset."));
        }
        this.f1939c.add(str);
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strM1468a = sharedPreferencesC0785b.m1468a(str);
            try {
                Pair pair = new Pair(strM1468a, new String(AbstractC1711f.m3625b(sharedPreferencesC0785b.f1944d.mo1514a(bArr, strM1468a.getBytes(StandardCharsets.UTF_8))), "US-ASCII"));
                this.f1938b.putString((String) pair.first, (String) pair.second);
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not encrypt data: " + e3.getMessage(), e3);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f1940d.set(true);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1939c;
        m1464a();
        try {
            return this.f1938b.commit();
        } finally {
            m1465b();
            copyOnWriteArrayList.clear();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.putInt(5);
        byteBufferAllocate.put(z3 ? (byte) 1 : (byte) 0);
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt(4);
        byteBufferAllocate.putFloat(f2);
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt(2);
        byteBufferAllocate.putInt(i3);
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.putInt(3);
        byteBufferAllocate.putLong(j3);
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            str2 = "__NULL__";
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.put(bytes);
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        if (set == null) {
            set = new C1893c(0);
            set.add("__NULL__");
        }
        ArrayList<byte[]> arrayList = new ArrayList(set.size());
        int size = set.size() * 4;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
            arrayList.add(bytes);
            size += bytes.length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
        byteBufferAllocate.putInt(1);
        for (byte[] bArr : arrayList) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        m1466c(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        SharedPreferencesC0785b sharedPreferencesC0785b = this.f1937a;
        sharedPreferencesC0785b.getClass();
        if (SharedPreferencesC0785b.m1467c(str)) {
            throw new SecurityException(AbstractC1664d0.m3551a(str, " is a reserved key for the encryption keyset."));
        }
        this.f1938b.remove(sharedPreferencesC0785b.m1468a(str));
        this.f1939c.add(str);
        return this;
    }
}
