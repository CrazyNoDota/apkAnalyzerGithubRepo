package V;

import M.j;
import M.k;
import android.content.SharedPreferences;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import k.d0;
import k1.f;
import o.C0610c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f1855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1856b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X0.a f1858d;
    public final X0.c e;

    public b(String str, SharedPreferences sharedPreferences, X0.a aVar, X0.c cVar) {
        this.f1857c = str;
        this.f1855a = sharedPreferences;
        this.f1858d = aVar;
        this.e = cVar;
    }

    public static boolean c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(f.b(this.e.a(str.getBytes(StandardCharsets.UTF_8), this.f1857c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not encrypt key. " + e3.getMessage(), e3);
        }
    }

    public final Object b(String str) {
        String str2;
        if (c(str)) {
            throw new SecurityException(d0.a(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strA = a(str);
            String string = this.f1855a.getString(strA, null);
            if (string == null) {
                return null;
            }
            byte[] bArrA = f.a(string);
            X0.a aVar = this.f1858d;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aVar.b(bArrA, strA.getBytes(charset)));
            byteBufferWrap.position(0);
            int i3 = byteBufferWrap.getInt();
            int i4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? 0 : 6 : 5 : 4 : 3 : 2 : 1;
            if (i4 == 0) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i3);
            }
            int iB = j.b(i4);
            if (iB == 0) {
                int i5 = byteBufferWrap.getInt();
                ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                byteBufferWrap.limit(i5);
                String string2 = charset.decode(byteBufferSlice).toString();
                if (string2.equals("__NULL__")) {
                    return null;
                }
                return string2;
            }
            if (iB == 1) {
                C0610c c0610c = new C0610c(0);
                while (byteBufferWrap.hasRemaining()) {
                    int i6 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                    byteBufferSlice2.limit(i6);
                    byteBufferWrap.position(byteBufferWrap.position() + i6);
                    c0610c.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                }
                if (c0610c.f5041h == 1 && "__NULL__".equals(c0610c.f5040g[0])) {
                    return null;
                }
                return c0610c;
            }
            if (iB == 2) {
                return Integer.valueOf(byteBufferWrap.getInt());
            }
            if (iB == 3) {
                return Long.valueOf(byteBufferWrap.getLong());
            }
            if (iB == 4) {
                return Float.valueOf(byteBufferWrap.getFloat());
            }
            if (iB == 5) {
                return Boolean.valueOf(byteBufferWrap.get() != 0);
            }
            switch (i4) {
                case 1:
                    str2 = "STRING";
                    break;
                case 2:
                    str2 = "STRING_SET";
                    break;
                case 3:
                    str2 = "INT";
                    break;
                case 4:
                    str2 = "LONG";
                    break;
                case 5:
                    str2 = "FLOAT";
                    break;
                case k.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "BOOLEAN";
                    break;
                default:
                    str2 = "null";
                    break;
            }
            throw new SecurityException("Unhandled type for encrypted pref value: ".concat(str2));
        } catch (GeneralSecurityException e) {
            throw new SecurityException("Could not decrypt value. " + e.getMessage(), e);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (c(str)) {
            throw new SecurityException(d0.a(str, " is a reserved key for the encryption keyset."));
        }
        return this.f1855a.contains(a(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new a(this, this.f1855a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f1855a.getAll().entrySet()) {
            if (!c(entry.getKey())) {
                try {
                    String str = new String(this.e.b(f.a(entry.getKey()), this.f1857c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, b(str));
                } catch (GeneralSecurityException e) {
                    throw new SecurityException("Could not decrypt key. " + e.getMessage(), e);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z3) {
        Object objB = b(str);
        return objB instanceof Boolean ? ((Boolean) objB).booleanValue() : z3;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        Object objB = b(str);
        return objB instanceof Float ? ((Float) objB).floatValue() : f2;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i3) {
        Object objB = b(str);
        return objB instanceof Integer ? ((Integer) objB).intValue() : i3;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j3) {
        Object objB = b(str);
        return objB instanceof Long ? ((Long) objB).longValue() : j3;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objB = b(str);
        return objB instanceof String ? (String) objB : str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object objB = b(str);
        Set c0610c = objB instanceof Set ? (Set) objB : new C0610c(0);
        return c0610c.size() > 0 ? c0610c : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f1856b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f1856b.remove(onSharedPreferenceChangeListener);
    }
}
