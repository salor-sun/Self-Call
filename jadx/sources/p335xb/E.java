package p335xb;

import Hb.InterfaceC0913a;
import Hb.x;
import Qb.b;
import Qb.c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f45211a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E a(Type type) {
            n.g(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new m(type);
            }
            return type instanceof WildcardType ? new H((WildcardType) type) : new s(type);
        }

        private a() {
        }
    }

    protected abstract Type U();

    public boolean equals(Object obj) {
        return (obj instanceof E) && n.c(U(), ((E) obj).U());
    }

    @Override // Hb.InterfaceC0916d
    public InterfaceC0913a h(c cVar) {
        Object obj;
        Object next;
        b bVarO;
        n.g(cVar, "fqName");
        Iterator it = getAnnotations().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                bVarO = ((InterfaceC0913a) next).o();
            }
            return (InterfaceC0913a) obj;
        } while (!n.c(bVarO != null ? bVarO.a() : null, cVar));
        obj = next;
        return (InterfaceC0913a) obj;
    }

    public int hashCode() {
        return U().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + U();
    }
}
