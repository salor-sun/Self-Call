package Ma;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10928r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f10929q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Throwable f10930q;

        public b(Throwable th) {
            p026bb.n.g(th, "exception");
            this.f10930q = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && p026bb.n.c(this.f10930q, ((b) obj).f10930q);
        }

        public int hashCode() {
            return this.f10930q.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f10930q + ')';
        }
    }

    private /* synthetic */ q(Object obj) {
        this.f10929q = obj;
    }

    public static final /* synthetic */ q a(Object obj) {
        return new q(obj);
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof q) && p026bb.n.c(obj, ((q) obj2).i());
    }

    public static final Throwable d(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f10930q;
        }
        return null;
    }

    public static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean f(Object obj) {
        return obj instanceof b;
    }

    public static final boolean g(Object obj) {
        return !(obj instanceof b);
    }

    public static String h(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f10929q, obj);
    }

    public int hashCode() {
        return e(this.f10929q);
    }

    public final /* synthetic */ Object i() {
        return this.f10929q;
    }

    public String toString() {
        return h(this.f10929q);
    }

    public static Object b(Object obj) {
        return obj;
    }
}
