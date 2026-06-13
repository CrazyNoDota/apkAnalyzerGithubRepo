package p064R;

import android.content.pm.PackageInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p003A2.AbstractC0010h;
import p013D0.C0136g;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: R.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0638f {

    /* JADX INFO: renamed from: a */
    public static final C0136g f1499a = new C0136g(5);

    /* JADX INFO: renamed from: b */
    public static final byte[] f1500b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c */
    public static final byte[] f1501c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f1502d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f1503e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f */
    public static final byte[] f1504f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g */
    public static final byte[] f1505g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h */
    public static final byte[] f1506h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f1507i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j */
    public static final byte[] f1508j = {48, 48, 50, 0};

    /* JADX INFO: renamed from: a */
    public static byte[] m1185a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m1186b(C0635c[] c0635cArr, byte[] bArr) throws IOException {
        int length = 0;
        for (C0635c c0635c : c0635cArr) {
            length += ((((c0635c.f1496g * 2) + 7) & (-8)) / 8) + (c0635c.f1494e * 2) + m1188d(bArr, c0635c.f1490a, c0635c.f1491b).getBytes(StandardCharsets.UTF_8).length + 16 + c0635c.f1495f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f1504f)) {
            for (C0635c c0635c2 : c0635cArr) {
                m1200p(byteArrayOutputStream, c0635c2, m1188d(bArr, c0635c2.f1490a, c0635c2.f1491b));
                m1202r(byteArrayOutputStream, c0635c2);
                int[] iArr = c0635c2.f1497h;
                int length2 = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length2) {
                    int i5 = iArr[i3];
                    m1205u(byteArrayOutputStream, i5 - i4);
                    i3++;
                    i4 = i5;
                }
                m1201q(byteArrayOutputStream, c0635c2);
            }
        } else {
            for (C0635c c0635c3 : c0635cArr) {
                m1200p(byteArrayOutputStream, c0635c3, m1188d(bArr, c0635c3.f1490a, c0635c3.f1491b));
            }
            for (C0635c c0635c4 : c0635cArr) {
                m1202r(byteArrayOutputStream, c0635c4);
                int[] iArr2 = c0635c4.f1497h;
                int length3 = iArr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length3) {
                    int i8 = iArr2[i6];
                    m1205u(byteArrayOutputStream, i8 - i7);
                    i6++;
                    i7 = i8;
                }
                m1201q(byteArrayOutputStream, c0635c4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1187c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z3 = true;
        for (File file2 : fileArrListFiles) {
            z3 = m1187c(file2) && z3;
        }
        return z3;
    }

    /* JADX INFO: renamed from: d */
    public static String m1188d(byte[] bArr, String str, String str2) {
        byte[] bArr2 = f1506h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f1505g;
        String str3 = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return AbstractC1664d0.m3553c(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m1189e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m1190f(InputStream inputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = inputStream.read(bArr, i4, i3 - i4);
            if (i5 < 0) {
                throw new IllegalStateException(AbstractC0010h.m15j("Not enough bytes to read: ", i3));
            }
            i4 += i5;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m1191g(ByteArrayInputStream byteArrayInputStream, int i3) {
        int[] iArr = new int[i3];
        int iM1197m = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iM1197m += (int) m1197m(byteArrayInputStream, 2);
            iArr[i4] = iM1197m;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m1192h(FileInputStream fileInputStream, int i3, int i4) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i4];
            byte[] bArr2 = new byte[2048];
            int i5 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i5 < i3) {
                int i6 = fileInputStream.read(bArr2);
                if (i6 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i3 + " bytes");
                }
                inflater.setInput(bArr2, 0, i6);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i4 - iInflate);
                    i5 += i6;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i5 == i3) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i3 + " actual=" + i5);
        } finally {
            inflater.end();
        }
    }

    /* JADX INFO: renamed from: i */
    public static C0635c[] m1193i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C0635c[] c0635cArr) throws IOException {
        byte[] bArr3 = f1507i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f1508j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM1197m = (int) m1197m(fileInputStream, 2);
            byte[] bArrM1192h = m1192h(fileInputStream, (int) m1197m(fileInputStream, 4), (int) m1197m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM1192h);
            try {
                C0635c[] c0635cArrM1195k = m1195k(byteArrayInputStream, bArr2, iM1197m, c0635cArr);
                byteArrayInputStream.close();
                return c0635cArrM1195k;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f1502d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM1197m2 = (int) m1197m(fileInputStream, 1);
        byte[] bArrM1192h2 = m1192h(fileInputStream, (int) m1197m(fileInputStream, 4), (int) m1197m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM1192h2);
        try {
            C0635c[] c0635cArrM1194j = m1194j(byteArrayInputStream2, iM1197m2, c0635cArr);
            byteArrayInputStream2.close();
            return c0635cArrM1194j;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: j */
    public static C0635c[] m1194j(ByteArrayInputStream byteArrayInputStream, int i3, C0635c[] c0635cArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C0635c[0];
        }
        if (i3 != c0635cArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i3];
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM1197m = (int) m1197m(byteArrayInputStream, 2);
            iArr[i4] = (int) m1197m(byteArrayInputStream, 2);
            strArr[i4] = new String(m1190f(byteArrayInputStream, iM1197m), StandardCharsets.UTF_8);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0635c c0635c = c0635cArr[i5];
            if (!c0635c.f1491b.equals(strArr[i5])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i6 = iArr[i5];
            c0635c.f1494e = i6;
            c0635c.f1497h = m1191g(byteArrayInputStream, i6);
        }
        return c0635cArr;
    }

    /* JADX INFO: renamed from: k */
    public static C0635c[] m1195k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i3, C0635c[] c0635cArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C0635c[0];
        }
        if (i3 != c0635cArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            m1197m(byteArrayInputStream, 2);
            String str = new String(m1190f(byteArrayInputStream, (int) m1197m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM1197m = m1197m(byteArrayInputStream, 4);
            int iM1197m = (int) m1197m(byteArrayInputStream, 2);
            C0635c c0635c = null;
            if (c0635cArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                int i5 = 0;
                while (true) {
                    if (i5 >= c0635cArr.length) {
                        break;
                    }
                    if (c0635cArr[i5].f1491b.equals(strSubstring)) {
                        c0635c = c0635cArr[i5];
                        break;
                    }
                    i5++;
                }
            }
            if (c0635c == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c0635c.f1493d = jM1197m;
            int[] iArrM1191g = m1191g(byteArrayInputStream, iM1197m);
            if (Arrays.equals(bArr, f1506h)) {
                c0635c.f1494e = iM1197m;
                c0635c.f1497h = iArrM1191g;
            }
        }
        return c0635cArr;
    }

    /* JADX INFO: renamed from: l */
    public static C0635c[] m1196l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f1503e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM1197m = (int) m1197m(fileInputStream, 1);
        byte[] bArrM1192h = m1192h(fileInputStream, (int) m1197m(fileInputStream, 4), (int) m1197m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM1192h);
        try {
            C0635c[] c0635cArrM1198n = m1198n(byteArrayInputStream, str, iM1197m);
            byteArrayInputStream.close();
            return c0635cArrM1198n;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m1197m(InputStream inputStream, int i3) throws IOException {
        byte[] bArrM1190f = m1190f(inputStream, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 += ((long) (bArrM1190f[i4] & 255)) << (i4 * 8);
        }
        return j3;
    }

    /* JADX INFO: renamed from: n */
    public static C0635c[] m1198n(ByteArrayInputStream byteArrayInputStream, String str, int i3) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new C0635c[0];
        }
        C0635c[] c0635cArr = new C0635c[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int iM1197m = (int) m1197m(byteArrayInputStream, 2);
            int iM1197m2 = (int) m1197m(byteArrayInputStream, 2);
            c0635cArr[i4] = new C0635c(str, new String(m1190f(byteArrayInputStream, iM1197m), StandardCharsets.UTF_8), m1197m(byteArrayInputStream, 4), iM1197m2, (int) m1197m(byteArrayInputStream, 4), (int) m1197m(byteArrayInputStream, 4), new int[iM1197m2], new TreeMap());
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0635c c0635c = c0635cArr[i5];
            int iAvailable = byteArrayInputStream.available() - c0635c.f1495f;
            int iM1197m3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = c0635c.f1498i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iM1197m3 += (int) m1197m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM1197m3), 1);
                for (int iM1197m4 = (int) m1197m(byteArrayInputStream, 2); iM1197m4 > 0; iM1197m4--) {
                    m1197m(byteArrayInputStream, 2);
                    int iM1197m5 = (int) m1197m(byteArrayInputStream, 1);
                    if (iM1197m5 != 6 && iM1197m5 != 7) {
                        while (iM1197m5 > 0) {
                            m1197m(byteArrayInputStream, 1);
                            for (int iM1197m6 = (int) m1197m(byteArrayInputStream, 1); iM1197m6 > 0; iM1197m6--) {
                                m1197m(byteArrayInputStream, 2);
                            }
                            iM1197m5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c0635c.f1497h = m1191g(byteArrayInputStream, c0635c.f1494e);
            int i6 = c0635c.f1496g;
            BitSet bitSetValueOf = BitSet.valueOf(m1190f(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = bitSetValueOf.get(i7) ? 2 : 0;
                if (bitSetValueOf.get(i7 + i6)) {
                    i8 |= 4;
                }
                if (i8 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                }
            }
        }
        return c0635cArr;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: o */
    public static boolean m1199o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C0635c[] c0635cArr) throws IOException {
        long j3;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f1502d;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f1503e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrM1186b = m1186b(c0635cArr, bArr3);
                m1204t(byteArrayOutputStream, c0635cArr.length, 1);
                m1204t(byteArrayOutputStream, bArrM1186b.length, 4);
                byte[] bArrM1185a = m1185a(bArrM1186b);
                m1204t(byteArrayOutputStream, bArrM1185a.length, 4);
                byteArrayOutputStream.write(bArrM1185a);
                return true;
            }
            byte[] bArr4 = f1505g;
            if (Arrays.equals(bArr, bArr4)) {
                m1204t(byteArrayOutputStream, c0635cArr.length, 1);
                for (C0635c c0635c : c0635cArr) {
                    int size = c0635c.f1498i.size() * 4;
                    String strM1188d = m1188d(bArr4, c0635c.f1490a, c0635c.f1491b);
                    Charset charset = StandardCharsets.UTF_8;
                    m1205u(byteArrayOutputStream, strM1188d.getBytes(charset).length);
                    m1205u(byteArrayOutputStream, c0635c.f1497h.length);
                    m1204t(byteArrayOutputStream, size, 4);
                    m1204t(byteArrayOutputStream, c0635c.f1492c, 4);
                    byteArrayOutputStream.write(strM1188d.getBytes(charset));
                    Iterator it = c0635c.f1498i.keySet().iterator();
                    while (it.hasNext()) {
                        m1205u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m1205u(byteArrayOutputStream, 0);
                    }
                    for (int i4 : c0635c.f1497h) {
                        m1205u(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr5 = f1504f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM1186b2 = m1186b(c0635cArr, bArr5);
                m1204t(byteArrayOutputStream, c0635cArr.length, 1);
                m1204t(byteArrayOutputStream, bArrM1186b2.length, 4);
                byte[] bArrM1185a2 = m1185a(bArrM1186b2);
                m1204t(byteArrayOutputStream, bArrM1185a2.length, 4);
                byteArrayOutputStream.write(bArrM1185a2);
                return true;
            }
            byte[] bArr6 = f1506h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m1205u(byteArrayOutputStream, c0635cArr.length);
            for (C0635c c0635c2 : c0635cArr) {
                String strM1188d2 = m1188d(bArr6, c0635c2.f1490a, c0635c2.f1491b);
                Charset charset2 = StandardCharsets.UTF_8;
                m1205u(byteArrayOutputStream, strM1188d2.getBytes(charset2).length);
                TreeMap treeMap = c0635c2.f1498i;
                m1205u(byteArrayOutputStream, treeMap.size());
                m1205u(byteArrayOutputStream, c0635c2.f1497h.length);
                m1204t(byteArrayOutputStream, c0635c2.f1492c, 4);
                byteArrayOutputStream.write(strM1188d2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m1205u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i5 : c0635c2.f1497h) {
                    m1205u(byteArrayOutputStream, i5);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m1205u(byteArrayOutputStream2, c0635cArr.length);
            int i6 = 2;
            int i7 = 2;
            for (C0635c c0635c3 : c0635cArr) {
                m1204t(byteArrayOutputStream2, c0635c3.f1492c, 4);
                m1204t(byteArrayOutputStream2, c0635c3.f1493d, 4);
                m1204t(byteArrayOutputStream2, c0635c3.f1496g, 4);
                String strM1188d3 = m1188d(bArr2, c0635c3.f1490a, c0635c3.f1491b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM1188d3.getBytes(charset3).length;
                m1205u(byteArrayOutputStream2, length2);
                i7 = i7 + 14 + length2;
                byteArrayOutputStream2.write(strM1188d3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i7 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray.length);
            }
            C0646n c0646n = new C0646n(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c0646n);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < c0635cArr.length) {
                try {
                    C0635c c0635c4 = c0635cArr[i8];
                    m1205u(byteArrayOutputStream3, i8);
                    m1205u(byteArrayOutputStream3, c0635c4.f1494e);
                    i9 = i9 + 4 + (c0635c4.f1494e * 2);
                    int[] iArr = c0635c4.f1497h;
                    int length3 = iArr.length;
                    int i10 = i3;
                    while (i3 < length3) {
                        int i11 = iArr[i3];
                        m1205u(byteArrayOutputStream3, i11 - i10);
                        i3++;
                        i10 = i11;
                    }
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            C0646n c0646n2 = new C0646n(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c0646n2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < c0635cArr.length) {
                try {
                    C0635c c0635c5 = c0635cArr[i12];
                    Iterator it3 = c0635c5.f1498i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        m1201q(byteArrayOutputStream4, c0635c5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            m1202r(byteArrayOutputStream4, c0635c5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            m1205u(byteArrayOutputStream3, i12);
                            int length4 = byteArray3.length + i6 + byteArray4.length;
                            int i14 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m1204t(byteArrayOutputStream3, length4, 4);
                            m1205u(byteArrayOutputStream3, iIntValue);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                            i6 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            C0646n c0646n3 = new C0646n(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c0646n3);
            long j4 = 4;
            long size2 = j4 + j4 + 4 + ((long) (arrayList2.size() * 16));
            m1204t(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                C0646n c0646n4 = (C0646n) arrayList2.get(i15);
                int i16 = c0646n4.f1519a;
                if (i16 == 1) {
                    j3 = 0;
                } else if (i16 == 2) {
                    j3 = 1;
                } else if (i16 == 3) {
                    j3 = 2;
                } else if (i16 == 4) {
                    j3 = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    j3 = 4;
                }
                m1204t(byteArrayOutputStream, j3, 4);
                m1204t(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = c0646n4.f1520b;
                if (c0646n4.f1521c) {
                    long length5 = bArr7.length;
                    byte[] bArrM1185a3 = m1185a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrM1185a3);
                    m1204t(byteArrayOutputStream, bArrM1185a3.length, 4);
                    m1204t(byteArrayOutputStream, length5, 4);
                    length = bArrM1185a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m1204t(byteArrayOutputStream, bArr7.length, 4);
                    m1204t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m1200p(ByteArrayOutputStream byteArrayOutputStream, C0635c c0635c, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        m1205u(byteArrayOutputStream, str.getBytes(charset).length);
        m1205u(byteArrayOutputStream, c0635c.f1494e);
        m1204t(byteArrayOutputStream, c0635c.f1495f, 4);
        m1204t(byteArrayOutputStream, c0635c.f1492c, 4);
        m1204t(byteArrayOutputStream, c0635c.f1496g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: q */
    public static void m1201q(ByteArrayOutputStream byteArrayOutputStream, C0635c c0635c) throws IOException {
        byte[] bArr = new byte[(((c0635c.f1496g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c0635c.f1498i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i3 = iIntValue / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i4 = iIntValue + c0635c.f1496g;
                int i5 = i4 / 8;
                bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: r */
    public static void m1202r(ByteArrayOutputStream byteArrayOutputStream, C0635c c0635c) throws IOException {
        int i3 = 0;
        for (Map.Entry entry : c0635c.f1498i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m1205u(byteArrayOutputStream, iIntValue - i3);
                m1205u(byteArrayOutputStream, 0);
                i3 = iIntValue;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0173 A[EXC_TOP_SPLITTER, PHI: r6
      0x0173: PHI (r6v26 char) = (r6v25 char), (r6v35 char), (r6v30 char) binds: [B:92:0x0169, B:94:0x016d, B:95:0x016f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015f  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m1203s(android.content.Context r19, java.util.concurrent.Executor r20, p064R.InterfaceC0637e r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p064R.AbstractC0638f.m1203s(android.content.Context, java.util.concurrent.Executor, R.e, boolean):void");
    }

    /* JADX INFO: renamed from: t */
    public static void m1204t(ByteArrayOutputStream byteArrayOutputStream, long j3, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = (byte) ((j3 >> (i4 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: u */
    public static void m1205u(ByteArrayOutputStream byteArrayOutputStream, int i3) throws IOException {
        m1204t(byteArrayOutputStream, i3, 2);
    }
}
