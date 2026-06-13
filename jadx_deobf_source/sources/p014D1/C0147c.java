package p014D1;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: renamed from: D1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0147c {

    /* JADX INFO: renamed from: c */
    public static final String[] f239c = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f240a;

    /* JADX INFO: renamed from: b */
    public final String f241b;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0147c(p137m1.C1825g r4) {
        /*
            r3 = this;
            r3.<init>()
            r4.m3742a()
            java.lang.String r0 = "com.google.android.gms.appid"
            r1 = 0
            android.content.Context r2 = r4.f5092a
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            r3.f240a = r0
            r4.m3742a()
            m1.h r0 = r4.f5094c
            java.lang.String r1 = r0.f5106e
            if (r1 == 0) goto L1b
            goto L48
        L1b:
            r4.m3742a()
            java.lang.String r4 = "1:"
            java.lang.String r1 = r0.f5103b
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L31
            java.lang.String r4 = "2:"
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L31
            goto L48
        L31:
            java.lang.String r4 = ":"
            java.lang.String[] r4 = r1.split(r4)
            int r0 = r4.length
            r1 = 4
            r2 = 0
            if (r0 == r1) goto L3e
        L3c:
            r1 = r2
            goto L48
        L3e:
            r0 = 1
            r1 = r4[r0]
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L48
            goto L3c
        L48:
            r3.f241b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p014D1.C0147c.<init>(m1.g):void");
    }

    /* JADX INFO: renamed from: a */
    public final String m501a() {
        PublicKey publicKeyGeneratePublic;
        synchronized (this.f240a) {
            String strEncodeToString = null;
            String string = this.f240a.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            try {
                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 8)));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                Log.w("ContentValues", "Invalid key stored " + e);
                publicKeyGeneratePublic = null;
            }
            if (publicKeyGeneratePublic == null) {
                return null;
            }
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
            } catch (NoSuchAlgorithmException unused) {
                Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            }
            return strEncodeToString;
        }
    }
}
