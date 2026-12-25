package androidx.compose.ui.platform;

import Na.AbstractC1199u;
import android.content.res.Resources;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p225q.AbstractC2869n;
import p296v0.C3034a;
import p296v0.C3039f;
import p296v0.C3040g;
import p338y0.C3206d;

/* JADX INFO: renamed from: androidx.compose.ui.platform.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1730y {

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22631a;

        static {
            int[] iArr = new int[p324x0.a.values().length];
            try {
                iArr[p324x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p324x0.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p324x0.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22631a = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y$b */
    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f22632r = new b();

        b() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p198o0.I i10) {
            boolean z10;
            p296v0.l lVarD = i10.d();
            if (lVarD != null) {
                z10 = lVarD.B() && lVarD.n(p296v0.x.f44485a.g());
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y$c */
    static final class c extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AbstractC2869n f22633r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC2869n abstractC2869n) {
            super(1);
            this.f22633r = abstractC2869n;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p296v0.s sVar) {
            return Boolean.valueOf(this.f22633r.a(sVar.q()));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y$d */
    static final class d extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Resources f22634r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f22634r = resources;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p296v0.s sVar) {
            return Boolean.valueOf(AbstractC1730y.u(sVar, this.f22634r));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(C3034a c3034a, Object obj) {
        if (c3034a == obj) {
            return true;
        }
        if (!(obj instanceof C3034a)) {
            return false;
        }
        C3034a c3034a2 = (C3034a) obj;
        if (!p026bb.n.c(c3034a.b(), c3034a2.b())) {
            return false;
        }
        if (c3034a.a() != null || c3034a2.a() == null) {
            return c3034a.a() == null || c3034a2.a() != null;
        }
        return false;
    }

    private static final String m(p296v0.s sVar, Resources resources) {
        p296v0.l lVarP = sVar.b().p();
        p296v0.x xVar = p296v0.x.f44485a;
        Collection collection = (Collection) p296v0.m.a(lVarP, xVar.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) p296v0.m.a(lVarP, xVar.G());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) p296v0.m.a(lVarP, xVar.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(T.k.f16528i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(p296v0.s sVar) {
        return !sVar.p().n(p296v0.x.f44485a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        if (lVarY.n(xVar.g()) && !p026bb.n.c(p296v0.m.a(sVar.y(), xVar.i()), Boolean.TRUE)) {
            return true;
        }
        p198o0.I iP = p(sVar.s(), b.f22632r);
        if (iP != null) {
            p296v0.l lVarD = iP.d();
            if (!(lVarD != null ? p026bb.n.c(p296v0.m.a(lVarD, xVar.i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p198o0.I p(p198o0.I i10, Function1 function1) {
        for (p198o0.I iW0 = i10.w0(); iW0 != null; iW0 = iW0.w0()) {
            if (((Boolean) function1.c(iW0)).booleanValue()) {
                return iW0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        p324x0.a aVar = (p324x0.a) p296v0.m.a(lVarY, xVar.J());
        C3040g c3040g = (C3040g) p296v0.m.a(sVar.y(), xVar.A());
        boolean z10 = aVar != null;
        if (((Boolean) p296v0.m.a(sVar.y(), xVar.C())) != null) {
            if (!(c3040g != null ? C3040g.m(c3040g.p(), C3040g.f44400b.h()) : false)) {
                return true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(p296v0.s sVar, Resources resources) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        Object objA = p296v0.m.a(lVarY, xVar.E());
        p324x0.a aVar = (p324x0.a) p296v0.m.a(sVar.y(), xVar.J());
        C3040g c3040g = (C3040g) p296v0.m.a(sVar.y(), xVar.A());
        int iM = 0;
        if (aVar != null) {
            int i10 = a.f22631a[aVar.ordinal()];
            if (i10 == 1) {
                if ((c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.g())) && objA == null) {
                    objA = resources.getString(T.k.f16530k);
                }
            } else if (i10 == 2) {
                if ((c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.g())) && objA == null) {
                    objA = resources.getString(T.k.f16529j);
                }
            } else {
                if (i10 != 3) {
                    throw new Ma.n();
                }
                if (objA == null) {
                    objA = resources.getString(T.k.f16524e);
                }
            }
        }
        Boolean bool = (Boolean) p296v0.m.a(sVar.y(), xVar.C());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.h())) && objA == null) {
                objA = zBooleanValue ? resources.getString(T.k.f16527h) : resources.getString(T.k.f16526g);
            }
        }
        C3039f c3039f = (C3039f) p296v0.m.a(sVar.y(), xVar.z());
        if (c3039f != null) {
            if (c3039f != C3039f.f44395d.a()) {
                if (objA == null) {
                    p111hb.b bVarC = c3039f.c();
                    float fB = ((((Number) bVarC.a()).floatValue() - ((Number) bVarC.b()).floatValue()) > 0.0f ? 1 : ((((Number) bVarC.a()).floatValue() - ((Number) bVarC.b()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (c3039f.b() - ((Number) bVarC.b()).floatValue()) / (((Number) bVarC.a()).floatValue() - ((Number) bVarC.b()).floatValue());
                    if (fB < 0.0f) {
                        fB = 0.0f;
                    }
                    if (fB > 1.0f) {
                        fB = 1.0f;
                    }
                    if (!(fB == 0.0f)) {
                        iM = (fB == 1.0f ? 1 : 0) != 0 ? 100 : p111hb.g.m(Math.round(fB * 100), 1, 99);
                    }
                    objA = resources.getString(T.k.f16533n, Integer.valueOf(iM));
                }
            } else if (objA == null) {
                objA = resources.getString(T.k.f16523d);
            }
        }
        if (sVar.y().n(xVar.g())) {
            objA = m(sVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3206d s(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        C3206d c3206d = (C3206d) p296v0.m.a(lVarY, xVar.g());
        List list = (List) p296v0.m.a(sVar.y(), xVar.G());
        return c3206d == null ? list != null ? (C3206d) AbstractC1199u.l0(list) : null : c3206d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(p296v0.s sVar) {
        return sVar.r().getLayoutDirection() == K0.t.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(p296v0.s sVar, Resources resources) {
        List list = (List) p296v0.m.a(sVar.y(), p296v0.x.f44485a.d());
        return !p296v0.w.c(sVar) && (sVar.y().B() || (sVar.C() && ((list != null ? (String) AbstractC1199u.l0(list) : null) != null || s(sVar) != null || r(sVar, resources) != null || q(sVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(p296v0.s sVar, p296v0.l lVar) {
        Iterator it = lVar.iterator();
        while (it.hasNext()) {
            if (!sVar.p().n((p296v0.B) ((Map.Entry) it.next()).getKey())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(AbstractC2869n abstractC2869n, p225q.D d10, p225q.D d11, Resources resources) {
        d10.i();
        d11.i();
        p296v0.u uVar = (p296v0.u) abstractC2869n.b(-1);
        p296v0.s sVarB = uVar != null ? uVar.b() : null;
        p026bb.n.d(sVarB);
        List listF = p296v0.G.f(sVarB, new c(abstractC2869n), new d(resources), AbstractC1199u.e(sVarB));
        int iN = AbstractC1199u.n(listF);
        int i10 = 1;
        if (1 > iN) {
            return;
        }
        while (true) {
            int iQ = ((p296v0.s) listF.get(i10 - 1)).q();
            int iQ2 = ((p296v0.s) listF.get(i10)).q();
            d10.r(iQ, iQ2);
            d11.r(iQ2, iQ);
            if (i10 == iN) {
                return;
            } else {
                i10++;
            }
        }
    }
}
