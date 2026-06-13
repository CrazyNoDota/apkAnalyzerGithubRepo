package p104d0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0020r;
import p003A2.AbstractC0022t;
import p003A2.C0007e;
import p091a.AbstractC0872a;
import p121i0.C1413b;
import p150p2.C1949h;

/* JADX INFO: renamed from: d0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1313c implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final C0007e f3453a;

    /* JADX INFO: renamed from: b */
    public final C1413b f3454b;

    public C1313c(C0007e c0007e, C1413b c1413b) {
        this.f3453a = c0007e;
        this.f3454b = c1413b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean zIsInstance;
        String str;
        AbstractC0011i.m26e(obj, "obj");
        AbstractC0011i.m26e(method, "method");
        boolean zM22a = AbstractC0011i.m22a(method.getName(), "accept");
        C1413b c1413b = this.f3454b;
        canonicalName = null;
        canonicalName = null;
        canonicalName = null;
        String canonicalName = null;
        if (!zM22a || objArr == null || objArr.length != 1) {
            if ((AbstractC0011i.m22a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) == true) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if ((AbstractC0011i.m22a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) == true) {
                return Integer.valueOf(c1413b.hashCode());
            }
            if (AbstractC0011i.m22a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return c1413b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
        Object obj2 = objArr[0];
        Class cls = this.f3453a.f12a;
        AbstractC0011i.m26e(cls, "jClass");
        Map map = C0007e.f9b;
        AbstractC0011i.m24c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            zIsInstance = AbstractC0022t.m36b(num.intValue(), obj2);
        } else {
            zIsInstance = (cls.isPrimitive() ? AbstractC0872a.m1647e0(AbstractC0020r.m34a(cls)) : cls).isInstance(obj2);
        }
        if (zIsInstance) {
            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            c1413b.mo32j(obj2);
            return C1949h.f5410a;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map2 = C0007e.f10c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map2.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map2.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        sb.append(canonicalName);
        throw new ClassCastException(sb.toString());
    }
}
