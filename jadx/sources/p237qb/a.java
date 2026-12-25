package p237qb;

import Na.AbstractC1199u;
import Yb.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p027bc.f;
import p251rb.AbstractC2945t;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.h0;
import p265sb.h;
import p293ub.O;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0561a f42192e = new C0561a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Qb.f f42193f;

    /* JADX INFO: renamed from: qb.a$a, reason: collision with other inner class name */
    public static final class C0561a {
        public /* synthetic */ C0561a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Qb.f a() {
            return a.f42193f;
        }

        private C0561a() {
        }
    }

    static {
        Qb.f fVarL = Qb.f.l("clone");
        n.f(fVarL, "identifier(...)");
        f42193f = fVarL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p112hc.n nVar, InterfaceC2931e interfaceC2931e) {
        super(nVar, interfaceC2931e);
        n.g(nVar, "storageManager");
        n.g(interfaceC2931e, "containingClass");
    }

    @Override // p027bc.f
    protected List j() {
        O oS1 = O.s1(m(), h.f43060m.b(), f42193f, InterfaceC2928b.a.DECLARATION, h0.f42540a);
        oS1.Y0(null, m().Q0(), AbstractC1199u.l(), AbstractC1199u.l(), AbstractC1199u.l(), e.m(m()).i(), E.OPEN, AbstractC2945t.f42550c);
        return AbstractC1199u.e(oS1);
    }
}
