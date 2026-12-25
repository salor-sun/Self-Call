package p001a0;

import Z.e;
import Z.g;
import Z.i;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public interface o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19770a = a.f19771a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f19771a = new a();

        private a() {
        }
    }

    public enum b {
        CounterClockwise,
        Clockwise;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f19775t = Ta.a.a(a());
    }

    static /* synthetic */ void b(o0 o0Var, g gVar, b bVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i10 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        o0Var.d(gVar, bVar);
    }

    static /* synthetic */ void c(o0 o0Var, i iVar, b bVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i10 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        o0Var.g(iVar, bVar);
    }

    static /* synthetic */ void f(o0 o0Var, o0 o0Var2, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = e.f19049b.c();
        }
        o0Var.i(o0Var2, j10);
    }

    boolean a();

    void d(g gVar, b bVar);

    void e(long j10);

    void g(i iVar, b bVar);

    g getBounds();

    boolean h(o0 o0Var, o0 o0Var2, int i10);

    void i(o0 o0Var, long j10);

    boolean isEmpty();

    void r();

    void reset();
}
