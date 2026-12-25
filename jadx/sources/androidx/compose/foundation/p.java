package androidx.compose.foundation;

import G.AbstractC0867w;
import G.H;
import G.InterfaceC0838m;
import G.W0;
import Ma.D;
import androidx.compose.foundation.p;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f21649a = H.h(null, new p012ab.a() { // from class: u.o
        @Override // p012ab.a
        public final Object invoke() {
            return p.b();
        }
    }, 1, null);

    public static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p309w.i f21650r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p281u.m f21651s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p309w.i iVar, p281u.m mVar) {
            super(1);
            this.f21650r = iVar;
            this.f21651s = mVar;
        }

        public final void a(J0 j10) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return D.f10906a;
        }
    }

    static final class b implements p012ab.o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p281u.m f21652q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p309w.i f21653r;

        b(p281u.m mVar, p309w.i iVar) {
            this.f21652q = mVar;
            this.f21653r = iVar;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, InterfaceC0838m interfaceC0838m, int i10) {
            interfaceC0838m.X(-353972293);
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-353972293, i10, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
            }
            p281u.n nVarA = this.f21652q.a(this.f21653r, interfaceC0838m, 0);
            boolean zW = interfaceC0838m.W(nVarA);
            Object objC = interfaceC0838m.C();
            if (zW || objC == InterfaceC0838m.f5942a.a()) {
                objC = new q(nVarA);
                interfaceC0838m.u(objC);
            }
            q qVar = (q) objC;
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
            interfaceC0838m.P();
            return qVar;
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p281u.m b() {
        return m.f21625a;
    }

    public static final W0 c() {
        return f21649a;
    }

    public static final androidx.compose.ui.e d(androidx.compose.ui.e eVar, p309w.i iVar, p281u.m mVar) {
        if (mVar == null) {
            return eVar;
        }
        if (mVar instanceof p281u.p) {
            return eVar.c(new IndicationModifierElement(iVar, (p281u.p) mVar));
        }
        return androidx.compose.ui.c.b(eVar, I0.b() ? new a(iVar, mVar) : I0.a(), new b(mVar, iVar));
    }
}
