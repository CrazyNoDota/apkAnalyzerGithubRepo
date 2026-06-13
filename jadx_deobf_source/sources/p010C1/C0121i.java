package p010C1;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: renamed from: C1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0121i {

    /* JADX INFO: renamed from: a */
    public static final byte f184a = Byte.parseByte("01110000", 2);

    /* JADX INFO: renamed from: b */
    public static final byte f185b = Byte.parseByte("00001111", 2);

    /* JADX INFO: renamed from: a */
    public static String m476a() {
        UUID uuidRandomUUID = UUID.randomUUID();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[17]);
        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        byte b3 = bArrArray[0];
        bArrArray[16] = b3;
        bArrArray[0] = (byte) ((b3 & f185b) | f184a);
        return new String(Base64.encode(bArrArray, 11), Charset.defaultCharset()).substring(0, 22);
    }
}
