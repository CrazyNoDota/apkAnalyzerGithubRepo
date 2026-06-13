package p051N1;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import p009C0.C0098d;

/* JADX INFO: renamed from: N1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0551d extends C0098d {
    @Override // p009C0.C0098d
    /* JADX INFO: renamed from: s */
    public final String mo441s() {
        return "VGhpcyBpcyB0aGUga2V5IGZvcihBIHNlY3XyZZBzdG9yYWdlIEFFUyBLZXkK";
    }

    @Override // p009C0.C0098d
    /* JADX INFO: renamed from: t */
    public final Cipher mo442t() {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // p009C0.C0098d
    /* JADX INFO: renamed from: x */
    public final int mo446x() {
        return 12;
    }

    @Override // p009C0.C0098d
    /* JADX INFO: renamed from: y */
    public final AlgorithmParameterSpec mo447y(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
