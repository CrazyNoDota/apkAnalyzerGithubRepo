package M1;

import A2.h;
import I1.C;
import Y0.AbstractC0117a;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import c1.AbstractC0191e;
import d1.C0307a;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import k.s0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1148b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f1150d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f1151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0.d f1152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C f1153h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1149c = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";
    public String e = "FlutterSecureStorage";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f1154i = Boolean.FALSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f1147a = StandardCharsets.UTF_8;

    public a(Context context, HashMap map) {
        this.f1150d = map;
        this.f1148b = context.getApplicationContext();
    }

    public final void a(SharedPreferences sharedPreferences, V.b bVar) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f1149c)) {
                    String strB = b((String) value);
                    V.a aVar = (V.a) bVar.edit();
                    aVar.putString(key, strB);
                    aVar.apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            this.f1153h.getClass();
            editorEdit.remove("FlutterSecureSAlgorithmKey");
            editorEdit.remove("FlutterSecureSAlgorithmStorage");
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "Data migration failed", e);
        }
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        C0.d dVar = this.f1152g;
        int iX = dVar.x();
        byte[] bArr = new byte[iX];
        System.arraycopy(bArrDecode, 0, bArr, 0, iX);
        AlgorithmParameterSpec algorithmParameterSpecY = dVar.y(bArr);
        int length = bArrDecode.length - dVar.x();
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrDecode, iX, bArr2, 0, length);
        Key key = (Key) dVar.f117i;
        Cipher cipher = (Cipher) dVar.f116h;
        cipher.init(2, key, algorithmParameterSpecY);
        return new String(cipher.doFinal(bArr2), this.f1147a);
    }

    public final void c() {
        d();
        String str = this.e;
        Context context = this.f1148b;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (this.f1152g == null) {
            try {
                f(sharedPreferences);
            } catch (Exception e) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e);
            }
        }
        if (!e()) {
            this.f1151f = sharedPreferences;
            return;
        }
        try {
            V.b bVarG = g(context);
            this.f1151f = bVarG;
            a(sharedPreferences, bVarG);
        } catch (Exception e3) {
            Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e3);
            this.f1151f = sharedPreferences;
            this.f1154i = Boolean.TRUE;
        }
    }

    public final void d() {
        if (this.f1150d.containsKey("sharedPreferencesName") && !((String) this.f1150d.get("sharedPreferencesName")).isEmpty()) {
            this.e = (String) this.f1150d.get("sharedPreferencesName");
        }
        if (!this.f1150d.containsKey("preferencesKeyPrefix") || ((String) this.f1150d.get("preferencesKeyPrefix")).isEmpty()) {
            return;
        }
        this.f1149c = (String) this.f1150d.get("preferencesKeyPrefix");
    }

    public final boolean e() {
        return !this.f1154i.booleanValue() && this.f1150d.containsKey("encryptedSharedPreferences") && this.f1150d.get("encryptedSharedPreferences").equals("true");
    }

    public final void f(SharedPreferences sharedPreferences) {
        Map map = this.f1150d;
        C c3 = new C();
        c3.f512f = N1.a.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmKey", "RSA_ECB_PKCS1Padding"));
        c3.f513g = N1.c.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmStorage", "AES_CBC_PKCS7Padding"));
        Object obj = map.get("keyCipherAlgorithm");
        N1.a aVarValueOf = N1.a.valueOf(obj != null ? obj.toString() : "RSA_ECB_PKCS1Padding");
        int i3 = aVarValueOf.f1226g;
        int i4 = Build.VERSION.SDK_INT;
        if (i3 > i4) {
            aVarValueOf = N1.a.RSA_ECB_PKCS1Padding;
        }
        c3.f514h = aVarValueOf;
        Object obj2 = map.get("storageCipherAlgorithm");
        N1.c cVarValueOf = N1.c.valueOf(obj2 != null ? obj2.toString() : "AES_CBC_PKCS7Padding");
        if (cVarValueOf.f1230g > i4) {
            cVarValueOf = N1.c.AES_CBC_PKCS7Padding;
        }
        c3.f515i = cVarValueOf;
        this.f1153h = c3;
        boolean zE = e();
        Context context = this.f1148b;
        if (zE) {
            C c4 = this.f1153h;
            this.f1152g = ((N1.c) c4.f513g).f1229f.a(context, ((N1.a) c4.f512f).f1225f.c(context));
            return;
        }
        C c5 = this.f1153h;
        N1.a aVar = (N1.a) c5.f512f;
        N1.c cVar = (N1.c) c5.f513g;
        N1.a aVar2 = (N1.a) c5.f514h;
        N1.c cVar2 = (N1.c) c5.f515i;
        if (aVar == aVar2 && cVar == cVar2) {
            this.f1152g = cVar2.f1229f.a(context, aVar2.f1225f.c(context));
            return;
        }
        try {
            this.f1152g = cVar.f1229f.a(context, aVar.f1225f.c(context));
            HashMap map2 = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f1149c)) {
                    map2.put(key, b((String) value));
                }
            }
            this.f1152g = cVar2.f1229f.a(context, aVar2.f1225f.c(context));
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry2 : map2.entrySet()) {
                editorEdit.putString((String) entry2.getKey(), Base64.encodeToString(this.f1152g.o(((String) entry2.getValue()).getBytes(this.f1147a)), 0));
            }
            editorEdit.putString("FlutterSecureSAlgorithmKey", aVar2.name());
            editorEdit.putString("FlutterSecureSAlgorithmStorage", cVar2.name());
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e);
            this.f1152g = cVar.f1229f.a(context, ((N1.a) c5.f512f).f1225f.c(context));
        }
    }

    public final V.b g(Context context) {
        C0.d dVarC;
        C0.d dVarC2;
        context.getApplicationContext();
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(256).build();
        if (!"_androidx_security_master_key_".equals(V.c.a(keyGenParameterSpecBuild))) {
            throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (_androidx_security_master_key_ vs " + V.c.a(keyGenParameterSpecBuild));
        }
        if (keyGenParameterSpecBuild == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        Object obj = V.d.f1859a;
        if (keyGenParameterSpecBuild.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + keyGenParameterSpecBuild.getKeySize() + " bits");
        }
        if (!Arrays.equals(keyGenParameterSpecBuild.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(keyGenParameterSpecBuild.getBlockModes()));
        }
        if (keyGenParameterSpecBuild.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + keyGenParameterSpecBuild.getPurposes());
        }
        if (!Arrays.equals(keyGenParameterSpecBuild.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(keyGenParameterSpecBuild.getEncryptionPaddings()));
        }
        if (keyGenParameterSpecBuild.isUserAuthenticationRequired() && keyGenParameterSpecBuild.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        synchronized (V.d.f1859a) {
            String keystoreAlias = keyGenParameterSpecBuild.getKeystoreAlias();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(keystoreAlias)) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(keyGenParameterSpecBuild);
                    keyGenerator.generateKey();
                } catch (ProviderException e) {
                    throw new GeneralSecurityException(e.getMessage(), e);
                }
            }
        }
        String keystoreAlias2 = keyGenParameterSpecBuild.getKeystoreAlias();
        String str = this.e;
        AbstractC0191e.a();
        AbstractC0117a.a();
        Context applicationContext = context.getApplicationContext();
        s0 s0Var = new s0();
        s0Var.f4472k = X0.b.a("AES256_SIV");
        if (applicationContext == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        s0Var.f4467f = applicationContext;
        s0Var.f4468g = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
        s0Var.f4469h = str;
        String strL = h.l("android-keystore://", keystoreAlias2);
        if (!strL.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        s0Var.f4470i = strL;
        C0307a c0307aA = s0Var.a();
        synchronized (c0307aA) {
            dVarC = c0307aA.f3323a.c();
        }
        s0 s0Var2 = new s0();
        s0Var2.f4472k = X0.b.a("AES256_GCM");
        s0Var2.f4467f = applicationContext;
        s0Var2.f4468g = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
        s0Var2.f4469h = str;
        String strL2 = h.l("android-keystore://", keystoreAlias2);
        if (!strL2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        s0Var2.f4470i = strL2;
        C0307a c0307aA2 = s0Var2.a();
        synchronized (c0307aA2) {
            dVarC2 = c0307aA2.f3323a.c();
        }
        return new V.b(str, applicationContext.getSharedPreferences(str, 0), (X0.a) dVarC2.z(X0.a.class), (X0.c) dVarC.z(X0.c.class));
    }

    public final HashMap h() {
        c();
        Map<String, ?> all = this.f1151f.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.f1149c)) {
                String strReplaceFirst = entry.getKey().replaceFirst(this.f1149c + '_', "");
                if (e()) {
                    map.put(strReplaceFirst, (String) entry.getValue());
                } else {
                    map.put(strReplaceFirst, b((String) entry.getValue()));
                }
            }
        }
        return map;
    }

    public final void i(String str, String str2) {
        c();
        SharedPreferences.Editor editorEdit = this.f1151f.edit();
        if (e()) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.putString(str, Base64.encodeToString(this.f1152g.o(str2.getBytes(this.f1147a)), 0));
        }
        editorEdit.apply();
    }
}
