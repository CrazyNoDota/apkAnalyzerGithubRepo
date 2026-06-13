package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class G extends I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f3143c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(int i3, long j3, Object obj) {
        List list;
        List list2 = (List) o0.f3235c.i(j3, obj);
        if (list2.isEmpty()) {
            List e = list2 instanceof F ? new E(i3) : ((list2 instanceof Y) && (list2 instanceof InterfaceC0296z)) ? ((InterfaceC0296z) list2).d(i3) : new ArrayList(i3);
            o0.v(j3, obj, e);
            return e;
        }
        if (f3143c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i3);
            arrayList.addAll(list2);
            o0.v(j3, obj, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof j0)) {
                if (!(list2 instanceof Y) || !(list2 instanceof InterfaceC0296z)) {
                    return list2;
                }
                InterfaceC0296z interfaceC0296z = (InterfaceC0296z) list2;
                if (((AbstractC0273b) interfaceC0296z).f3180f) {
                    return list2;
                }
                InterfaceC0296z interfaceC0296zD = interfaceC0296z.d(list2.size() + i3);
                o0.v(j3, obj, interfaceC0296zD);
                return interfaceC0296zD;
            }
            E e3 = new E(list2.size() + i3);
            e3.addAll((j0) list2);
            o0.v(j3, obj, e3);
            list = e3;
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void a(long j3, Object obj) {
        Object objUnmodifiableList;
        List list = (List) o0.f3235c.i(j3, obj);
        if (list instanceof F) {
            objUnmodifiableList = ((F) list).a();
        } else {
            if (f3143c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof Y) && (list instanceof InterfaceC0296z)) {
                AbstractC0273b abstractC0273b = (AbstractC0273b) ((InterfaceC0296z) list);
                if (abstractC0273b.f3180f) {
                    abstractC0273b.f3180f = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        o0.v(j3, obj, objUnmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void b(long j3, Object obj, Object obj2) {
        List list = (List) o0.f3235c.i(j3, obj2);
        List listD = d(list.size(), j3, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        o0.v(j3, obj, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final List c(long j3, Object obj) {
        return d(10, j3, obj);
    }
}
