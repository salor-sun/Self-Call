package androidx.compose.ui;

import G.InterfaceC0838m;
import androidx.compose.ui.platform.I0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.J;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f21707r = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(e.b bVar) {
            return Boolean.valueOf(!(bVar instanceof androidx.compose.ui.b));
        }
    }

    static final class b extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0838m f21708r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC0838m interfaceC0838m) {
            super(2);
            this.f21708r = interfaceC0838m;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e w(e eVar, e.b bVar) {
            boolean z10 = bVar instanceof androidx.compose.ui.b;
            e eVarD = bVar;
            if (z10) {
                o oVarE = ((androidx.compose.ui.b) bVar).e();
                n.e(oVarE, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                eVarD = c.d(this.f21708r, (e) ((o) J.e(oVarE, 3)).r(e.f21722a, this.f21708r, 0));
            }
            return eVar.c(eVarD);
        }
    }

    public static final e b(e eVar, Function1 function1, o oVar) {
        return eVar.c(new androidx.compose.ui.b(function1, oVar));
    }

    public static /* synthetic */ e c(e eVar, Function1 function1, o oVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = I0.a();
        }
        return b(eVar, function1, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e d(InterfaceC0838m interfaceC0838m, e eVar) {
        if (eVar.b(a.f21707r)) {
            return eVar;
        }
        interfaceC0838m.B(1219399079);
        e eVar2 = (e) eVar.a(e.f21722a, new b(interfaceC0838m));
        interfaceC0838m.V();
        return eVar2;
    }

    public static final e e(InterfaceC0838m interfaceC0838m, e eVar) {
        interfaceC0838m.X(439770924);
        e eVarD = d(interfaceC0838m, eVar);
        interfaceC0838m.P();
        return eVarD;
    }

    public static final e f(InterfaceC0838m interfaceC0838m, e eVar) {
        return eVar == e.f21722a ? eVar : e(interfaceC0838m, new CompositionLocalMapInjectionElement(interfaceC0838m.s()).c(eVar));
    }
}
