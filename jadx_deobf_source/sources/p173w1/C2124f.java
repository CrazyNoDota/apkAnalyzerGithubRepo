package p173w1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p128k.AbstractC1664d0;
import p163t1.C2074b;
import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p163t1.InterfaceC2078f;
import p170v1.C2111a;

/* JADX INFO: renamed from: w1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2124f implements InterfaceC2077e {

    /* JADX INFO: renamed from: f */
    public static final Charset f5744f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C2075c f5745g = new C2075c("key", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(1))));

    /* JADX INFO: renamed from: h */
    public static final C2075c f5746h = new C2075c("value", AbstractC1664d0.m3556f(AbstractC1664d0.m3555e(InterfaceC2123e.class, new C2119a(2))));

    /* JADX INFO: renamed from: i */
    public static final C2111a f5747i = new C2111a(1);

    /* JADX INFO: renamed from: a */
    public OutputStream f5748a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5749b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5750c;

    /* JADX INFO: renamed from: d */
    public final C2111a f5751d;

    /* JADX INFO: renamed from: e */
    public final C2126h f5752e = new C2126h(this);

    public C2124f(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, C2111a c2111a) {
        this.f5748a = byteArrayOutputStream;
        this.f5749b = map;
        this.f5750c = map2;
        this.f5751d = c2111a;
    }

    /* JADX INFO: renamed from: g */
    public static int m3972g(C2075c c2075c) {
        InterfaceC2123e interfaceC2123e = (InterfaceC2123e) ((Annotation) c2075c.f5659b.get(InterfaceC2123e.class));
        if (interfaceC2123e != null) {
            return ((C2119a) interfaceC2123e).f5740a;
        }
        throw new C2074b("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: a */
    public final void m3973a(C2075c c2075c, int i3, boolean z3) {
        if (z3 && i3 == 0) {
            return;
        }
        InterfaceC2123e interfaceC2123e = (InterfaceC2123e) ((Annotation) c2075c.f5659b.get(InterfaceC2123e.class));
        if (interfaceC2123e == null) {
            throw new C2074b("Field has no @Protobuf config");
        }
        m3976h(((C2119a) interfaceC2123e).f5740a << 3);
        m3976h(i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m3974b(C2075c c2075c, Object obj, boolean z3) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z3 && charSequence.length() == 0) {
                return;
            }
            m3976h((m3972g(c2075c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f5744f);
            m3976h(bytes.length);
            this.f5748a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m3974b(c2075c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m3975f(f5747i, c2075c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z3 && dDoubleValue == 0.0d) {
                return;
            }
            m3976h((m3972g(c2075c) << 3) | 1);
            this.f5748a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z3 && fFloatValue == 0.0f) {
                return;
            }
            m3976h((m3972g(c2075c) << 3) | 5);
            this.f5748a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z3 && jLongValue == 0) {
                return;
            }
            InterfaceC2123e interfaceC2123e = (InterfaceC2123e) ((Annotation) c2075c.f5659b.get(InterfaceC2123e.class));
            if (interfaceC2123e == null) {
                throw new C2074b("Field has no @Protobuf config");
            }
            m3976h(((C2119a) interfaceC2123e).f5740a << 3);
            m3977i(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            m3973a(c2075c, ((Boolean) obj).booleanValue() ? 1 : 0, z3);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z3 && bArr.length == 0) {
                return;
            }
            m3976h((m3972g(c2075c) << 3) | 2);
            m3976h(bArr.length);
            this.f5748a.write(bArr);
            return;
        }
        InterfaceC2076d interfaceC2076d = (InterfaceC2076d) this.f5749b.get(obj.getClass());
        if (interfaceC2076d != null) {
            m3975f(interfaceC2076d, c2075c, obj, z3);
            return;
        }
        InterfaceC2078f interfaceC2078f = (InterfaceC2078f) this.f5750c.get(obj.getClass());
        if (interfaceC2078f != null) {
            C2126h c2126h = this.f5752e;
            c2126h.f5754a = false;
            c2126h.f5756c = c2075c;
            c2126h.f5755b = z3;
            interfaceC2078f.mo742a(obj, c2126h);
            return;
        }
        if (obj instanceof InterfaceC2121c) {
            m3973a(c2075c, ((InterfaceC2121c) obj).mo907a(), true);
        } else if (obj instanceof Enum) {
            m3973a(c2075c, ((Enum) obj).ordinal(), true);
        } else {
            m3975f(this.f5751d, c2075c, obj, z3);
        }
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: c */
    public final InterfaceC2077e mo3916c(C2075c c2075c, Object obj) {
        m3974b(c2075c, obj, true);
        return this;
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: d */
    public final InterfaceC2077e mo3917d(C2075c c2075c, int i3) {
        m3973a(c2075c, i3, true);
        return this;
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: e */
    public final InterfaceC2077e mo3918e(C2075c c2075c, long j3) throws IOException {
        if (j3 != 0) {
            InterfaceC2123e interfaceC2123e = (InterfaceC2123e) ((Annotation) c2075c.f5659b.get(InterfaceC2123e.class));
            if (interfaceC2123e == null) {
                throw new C2074b("Field has no @Protobuf config");
            }
            m3976h(((C2119a) interfaceC2123e).f5740a << 3);
            m3977i(j3);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m3975f(InterfaceC2076d interfaceC2076d, C2075c c2075c, Object obj, boolean z3) throws IOException {
        C2120b c2120b = new C2120b();
        c2120b.f5741f = 0L;
        try {
            OutputStream outputStream = this.f5748a;
            this.f5748a = c2120b;
            try {
                interfaceC2076d.mo742a(obj, this);
                this.f5748a = outputStream;
                long j3 = c2120b.f5741f;
                c2120b.close();
                if (z3 && j3 == 0) {
                    return;
                }
                m3976h((m3972g(c2075c) << 3) | 2);
                m3977i(j3);
                interfaceC2076d.mo742a(obj, this);
            } catch (Throwable th) {
                this.f5748a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c2120b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3976h(int i3) throws IOException {
        while ((i3 & (-128)) != 0) {
            this.f5748a.write((i3 & 127) | 128);
            i3 >>>= 7;
        }
        this.f5748a.write(i3 & 127);
    }

    /* JADX INFO: renamed from: i */
    public final void m3977i(long j3) throws IOException {
        while (((-128) & j3) != 0) {
            this.f5748a.write((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        this.f5748a.write(((int) j3) & 127);
    }
}
