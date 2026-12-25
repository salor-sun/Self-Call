package G;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.InterfaceC3173w0;
import p336xc.InterfaceC3178z;

/* JADX INFO: renamed from: G.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0806b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Y f5796a = new Y();

    public static final void a(Object obj, Function1 function1, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1371986847, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:153)");
        }
        boolean zW = interfaceC0838m.W(obj);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new W(function1);
            interfaceC0838m.u(objC);
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    public static final void b(Object[] objArr, Function1 function1, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1307627122, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:264)");
        }
        boolean zW = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zW |= interfaceC0838m.W(obj);
        }
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            interfaceC0838m.u(new W(function1));
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    public static final void c(Object obj, Object obj2, Function2 function2, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(590241125, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        Qa.i iVarR = interfaceC0838m.r();
        boolean zW = interfaceC0838m.W(obj) | interfaceC0838m.W(obj2);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new C0845o0(iVarR, function2);
            interfaceC0838m.u(objC);
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    public static final void d(Object obj, Function2 function2, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(1179185413, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:341)");
        }
        Qa.i iVarR = interfaceC0838m.r();
        boolean zW = interfaceC0838m.W(obj);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new C0845o0(iVarR, function2);
            interfaceC0838m.u(objC);
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    public static final void e(p012ab.a aVar, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1288466761, i10, -1, "androidx.compose.runtime.SideEffect (Effects.kt:51)");
        }
        interfaceC0838m.q(aVar);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    public static final p336xc.N g(Qa.i iVar, InterfaceC0838m interfaceC0838m) {
        if (iVar.m(InterfaceC3173w0.f45394o) == null) {
            return new C0857s1(interfaceC0838m.r(), iVar);
        }
        InterfaceC3178z interfaceC3178zB = p336xc.A0.b(null, 1, null);
        interfaceC3178zB.W(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return p336xc.O.a(interfaceC3178zB);
    }
}
