package androidx.compose.foundation.layout;

import Ma.D;
import androidx.compose.foundation.layout.a;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;
import p170m0.AbstractC2658a;
import p170m0.AbstractC2659b;
import p170m0.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.a$a, reason: collision with other inner class name */
    public static final class C0300a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AbstractC2658a f21569r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ float f21570s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f21571t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0300a(AbstractC2658a abstractC2658a, float f10, float f11) {
            super(1);
            this.f21569r = abstractC2658a;
            this.f21570s = f10;
            this.f21571t = f11;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final t c(androidx.compose.ui.layout.j jVar, final AbstractC2658a abstractC2658a, final float f10, float f11, p170m0.r rVar, long j10) {
        final androidx.compose.ui.layout.m mVarU = rVar.U(e(abstractC2658a) ? K0.b.d(j10, 0, 0, 0, 0, 11, null) : K0.b.d(j10, 0, 0, 0, 0, 14, null));
        int iL = mVarU.L(abstractC2658a);
        if (iL == Integer.MIN_VALUE) {
            iL = 0;
        }
        int iT0 = e(abstractC2658a) ? mVarU.t0() : mVarU.C0();
        int iK = (e(abstractC2658a) ? K0.b.k(j10) : K0.b.l(j10)) - iT0;
        final int iM = p111hb.g.m((!Float.isNaN(f10) ? jVar.i0(f10) : 0) - iL, 0, iK);
        final int iM2 = p111hb.g.m(((!Float.isNaN(f11) ? jVar.i0(f11) : 0) - iT0) + iL, 0, iK - iM);
        final int iC0 = e(abstractC2658a) ? mVarU.C0() : Math.max(mVarU.C0() + iM + iM2, K0.b.n(j10));
        final int iMax = e(abstractC2658a) ? Math.max(mVarU.t0() + iM + iM2, K0.b.m(j10)) : mVarU.t0();
        return androidx.compose.ui.layout.j.k0(jVar, iC0, iMax, null, new Function1() { // from class: y.a
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return a.d(abstractC2658a, f10, iM, iC0, iM2, mVarU, iMax, (m.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D d(AbstractC2658a abstractC2658a, float f10, int i10, int i11, int i12, androidx.compose.ui.layout.m mVar, int i13, androidx.compose.ui.layout.m.a aVar) {
        int iC0;
        int i14;
        if (e(abstractC2658a)) {
            iC0 = 0;
        } else {
            iC0 = !K0.h.m(f10, K0.h.f8075r.a()) ? i10 : (i11 - i12) - mVar.C0();
        }
        if (e(abstractC2658a)) {
            if (K0.h.m(f10, K0.h.f8075r.a())) {
                i10 = (i13 - i12) - mVar.t0();
            }
            i14 = i10;
        } else {
            i14 = 0;
        }
        androidx.compose.ui.layout.m.a.S(aVar, mVar, iC0, i14, 0.0f, 4, null);
        return D.f10906a;
    }

    private static final boolean e(AbstractC2658a abstractC2658a) {
        return abstractC2658a instanceof p170m0.f;
    }

    public static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, AbstractC2658a abstractC2658a, float f10, float f11) {
        return eVar.c(new AlignmentLineOffsetDpElement(abstractC2658a, f10, f11, I0.b() ? new C0300a(abstractC2658a, f10, f11) : I0.a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, AbstractC2658a abstractC2658a, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = K0.h.f8075r.a();
        }
        if ((i10 & 4) != 0) {
            f11 = K0.h.f8075r.a();
        }
        return f(eVar, abstractC2658a, f10, f11);
    }

    public static final androidx.compose.ui.e h(androidx.compose.ui.e eVar, float f10, float f11) {
        return eVar.c(!Float.isNaN(f10) ? g(androidx.compose.ui.e.f21722a, AbstractC2659b.a(), f10, 0.0f, 4, null) : androidx.compose.ui.e.f21722a).c(!Float.isNaN(f11) ? g(androidx.compose.ui.e.f21722a, AbstractC2659b.b(), 0.0f, f11, 2, null) : androidx.compose.ui.e.f21722a);
    }
}
