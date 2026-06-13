package w1;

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
import k.d0;
import t1.C0688b;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import t1.InterfaceC0692f;
import v1.C0706a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0691e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f5486f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0689c f5487g = new C0689c("key", d0.f(d0.e(e.class, new C0713a(1))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0689c f5488h = new C0689c("value", d0.f(d0.e(e.class, new C0713a(2))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0706a f5489i = new C0706a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f5490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0706a f5493d;
    public final h e = new h(this);

    public f(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, C0706a c0706a) {
        this.f5490a = byteArrayOutputStream;
        this.f5491b = map;
        this.f5492c = map2;
        this.f5493d = c0706a;
    }

    public static int g(C0689c c0689c) {
        e eVar = (e) ((Annotation) c0689c.f5406b.get(e.class));
        if (eVar != null) {
            return ((C0713a) eVar).f5482a;
        }
        throw new C0688b("Field has no @Protobuf config");
    }

    public final void a(C0689c c0689c, int i3, boolean z3) {
        if (z3 && i3 == 0) {
            return;
        }
        e eVar = (e) ((Annotation) c0689c.f5406b.get(e.class));
        if (eVar == null) {
            throw new C0688b("Field has no @Protobuf config");
        }
        h(((C0713a) eVar).f5482a << 3);
        h(i3);
    }

    public final void b(C0689c c0689c, Object obj, boolean z3) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z3 && charSequence.length() == 0) {
                return;
            }
            h((g(c0689c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f5486f);
            h(bytes.length);
            this.f5490a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(c0689c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(f5489i, c0689c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z3 && dDoubleValue == 0.0d) {
                return;
            }
            h((g(c0689c) << 3) | 1);
            this.f5490a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z3 && fFloatValue == 0.0f) {
                return;
            }
            h((g(c0689c) << 3) | 5);
            this.f5490a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z3 && jLongValue == 0) {
                return;
            }
            e eVar = (e) ((Annotation) c0689c.f5406b.get(e.class));
            if (eVar == null) {
                throw new C0688b("Field has no @Protobuf config");
            }
            h(((C0713a) eVar).f5482a << 3);
            i(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            a(c0689c, ((Boolean) obj).booleanValue() ? 1 : 0, z3);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z3 && bArr.length == 0) {
                return;
            }
            h((g(c0689c) << 3) | 2);
            h(bArr.length);
            this.f5490a.write(bArr);
            return;
        }
        InterfaceC0690d interfaceC0690d = (InterfaceC0690d) this.f5491b.get(obj.getClass());
        if (interfaceC0690d != null) {
            f(interfaceC0690d, c0689c, obj, z3);
            return;
        }
        InterfaceC0692f interfaceC0692f = (InterfaceC0692f) this.f5492c.get(obj.getClass());
        if (interfaceC0692f != null) {
            h hVar = this.e;
            hVar.f5495a = false;
            hVar.f5497c = c0689c;
            hVar.f5496b = z3;
            interfaceC0692f.a(obj, hVar);
            return;
        }
        if (obj instanceof c) {
            a(c0689c, ((c) obj).a(), true);
        } else if (obj instanceof Enum) {
            a(c0689c, ((Enum) obj).ordinal(), true);
        } else {
            f(this.f5493d, c0689c, obj, z3);
        }
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e c(C0689c c0689c, Object obj) {
        b(c0689c, obj, true);
        return this;
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e d(C0689c c0689c, int i3) {
        a(c0689c, i3, true);
        return this;
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e e(C0689c c0689c, long j3) throws IOException {
        if (j3 != 0) {
            e eVar = (e) ((Annotation) c0689c.f5406b.get(e.class));
            if (eVar == null) {
                throw new C0688b("Field has no @Protobuf config");
            }
            h(((C0713a) eVar).f5482a << 3);
            i(j3);
        }
        return this;
    }

    public final void f(InterfaceC0690d interfaceC0690d, C0689c c0689c, Object obj, boolean z3) throws IOException {
        C0714b c0714b = new C0714b();
        c0714b.f5483f = 0L;
        try {
            OutputStream outputStream = this.f5490a;
            this.f5490a = c0714b;
            try {
                interfaceC0690d.a(obj, this);
                this.f5490a = outputStream;
                long j3 = c0714b.f5483f;
                c0714b.close();
                if (z3 && j3 == 0) {
                    return;
                }
                h((g(c0689c) << 3) | 2);
                i(j3);
                interfaceC0690d.a(obj, this);
            } catch (Throwable th) {
                this.f5490a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c0714b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i3) throws IOException {
        while ((i3 & (-128)) != 0) {
            this.f5490a.write((i3 & 127) | 128);
            i3 >>>= 7;
        }
        this.f5490a.write(i3 & 127);
    }

    public final void i(long j3) throws IOException {
        while (((-128) & j3) != 0) {
            this.f5490a.write((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        this.f5490a.write(((int) j3) & 127);
    }
}
