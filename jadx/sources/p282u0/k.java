package p282u0;

import G.InterfaceC0877z0;
import G.W1;
import K0.n;
import K0.q;
import Ma.D;
import Qa.i;
import Z.g;
import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import p001a0.s0;
import p026bb.AbstractC1943a;
import p026bb.p;
import p170m0.j;
import p296v0.v;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public final class k implements u0.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0877z0 f43394a = W1.d(Boolean.FALSE, null, 2, null);

    /* synthetic */ class a extends AbstractC1943a implements Function1 {
        a(Object obj) {
            super(1, obj, I.c.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void a(l lVar) {
            ((I.c) this.f27331q).b(lVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((l) obj);
            return D.f10906a;
        }
    }

    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f43395r = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable c(l lVar) {
            return Integer.valueOf(lVar.b());
        }
    }

    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f43396r = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable c(l lVar) {
            return Integer.valueOf(lVar.d().e());
        }
    }

    private final void e(boolean z10) {
        this.f43394a.setValue(Boolean.valueOf(z10));
    }

    @Override // u0.c.a
    public void a() {
        e(true);
    }

    @Override // u0.c.a
    public void b() {
        e(false);
    }

    public final boolean c() {
        return ((Boolean) this.f43394a.getValue()).booleanValue();
    }

    public final void d(View view, v vVar, i iVar, Consumer consumer) {
        I.c cVar = new I.c(new l[16], 0);
        m.e(vVar.d(), 0, new a(cVar), 2, null);
        cVar.A(Pa.a.b(b.f43395r, c.f43396r));
        l lVar = (l) (cVar.o() != 0 ? cVar.f7230q[cVar.o() - 1] : null);
        if (lVar == null) {
            return;
        }
        p282u0.c cVar2 = new p282u0.c(lVar.c(), lVar.d(), O.a(iVar), this, view);
        g gVarB = j.b(lVar.a());
        long jI = lVar.d().i();
        ScrollCaptureTarget scrollCaptureTargetA = h.a(view, s0.a(q.a(gVarB)), new Point(n.g(jI), n.h(jI)), i.a(cVar2));
        scrollCaptureTargetA.setScrollBounds(s0.a(lVar.d()));
        consumer.accept(scrollCaptureTargetA);
    }
}
