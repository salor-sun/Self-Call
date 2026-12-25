package p313w3;

import Na.AbstractC1199u;
import java.io.Closeable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p061e3.C;
import p061e3.h;
import p061e3.j;
import p061e3.n;
import p075f3.InterfaceC2406m;
import p117i3.c;
import p117i3.d;
import p199o1.b;
import p229q3.e;
import p229q3.f;
import p229q3.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f44894a = a.f44895q;

    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f44895q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c(f fVar) {
            return null;
        }
    }

    public static final e c(f fVar, Throwable th) {
        n nVarA;
        if (!(th instanceof m) || (nVarA = fVar.b()) == null) {
            nVarA = fVar.a();
        }
        return new e(nVarA, fVar, th);
    }

    public static final h.a d(h.a aVar, final InterfaceC2406m.a aVar2) {
        if (aVar2 != null) {
            aVar.q().add(0, new p012ab.a() { // from class: w3.D
                @Override // p012ab.a
                public final Object invoke() {
                    return E.g(aVar2);
                }
            });
        }
        return aVar;
    }

    public static final h.a e(h.a aVar, final Pair pair) {
        if (pair != null) {
            aVar.r().add(0, new p012ab.a() { // from class: w3.C
                @Override // p012ab.a
                public final Object invoke() {
                    return E.f(pair);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(Pair pair) {
        return AbstractC1199u.e(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(InterfaceC2406m.a aVar) {
        return AbstractC1199u.e(aVar);
    }

    public static final void h(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void i(AutoCloseable autoCloseable) {
        try {
            b.a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final Function1 j() {
        return f44894a;
    }

    public static final j k(c.a aVar) {
        return aVar instanceof d ? ((d) aVar).f() : j.f34439b;
    }

    public static final boolean l(C c10) {
        return ((c10.c() != null && !p026bb.n.c(c10.c(), "file")) || c10.b() == null || F.g(c10)) ? false : true;
    }

    public static final boolean m(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    public static final boolean n(c.a aVar) {
        return (aVar instanceof d) && ((d) aVar).g();
    }
}
