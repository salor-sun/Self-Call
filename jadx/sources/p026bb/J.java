package p026bb;

import Ma.InterfaceC1153e;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.d;
import p012ab.g;
import p012ab.h;
import p012ab.i;
import p012ab.j;
import p012ab.k;
import p012ab.l;
import p012ab.m;
import p012ab.n;
import p012ab.o;
import p012ab.p;
import p012ab.q;
import p012ab.r;
import p012ab.s;
import p012ab.t;
import p012ab.u;
import p040cb.a;
import p040cb.b;
import p040cb.c;
import p040cb.e;
import p040cb.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J {
    public static Collection a(Object obj) {
        if ((obj instanceof a) && !(obj instanceof b)) {
            r(obj, "kotlin.collections.MutableCollection");
        }
        return f(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof a) && !(obj instanceof c)) {
            r(obj, "kotlin.collections.MutableIterable");
        }
        return g(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof a) && !(obj instanceof e)) {
            r(obj, "kotlin.collections.MutableMap");
        }
        return h(obj);
    }

    public static Set d(Object obj) {
        if ((obj instanceof a) && !(obj instanceof f)) {
            r(obj, "kotlin.collections.MutableSet");
        }
        return i(obj);
    }

    public static Object e(Object obj, int i10) {
        if (obj != null && !k(obj, i10)) {
            r(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Collection f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw q(e10);
        }
    }

    public static Iterable g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw q(e10);
        }
    }

    public static Map h(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw q(e10);
        }
    }

    public static Set i(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            throw q(e10);
        }
    }

    public static int j(Object obj) {
        if (obj instanceof InterfaceC1952j) {
            return ((InterfaceC1952j) obj).p();
        }
        if (obj instanceof p012ab.a) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof o) {
            return 3;
        }
        if (obj instanceof p) {
            return 4;
        }
        if (obj instanceof q) {
            return 5;
        }
        if (obj instanceof r) {
            return 6;
        }
        if (obj instanceof s) {
            return 7;
        }
        if (obj instanceof t) {
            return 8;
        }
        if (obj instanceof u) {
            return 9;
        }
        if (obj instanceof p012ab.b) {
            return 10;
        }
        if (obj instanceof p012ab.c) {
            return 11;
        }
        if (obj instanceof d) {
            return 12;
        }
        if (obj instanceof p012ab.e) {
            return 13;
        }
        if (obj instanceof p012ab.f) {
            return 14;
        }
        if (obj instanceof g) {
            return 15;
        }
        if (obj instanceof h) {
            return 16;
        }
        if (obj instanceof i) {
            return 17;
        }
        if (obj instanceof j) {
            return 18;
        }
        if (obj instanceof k) {
            return 19;
        }
        if (obj instanceof l) {
            return 20;
        }
        if (obj instanceof m) {
            return 21;
        }
        return obj instanceof n ? 22 : -1;
    }

    public static boolean k(Object obj, int i10) {
        return (obj instanceof InterfaceC1153e) && j(obj) == i10;
    }

    public static boolean l(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof a) || (obj instanceof p040cb.d);
        }
        return false;
    }

    public static boolean m(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof a) || (obj instanceof e);
        }
        return false;
    }

    public static boolean n(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof a) || (obj instanceof e.a);
        }
        return false;
    }

    public static boolean o(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof a) || (obj instanceof f);
        }
        return false;
    }

    private static Throwable p(Throwable th) {
        return n.m(th, J.class.getName());
    }

    public static ClassCastException q(ClassCastException classCastException) {
        throw ((ClassCastException) p(classCastException));
    }

    public static void r(Object obj, String str) {
        s((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void s(String str) {
        throw q(new ClassCastException(str));
    }
}
