package N1;

import A2.h;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.security.auth.x500.X500Principal;
import z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {
    @Override // z1.g
    public final String o() {
        return ((Context) this.f5613h).getPackageName() + ".FlutterSecureStoragePluginKeyOAEP";
    }

    @Override // z1.g
    public final AlgorithmParameterSpec q() {
        return new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
    }

    @Override // z1.g
    public final Cipher u() {
        return Cipher.getInstance("RSA/ECB/OAEPPadding", "AndroidKeyStoreBCWorkaround");
    }

    @Override // z1.g
    public final KeyGenParameterSpec z(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f5612g;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(h.l("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("OAEPPadding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }
}
