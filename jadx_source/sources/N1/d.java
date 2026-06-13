package N1;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public final class d extends C0.d {
    @Override // C0.d
    public final String s() {
        return "VGhpcyBpcyB0aGUga2V5IGZvcihBIHNlY3XyZZBzdG9yYWdlIEFFUyBLZXkK";
    }

    @Override // C0.d
    public final Cipher t() {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // C0.d
    public final int x() {
        return 12;
    }

    @Override // C0.d
    public final AlgorithmParameterSpec y(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
