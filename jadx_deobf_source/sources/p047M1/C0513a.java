package p047M1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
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
import p003A2.AbstractC0010h;
import p009C0.C0098d;
import p033I1.C0271C;
import p051N1.EnumC0548a;
import p051N1.EnumC0550c;
import p077V.AbstractC0786c;
import p077V.AbstractC0787d;
import p077V.SharedPreferencesC0785b;
import p077V.SharedPreferencesEditorC0784a;
import p084X0.AbstractC0818b;
import p084X0.InterfaceC0817a;
import p084X0.InterfaceC0819c;
import p087Y0.AbstractC0837a;
import p101c1.AbstractC1050e;
import p105d1.C1320a;
import p128k.C1694s0;

/* JADX INFO: renamed from: M1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0513a {

    /* JADX INFO: renamed from: b */
    public final Context f1197b;

    /* JADX INFO: renamed from: d */
    public Map f1199d;

    /* JADX INFO: renamed from: f */
    public SharedPreferences f1201f;

    /* JADX INFO: renamed from: g */
    public C0098d f1202g;

    /* JADX INFO: renamed from: h */
    public C0271C f1203h;

    /* JADX INFO: renamed from: c */
    public String f1198c = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";

    /* JADX INFO: renamed from: e */
    public String f1200e = "FlutterSecureStorage";

    /* JADX INFO: renamed from: i */
    public Boolean f1204i = Boolean.FALSE;

    /* JADX INFO: renamed from: a */
    public final Charset f1196a = StandardCharsets.UTF_8;

    public C0513a(Context context, HashMap map) {
        this.f1199d = map;
        this.f1197b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m1050a(SharedPreferences sharedPreferences, SharedPreferencesC0785b sharedPreferencesC0785b) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f1198c)) {
                    String strM1051b = m1051b((String) value);
                    SharedPreferencesEditorC0784a sharedPreferencesEditorC0784a = (SharedPreferencesEditorC0784a) sharedPreferencesC0785b.edit();
                    sharedPreferencesEditorC0784a.putString(key, strM1051b);
                    sharedPreferencesEditorC0784a.apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            this.f1203h.getClass();
            editorEdit.remove("FlutterSecureSAlgorithmKey");
            editorEdit.remove("FlutterSecureSAlgorithmStorage");
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "Data migration failed", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m1051b(String str) {
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        C0098d c0098d = this.f1202g;
        int iMo446x = c0098d.mo446x();
        byte[] bArr = new byte[iMo446x];
        System.arraycopy(bArrDecode, 0, bArr, 0, iMo446x);
        AlgorithmParameterSpec algorithmParameterSpecMo447y = c0098d.mo447y(bArr);
        int length = bArrDecode.length - c0098d.mo446x();
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrDecode, iMo446x, bArr2, 0, length);
        Key key = (Key) c0098d.f126i;
        Cipher cipher = (Cipher) c0098d.f125h;
        cipher.init(2, key, algorithmParameterSpecMo447y);
        return new String(cipher.doFinal(bArr2), this.f1196a);
    }

    /* JADX INFO: renamed from: c */
    public final void m1052c() {
        m1053d();
        String str = this.f1200e;
        Context context = this.f1197b;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (this.f1202g == null) {
            try {
                m1055f(sharedPreferences);
            } catch (Exception e) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e);
            }
        }
        if (!m1054e()) {
            this.f1201f = sharedPreferences;
            return;
        }
        try {
            SharedPreferencesC0785b sharedPreferencesC0785bM1056g = m1056g(context);
            this.f1201f = sharedPreferencesC0785bM1056g;
            m1050a(sharedPreferences, sharedPreferencesC0785bM1056g);
        } catch (Exception e3) {
            Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e3);
            this.f1201f = sharedPreferences;
            this.f1204i = Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1053d() {
        if (this.f1199d.containsKey("sharedPreferencesName") && !((String) this.f1199d.get("sharedPreferencesName")).isEmpty()) {
            this.f1200e = (String) this.f1199d.get("sharedPreferencesName");
        }
        if (!this.f1199d.containsKey("preferencesKeyPrefix") || ((String) this.f1199d.get("preferencesKeyPrefix")).isEmpty()) {
            return;
        }
        this.f1198c = (String) this.f1199d.get("preferencesKeyPrefix");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1054e() {
        return !this.f1204i.booleanValue() && this.f1199d.containsKey("encryptedSharedPreferences") && this.f1199d.get("encryptedSharedPreferences").equals("true");
    }

    /* JADX INFO: renamed from: f */
    public final void m1055f(SharedPreferences sharedPreferences) {
        Map map = this.f1199d;
        C0271C c0271c = new C0271C();
        c0271c.f546f = EnumC0548a.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmKey", "RSA_ECB_PKCS1Padding"));
        c0271c.f547g = EnumC0550c.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmStorage", "AES_CBC_PKCS7Padding"));
        Object obj = map.get("keyCipherAlgorithm");
        EnumC0548a enumC0548aValueOf = EnumC0548a.valueOf(obj != null ? obj.toString() : "RSA_ECB_PKCS1Padding");
        int i3 = enumC0548aValueOf.f1276g;
        int i4 = Build.VERSION.SDK_INT;
        if (i3 > i4) {
            enumC0548aValueOf = EnumC0548a.RSA_ECB_PKCS1Padding;
        }
        c0271c.f548h = enumC0548aValueOf;
        Object obj2 = map.get("storageCipherAlgorithm");
        EnumC0550c enumC0550cValueOf = EnumC0550c.valueOf(obj2 != null ? obj2.toString() : "AES_CBC_PKCS7Padding");
        if (enumC0550cValueOf.f1280g > i4) {
            enumC0550cValueOf = EnumC0550c.AES_CBC_PKCS7Padding;
        }
        c0271c.f549i = enumC0550cValueOf;
        this.f1203h = c0271c;
        boolean zM1054e = m1054e();
        Context context = this.f1197b;
        if (zM1054e) {
            C0271C c0271c2 = this.f1203h;
            this.f1202g = ((EnumC0550c) c0271c2.f547g).f1279f.m151a(context, ((EnumC0548a) c0271c2.f546f).f1275f.m153c(context));
            return;
        }
        C0271C c0271c3 = this.f1203h;
        EnumC0548a enumC0548a = (EnumC0548a) c0271c3.f546f;
        EnumC0550c enumC0550c = (EnumC0550c) c0271c3.f547g;
        EnumC0548a enumC0548a2 = (EnumC0548a) c0271c3.f548h;
        EnumC0550c enumC0550c2 = (EnumC0550c) c0271c3.f549i;
        if (enumC0548a == enumC0548a2 && enumC0550c == enumC0550c2) {
            this.f1202g = enumC0550c2.f1279f.m151a(context, enumC0548a2.f1275f.m153c(context));
            return;
        }
        try {
            this.f1202g = enumC0550c.f1279f.m151a(context, enumC0548a.f1275f.m153c(context));
            HashMap map2 = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f1198c)) {
                    map2.put(key, m1051b((String) value));
                }
            }
            this.f1202g = enumC0550c2.f1279f.m151a(context, enumC0548a2.f1275f.m153c(context));
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry2 : map2.entrySet()) {
                editorEdit.putString((String) entry2.getKey(), Base64.encodeToString(this.f1202g.m438o(((String) entry2.getValue()).getBytes(this.f1196a)), 0));
            }
            editorEdit.putString("FlutterSecureSAlgorithmKey", enumC0548a2.name());
            editorEdit.putString("FlutterSecureSAlgorithmStorage", enumC0550c2.name());
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e);
            this.f1202g = enumC0550c.f1279f.m151a(context, ((EnumC0548a) c0271c3.f546f).f1275f.m153c(context));
        }
    }

    /* JADX INFO: renamed from: g */
    public final SharedPreferencesC0785b m1056g(Context context) {
        C0098d c0098dM1524c;
        C0098d c0098dM1524c2;
        context.getApplicationContext();
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(256).build();
        if (!"_androidx_security_master_key_".equals(AbstractC0786c.m1470a(keyGenParameterSpecBuild))) {
            throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (_androidx_security_master_key_ vs " + AbstractC0786c.m1470a(keyGenParameterSpecBuild));
        }
        if (keyGenParameterSpecBuild == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        Object obj = AbstractC0787d.f1946a;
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
        synchronized (AbstractC0787d.f1946a) {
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
        String str = this.f1200e;
        AbstractC1050e.m2261a();
        AbstractC0837a.m1542a();
        Context applicationContext = context.getApplicationContext();
        C1694s0 c1694s0 = new C1694s0();
        c1694s0.f4683k = AbstractC0818b.m1516a("AES256_SIV");
        if (applicationContext == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        c1694s0.f4678f = applicationContext;
        c1694s0.f4679g = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
        c1694s0.f4680h = str;
        String strM17l = AbstractC0010h.m17l("android-keystore://", keystoreAlias2);
        if (!strM17l.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c1694s0.f4681i = strM17l;
        C1320a c1320aM3594a = c1694s0.m3594a();
        synchronized (c1320aM3594a) {
            c0098dM1524c = c1320aM3594a.f3472a.m1524c();
        }
        C1694s0 c1694s02 = new C1694s0();
        c1694s02.f4683k = AbstractC0818b.m1516a("AES256_GCM");
        c1694s02.f4678f = applicationContext;
        c1694s02.f4679g = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
        c1694s02.f4680h = str;
        String strM17l2 = AbstractC0010h.m17l("android-keystore://", keystoreAlias2);
        if (!strM17l2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c1694s02.f4681i = strM17l2;
        C1320a c1320aM3594a2 = c1694s02.m3594a();
        synchronized (c1320aM3594a2) {
            c0098dM1524c2 = c1320aM3594a2.f3472a.m1524c();
        }
        return new SharedPreferencesC0785b(str, applicationContext.getSharedPreferences(str, 0), (InterfaceC0817a) c0098dM1524c2.m448z(InterfaceC0817a.class), (InterfaceC0819c) c0098dM1524c.m448z(InterfaceC0819c.class));
    }

    /* JADX INFO: renamed from: h */
    public final HashMap m1057h() {
        m1052c();
        Map<String, ?> all = this.f1201f.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.f1198c)) {
                String strReplaceFirst = entry.getKey().replaceFirst(this.f1198c + '_', "");
                if (m1054e()) {
                    map.put(strReplaceFirst, (String) entry.getValue());
                } else {
                    map.put(strReplaceFirst, m1051b((String) entry.getValue()));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: i */
    public final void m1058i(String str, String str2) {
        m1052c();
        SharedPreferences.Editor editorEdit = this.f1201f.edit();
        if (m1054e()) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.putString(str, Base64.encodeToString(this.f1202g.m438o(str2.getBytes(this.f1196a)), 0));
        }
        editorEdit.apply();
    }
}
