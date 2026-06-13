package p051N1;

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
import p003A2.AbstractC0010h;
import p183z1.C2186g;

/* JADX INFO: renamed from: N1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0549b extends C2186g {
    @Override // p183z1.C2186g
    /* JADX INFO: renamed from: o */
    public final String mo1076o() {
        return ((Context) this.f5877h).getPackageName() + ".FlutterSecureStoragePluginKeyOAEP";
    }

    @Override // p183z1.C2186g
    /* JADX INFO: renamed from: q */
    public final AlgorithmParameterSpec mo1077q() {
        return new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
    }

    @Override // p183z1.C2186g
    /* JADX INFO: renamed from: u */
    public final Cipher mo1078u() {
        return Cipher.getInstance("RSA/ECB/OAEPPadding", "AndroidKeyStoreBCWorkaround");
    }

    @Override // p183z1.C2186g
    /* JADX INFO: renamed from: z */
    public final KeyGenParameterSpec mo1079z(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f5876g;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(AbstractC0010h.m17l("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("OAEPPadding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }
}
