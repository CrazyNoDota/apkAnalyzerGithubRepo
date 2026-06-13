package p077V;

import android.security.keystore.KeyGenParameterSpec;

/* JADX INFO: renamed from: V.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0787d {

    /* JADX INFO: renamed from: a */
    public static final Object f1946a;

    static {
        new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
        f1946a = new Object();
    }
}
