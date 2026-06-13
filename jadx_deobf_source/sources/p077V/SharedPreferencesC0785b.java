package p077V;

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
import p045M.AbstractC0509j;
import p045M.C0510k;
import p084X0.InterfaceC0817a;
import p084X0.InterfaceC0819c;
import p128k.AbstractC1664d0;
import p130k1.AbstractC1711f;
import p143o.C1893c;

/* JADX INFO: renamed from: V.b */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesC0785b implements SharedPreferences {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f1941a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f1942b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public final String f1943c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0817a f1944d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0819c f1945e;

    public SharedPreferencesC0785b(String str, SharedPreferences sharedPreferences, InterfaceC0817a interfaceC0817a, InterfaceC0819c interfaceC0819c) {
        this.f1943c = str;
        this.f1941a = sharedPreferences;
        this.f1944d = interfaceC0817a;
        this.f1945e = interfaceC0819c;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1467c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m1468a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(AbstractC1711f.m3625b(this.f1945e.mo1517a(str.getBytes(StandardCharsets.UTF_8), this.f1943c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not encrypt key. " + e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m1469b(String str) {
        String str2;
        if (m1467c(str)) {
            throw new SecurityException(AbstractC1664d0.m3551a(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strM1468a = m1468a(str);
            String string = this.f1941a.getString(strM1468a, null);
            if (string == null) {
                return null;
            }
            byte[] bArrM3624a = AbstractC1711f.m3624a(string);
            InterfaceC0817a interfaceC0817a = this.f1944d;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(interfaceC0817a.mo1515b(bArrM3624a, strM1468a.getBytes(charset)));
            byteBufferWrap.position(0);
            int i3 = byteBufferWrap.getInt();
            int i4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? 0 : 6 : 5 : 4 : 3 : 2 : 1;
            if (i4 == 0) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i3);
            }
            int iM989b = AbstractC0509j.m989b(i4);
            if (iM989b == 0) {
                int i5 = byteBufferWrap.getInt();
                ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                byteBufferWrap.limit(i5);
                String string2 = charset.decode(byteBufferSlice).toString();
                if (string2.equals("__NULL__")) {
                    return null;
                }
                return string2;
            }
            if (iM989b == 1) {
                C1893c c1893c = new C1893c(0);
                while (byteBufferWrap.hasRemaining()) {
                    int i6 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                    byteBufferSlice2.limit(i6);
                    byteBufferWrap.position(byteBufferWrap.position() + i6);
                    c1893c.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                }
                if (c1893c.f5275h == 1 && "__NULL__".equals(c1893c.f5274g[0])) {
                    return null;
                }
                return c1893c;
            }
            if (iM989b == 2) {
                return Integer.valueOf(byteBufferWrap.getInt());
            }
            if (iM989b == 3) {
                return Long.valueOf(byteBufferWrap.getLong());
            }
            if (iM989b == 4) {
                return Float.valueOf(byteBufferWrap.getFloat());
            }
            if (iM989b == 5) {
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
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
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
        if (m1467c(str)) {
            throw new SecurityException(AbstractC1664d0.m3551a(str, " is a reserved key for the encryption keyset."));
        }
        return this.f1941a.contains(m1468a(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC0784a(this, this.f1941a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f1941a.getAll().entrySet()) {
            if (!m1467c(entry.getKey())) {
                try {
                    String str = new String(this.f1945e.mo1518b(AbstractC1711f.m3624a(entry.getKey()), this.f1943c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, m1469b(str));
                } catch (GeneralSecurityException e) {
                    throw new SecurityException("Could not decrypt key. " + e.getMessage(), e);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z3) {
        Object objM1469b = m1469b(str);
        return objM1469b instanceof Boolean ? ((Boolean) objM1469b).booleanValue() : z3;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        Object objM1469b = m1469b(str);
        return objM1469b instanceof Float ? ((Float) objM1469b).floatValue() : f2;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i3) {
        Object objM1469b = m1469b(str);
        return objM1469b instanceof Integer ? ((Integer) objM1469b).intValue() : i3;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j3) {
        Object objM1469b = m1469b(str);
        return objM1469b instanceof Long ? ((Long) objM1469b).longValue() : j3;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objM1469b = m1469b(str);
        return objM1469b instanceof String ? (String) objM1469b : str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object objM1469b = m1469b(str);
        Set c1893c = objM1469b instanceof Set ? (Set) objM1469b : new C1893c(0);
        return c1893c.size() > 0 ? c1893c : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f1942b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f1942b.remove(onSharedPreferenceChangeListener);
    }
}
