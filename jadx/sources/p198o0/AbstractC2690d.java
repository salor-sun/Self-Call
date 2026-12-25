package p198o0;

import Ma.D;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p026bb.p;

/* JADX INFO: renamed from: o0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2690d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f40218a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1 f40219b = b.f40221r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function1 f40220c = c.f40222r;

    /* JADX INFO: renamed from: o0.d$a */
    public static final class a {
        a() {
        }
    }

    /* JADX INFO: renamed from: o0.d$b */
    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f40221r = new b();

        b() {
            super(1);
        }

        public final void a(C2688c c2688c) {
            c2688c.O1();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C2688c) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d$c */
    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f40222r = new c();

        c() {
            super(1);
        }

        public final void a(C2688c c2688c) {
            c2688c.R1();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C2688c) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(C2688c c2688c) {
        e.c cVarO = AbstractC2703k.l(c2688c).q0().o();
        n.e(cVarO, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((B0) cVarO).M1();
    }
}
