package androidx.compose.foundation;

import Ma.D;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.d1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p114i0.C;
import p114i0.C2521q;
import p114i0.EnumC2522s;
import p114i0.J;
import p114i0.O;
import p114i0.Q;
import p198o0.AbstractC2700i;
import p198o0.AbstractC2703k;
import p295v.t;
import p295v.w;
import p296v0.C3040g;

/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.compose.foundation.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final boolean f21494c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C f21495d0;

    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.g$a$a, reason: collision with other inner class name */
        static final class C0299a extends Sa.m implements p012ab.o {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f21497u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f21498v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            /* synthetic */ long f21499w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ g f21500x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0299a(g gVar, Qa.e eVar) {
                super(3, eVar);
                this.f21500x = gVar;
            }

            @Override // p012ab.o
            public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
                return z((t) obj, ((Z.e) obj2).t(), (Qa.e) obj3);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f21497u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    t tVar = (t) this.f21498v;
                    long j10 = this.f21499w;
                    if (this.f21500x.j2()) {
                        g gVar = this.f21500x;
                        this.f21497u = 1;
                        if (gVar.l2(tVar, j10, this) == objE) {
                            return objE;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                return D.f10906a;
            }

            public final Object z(t tVar, long j10, Qa.e eVar) {
                C0299a c0299a = new C0299a(this.f21500x, eVar);
                c0299a.f21498v = tVar;
                c0299a.f21499w = j10;
                return c0299a.t(D.f10906a);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D b(g gVar, Z.e eVar) {
            if (gVar.j2()) {
                gVar.k2().invoke();
            }
            return D.f10906a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(J j10, Qa.e eVar) {
            C0299a c0299a = new C0299a(g.this, null);
            final g gVar = g.this;
            Object objI = w.i(j10, c0299a, new Function1() { // from class: androidx.compose.foundation.f
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return g.a.b(gVar, (Z.e) obj);
                }
            }, eVar);
            return objI == Ra.b.e() ? objI : D.f10906a;
        }
    }

    public /* synthetic */ g(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, pVar, z10, z11, str, c3040g, aVar);
    }

    private final long z2(long j10) {
        long jZ0 = AbstractC2703k.j(this).Z0(((d1) AbstractC2700i.a(this, AbstractC1716q0.m())).d());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jZ0 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        return Z.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jZ0 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    public final void A2(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar) {
        y2(kVar, pVar, z10, z11, str, c3040g, aVar);
    }

    @Override // androidx.compose.foundation.a, p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        super.I0(c2521q, enumC2522s, j10);
        if (this.f21494c0) {
            return;
        }
        int i10 = 0;
        if (enumC2522s != EnumC2522s.Main) {
            if (enumC2522s != EnumC2522s.Final || this.f21495d0 == null) {
                return;
            }
            List listC = c2521q.c();
            int size = listC.size();
            while (i10 < size) {
                C c10 = (C) listC.get(i10);
                if (c10.o() && !p026bb.n.c(c10, this.f21495d0)) {
                    this.f21495d0 = null;
                    m2();
                    return;
                }
                i10++;
            }
            return;
        }
        C c11 = this.f21495d0;
        if (c11 == null) {
            if (w.n(c2521q, true, false, 2, null)) {
                C c12 = (C) c2521q.c().get(0);
                c12.a();
                this.f21495d0 = c12;
                if (j2()) {
                    o2(c12.h());
                    return;
                }
                return;
            }
            return;
        }
        List listC2 = c2521q.c();
        int size2 = listC2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!p114i0.r.c((C) listC2.get(i11))) {
                long jZ2 = z2(j10);
                List listC3 = c2521q.c();
                int size3 = listC3.size();
                while (i10 < size3) {
                    C c13 = (C) listC3.get(i10);
                    if (c13.o() || p114i0.r.f(c13, j10, jZ2)) {
                        this.f21495d0 = null;
                        m2();
                        return;
                    }
                    i10++;
                }
                return;
            }
        }
        ((C) c2521q.c().get(0)).a();
        if (j2()) {
            n2(c11.h());
            k2().invoke();
        }
        this.f21495d0 = null;
    }

    @Override // androidx.compose.foundation.a, p198o0.t0
    public void J0() {
        super.J0();
        if (this.f21495d0 != null) {
            this.f21495d0 = null;
            m2();
        }
    }

    @Override // androidx.compose.foundation.a
    public Q e2() {
        if (this.f21494c0) {
            return O.a(new a());
        }
        return null;
    }

    @Override // androidx.compose.foundation.a
    protected final boolean r2(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.a
    protected final boolean s2(KeyEvent keyEvent) {
        k2().invoke();
        return true;
    }

    private g(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar) {
        super(kVar, pVar, z10, z11, str, c3040g, aVar, null);
        this.f21494c0 = (p281u.h.f43307c && p281u.h.f43315k) ? false : true;
    }
}
