package p364zc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f46184b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f46185c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f46186a;

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f46187a;

        public a(Throwable th) {
            this.f46187a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && n.c(this.f46187a, ((a) obj).f46187a);
        }

        public int hashCode() {
            Throwable th = this.f46187a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // zc.k.c
        public String toString() {
            return "Closed(" + this.f46187a + ')';
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object a(Throwable th) {
            return k.c(new a(th));
        }

        public final Object b() {
            return k.c(k.f46185c);
        }

        public final Object c(Object obj) {
            return k.c(obj);
        }

        private b() {
        }
    }

    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ k(Object obj) {
        this.f46186a = obj;
    }

    public static final /* synthetic */ k b(Object obj) {
        return new k(obj);
    }

    public static boolean d(Object obj, Object obj2) {
        return (obj2 instanceof k) && n.c(obj, ((k) obj2).k());
    }

    public static final Throwable e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f46187a;
        }
        return null;
    }

    public static final Object f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean h(Object obj) {
        return obj instanceof a;
    }

    public static final boolean i(Object obj) {
        return !(obj instanceof c);
    }

    public static String j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f46186a, obj);
    }

    public int hashCode() {
        return g(this.f46186a);
    }

    public final /* synthetic */ Object k() {
        return this.f46186a;
    }

    public String toString() {
        return j(this.f46186a);
    }

    public static Object c(Object obj) {
        return obj;
    }
}
