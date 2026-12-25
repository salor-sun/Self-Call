package V;

import K0.v;
import Ma.D;
import Na.AbstractC1199u;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.T0;
import androidx.compose.ui.platform.U0;
import androidx.lifecycle.InterfaceC1797e;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.p;
import p198o0.n0;
import p225q.AbstractC2869n;
import p225q.AbstractC2870o;
import p225q.F;
import p225q.O;
import p296v0.B;
import p296v0.C3034a;
import p296v0.C3040g;
import p296v0.s;
import p296v0.u;
import p296v0.w;
import p296v0.x;
import p338y0.C3206d;
import p338y0.M0;
import p338y0.N0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o, InterfaceC1797e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final a f17538F = new a(null);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f17539G = 8;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f17540A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private T0 f17542C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f17543D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AndroidComposeView f17545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p012ab.a f17546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p240r0.d f17547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f17548t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f17549u = 100;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private EnumC0252b f17550v = EnumC0252b.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17551w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p364zc.g f17552x = p364zc.j.b(1, null, null, 6, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Handler f17553y = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AbstractC2869n f17554z = AbstractC2870o.b();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private F f17541B = AbstractC2870o.c();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Runnable f17544E = new Runnable() { // from class: V.a
        @Override // java.lang.Runnable
        public final void run() {
            b.k(this.f17537q);
        }
    };

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V.b$b, reason: collision with other inner class name */
    private enum EnumC0252b {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f17558t = Ta.a.a(a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f17559a = new c();

        private c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void b(b bVar, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            u uVar;
            s sVarB;
            C3034a c3034a;
            Function1 function1;
            int size = longSparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                long jKeyAt = longSparseArray.keyAt(i10);
                ViewTranslationResponse viewTranslationResponseA = i.a(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (uVar = (u) bVar.m().b((int) jKeyAt)) != null && (sVarB = uVar.b()) != null && (c3034a = (C3034a) p296v0.m.a(sVarB.y(), p296v0.k.f44418a.y())) != null && (function1 = (Function1) c3034a.a()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f17559a.b(bVar, longSparseArray);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x006d  */
        /* JADX WARN: Multi-variable type inference failed */
        public final void c(b bVar, long[] jArr, int[] iArr, Consumer consumer) {
            s sVarB;
            String strD;
            for (long j10 : jArr) {
                u uVar = (u) bVar.m().b((int) j10);
                if (uVar != null && (sVarB = uVar.b()) != null) {
                    V.d.a();
                    ViewTranslationRequest.Builder builderA = V.c.a(bVar.n().getAutofillId(), sVarB.q());
                    List list = (List) p296v0.m.a(sVarB.y(), x.f44485a.G());
                    if (list != null && (strD = M0.a.d(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderA.setValue("android:text", TranslationRequestValue.forText(new C3206d(strD, null, 2, 0 == true ? 1 : 0)));
                        consumer.accept(builderA.build());
                    }
                }
            }
        }

        public final void d(final b bVar, final LongSparseArray longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (p026bb.n.c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(bVar, longSparseArray);
            } else {
                bVar.n().post(new Runnable() { // from class: V.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(bVar, longSparseArray);
                    }
                });
            }
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17560a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17560a = iArr;
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17561t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f17562u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f17564w;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f17562u = obj;
            this.f17564w |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    static final class f extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ T0 f17565r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ b f17566s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(T0 t10, b bVar) {
            super(2);
            this.f17565r = t10;
            this.f17566s = bVar;
        }

        public final void a(int i10, s sVar) {
            if (this.f17565r.a().a(sVar.q())) {
                return;
            }
            this.f17566s.G(i10, sVar);
            this.f17566s.r();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (s) obj2);
            return D.f10906a;
        }
    }

    static final class g extends p implements Function2 {
        g() {
            super(2);
        }

        public final void a(int i10, s sVar) {
            b.this.G(i10, sVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (s) obj2);
            return D.f10906a;
        }
    }

    public b(AndroidComposeView androidComposeView, p012ab.a aVar) {
        this.f17545q = androidComposeView;
        this.f17546r = aVar;
        this.f17542C = new T0(androidComposeView.getSemanticsOwner().d(), AbstractC2870o.b());
    }

    private final void A() {
        F f10 = this.f17541B;
        int[] iArr = f10.f41779b;
        long[] jArr = f10.f41778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = iArr[(i10 << 3) + i12];
                        if (!m().a(i13)) {
                            g(i13);
                            r();
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void C(int i10, String str) {
        p240r0.d dVar;
        if (Build.VERSION.SDK_INT >= 29 && (dVar = this.f17547s) != null) {
            AutofillId autofillIdB = dVar.b(i10);
            if (autofillIdB != null) {
                dVar.f(autofillIdB, str);
            } else {
                p156l0.a.c("Invalid content capture ID");
                throw new Ma.g();
            }
        }
    }

    private final void D() {
        C3034a c3034a;
        Function1 function1;
        AbstractC2869n abstractC2869nM = m();
        Object[] objArr = abstractC2869nM.f41780c;
        long[] jArr = abstractC2869nM.f41778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        p296v0.l lVarY = ((u) objArr[(i10 << 3) + i12]).b().y();
                        if (p026bb.n.c(p296v0.m.a(lVarY, x.f44485a.s()), Boolean.FALSE) && (c3034a = (C3034a) p296v0.m.a(lVarY, p296v0.k.f44418a.z())) != null && (function1 = (Function1) c3034a.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final p240r0.f F(s sVar, int i10) {
        p240r0.b bVarA;
        AutofillId autofillIdA;
        String strE;
        p240r0.d dVar = this.f17547s;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || (bVarA = p240r0.e.a(this.f17545q)) == null) {
            return null;
        }
        s sVarT = sVar.t();
        if (sVarT != null) {
            autofillIdA = dVar.b(sVarT.q());
            if (autofillIdA == null) {
                return null;
            }
        } else {
            autofillIdA = bVarA.a();
        }
        p240r0.f fVarC = dVar.c(autofillIdA, sVar.q());
        if (fVarC == null) {
            return null;
        }
        p296v0.l lVarY = sVar.y();
        x xVar = x.f44485a;
        if (lVarY.n(xVar.y())) {
            return null;
        }
        Bundle bundleA = fVarC.a();
        if (bundleA != null) {
            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f17540A);
            bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i10);
        }
        String str = (String) p296v0.m.a(lVarY, xVar.F());
        if (str != null) {
            fVarC.e(sVar.q(), null, null, str);
        }
        if (((Boolean) p296v0.m.a(lVarY, xVar.t())) != null) {
            fVarC.b("android.widget.ViewGroup");
        }
        List list = (List) p296v0.m.a(lVarY, xVar.G());
        if (list != null) {
            fVarC.b("android.widget.TextView");
            fVarC.f(M0.a.d(list, "\n", null, null, 0, null, null, 62, null));
        }
        C3206d c3206d = (C3206d) p296v0.m.a(lVarY, xVar.g());
        if (c3206d != null) {
            fVarC.b("android.widget.EditText");
            fVarC.f(c3206d);
        }
        List list2 = (List) p296v0.m.a(lVarY, xVar.d());
        if (list2 != null) {
            fVarC.c(M0.a.d(list2, "\n", null, null, 0, null, null, 62, null));
        }
        C3040g c3040g = (C3040g) p296v0.m.a(lVarY, xVar.A());
        if (c3040g != null && (strE = U0.e(c3040g.p())) != null) {
            fVarC.b(strE);
        }
        N0 n0C = U0.c(lVarY);
        if (n0C != null) {
            M0 m0K = n0C.k();
            fVarC.g(v.h(m0K.i().l()) * m0K.b().getDensity() * m0K.b().P0(), 0, 0, 0);
        }
        Z.g gVarJ = sVar.j();
        fVarC.d((int) gVarJ.e(), (int) gVarJ.h(), 0, 0, (int) (gVarJ.f() - gVarJ.e()), (int) (gVarJ.c() - gVarJ.h()));
        return fVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(int i10, s sVar) {
        if (p()) {
            J(sVar);
            f(sVar.q(), F(sVar, i10));
            l(sVar, new g());
        }
    }

    private final void H(s sVar) {
        if (p()) {
            g(sVar.q());
            List listV = sVar.v();
            int size = listV.size();
            for (int i10 = 0; i10 < size; i10++) {
                H((s) listV.get(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    private final void I() {
        this.f17541B.g();
        AbstractC2869n abstractC2869nM = m();
        int[] iArr = abstractC2869nM.f41779b;
        Object[] objArr = abstractC2869nM.f41780c;
        long[] jArr = abstractC2869nM.f41778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            this.f17541B.q(iArr[i13], new T0(((u) objArr[i13]).b(), m()));
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f17542C = new T0(this.f17545q.getSemanticsOwner().d(), m());
    }

    private final void J(s sVar) {
        C3034a c3034a;
        Function1 function1;
        Function1 function2;
        p296v0.l lVarY = sVar.y();
        Boolean bool = (Boolean) p296v0.m.a(lVarY, x.f44485a.s());
        if (this.f17550v == EnumC0252b.SHOW_ORIGINAL && p026bb.n.c(bool, Boolean.TRUE)) {
            C3034a c3034a2 = (C3034a) p296v0.m.a(lVarY, p296v0.k.f44418a.z());
            if (c3034a2 == null || (function2 = (Function1) c3034a2.a()) == null) {
                return;
            }
            return;
        }
        if (this.f17550v != EnumC0252b.SHOW_TRANSLATED || !p026bb.n.c(bool, Boolean.FALSE) || (c3034a = (C3034a) p296v0.m.a(lVarY, p296v0.k.f44418a.z())) == null || (function1 = (Function1) c3034a.a()) == null) {
            return;
        }
    }

    private final void f(int i10, p240r0.f fVar) {
        if (fVar == null) {
            return;
        }
        this.f17548t.add(new m(i10, this.f17540A, n.VIEW_APPEAR, fVar));
    }

    private final void g(int i10) {
        this.f17548t.add(new m(i10, this.f17540A, n.VIEW_DISAPPEAR, null));
    }

    private final void h(AbstractC2869n abstractC2869n) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        s sVar;
        int i11;
        s sVar2;
        long j12;
        int i12;
        long[] jArr3;
        AbstractC2869n abstractC2869n2 = abstractC2869n;
        int[] iArr3 = abstractC2869n2.f41779b;
        long[] jArr4 = abstractC2869n2.f41778a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j13 = jArr4[i13];
            char c11 = 7;
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                int i16 = 0;
                while (i16 < i15) {
                    if ((j13 & 255) < 128) {
                        int i17 = iArr3[(i13 << 3) + i16];
                        c10 = c11;
                        T0 t10 = (T0) this.f17541B.b(i17);
                        u uVar = (u) abstractC2869n2.b(i17);
                        s sVarB = uVar != null ? uVar.b() : null;
                        if (sVarB == null) {
                            p156l0.a.c("no value for specified key");
                            throw new Ma.g();
                        }
                        if (t10 == null) {
                            O oY = sVarB.y().y();
                            j11 = j14;
                            Object[] objArr = oY.f41701b;
                            long[] jArr5 = oY.f41700a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i18 = 0;
                                int i19 = i14;
                                while (true) {
                                    long j15 = jArr5[i18];
                                    iArr2 = iArr3;
                                    if ((((~j15) << c10) & j15 & j11) != j11) {
                                        int i20 = 8 - ((~(i18 - length2)) >>> 31);
                                        int i21 = 0;
                                        while (i21 < i20) {
                                            if ((j15 & 255) < 128) {
                                                i12 = i21;
                                                B b10 = (B) objArr[(i18 << 3) + i21];
                                                x xVar = x.f44485a;
                                                jArr3 = jArr4;
                                                if (p026bb.n.c(b10, xVar.G())) {
                                                    List list = (List) p296v0.m.a(sVarB.y(), xVar.G());
                                                    C(sVarB.q(), String.valueOf(list != null ? (C3206d) AbstractC1199u.l0(list) : null));
                                                }
                                            } else {
                                                i12 = i21;
                                                jArr3 = jArr4;
                                            }
                                            j15 >>= i19;
                                            i21 = i12 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i20 != i19) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i18 == length2) {
                                        break;
                                    }
                                    i18++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                    i19 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j11 = j14;
                            O oY2 = sVarB.y().y();
                            Object[] objArr2 = oY2.f41701b;
                            long[] jArr6 = oY2.f41700a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i22 = 0;
                                while (true) {
                                    long j16 = jArr6[i22];
                                    long[] jArr7 = jArr6;
                                    Object[] objArr3 = objArr2;
                                    if ((((~j16) << c10) & j16 & j11) != j11) {
                                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                        int i24 = 0;
                                        while (i24 < i23) {
                                            if ((j16 & 255) < 128) {
                                                i11 = i24;
                                                B b11 = (B) objArr3[(i22 << 3) + i24];
                                                x xVar2 = x.f44485a;
                                                sVar2 = sVarB;
                                                if (p026bb.n.c(b11, xVar2.G())) {
                                                    List list2 = (List) p296v0.m.a(t10.b(), xVar2.G());
                                                    C3206d c3206d = list2 != null ? (C3206d) AbstractC1199u.l0(list2) : null;
                                                    j12 = j13;
                                                    List list3 = (List) p296v0.m.a(sVar2.y(), xVar2.G());
                                                    C3206d c3206d2 = list3 != null ? (C3206d) AbstractC1199u.l0(list3) : null;
                                                    if (!p026bb.n.c(c3206d, c3206d2)) {
                                                        C(sVar2.q(), String.valueOf(c3206d2));
                                                    }
                                                }
                                                j16 >>= 8;
                                                i24 = i11 + 1;
                                                sVarB = sVar2;
                                                j13 = j12;
                                            } else {
                                                i11 = i24;
                                                sVar2 = sVarB;
                                            }
                                            j12 = j13;
                                            j16 >>= 8;
                                            i24 = i11 + 1;
                                            sVarB = sVar2;
                                            j13 = j12;
                                        }
                                        sVar = sVarB;
                                        j10 = j13;
                                        if (i23 != 8) {
                                            break;
                                        }
                                    } else {
                                        sVar = sVarB;
                                        j10 = j13;
                                    }
                                    if (i22 == length3) {
                                        break;
                                    }
                                    i22++;
                                    objArr2 = objArr3;
                                    jArr6 = jArr7;
                                    sVarB = sVar;
                                    j13 = j10;
                                }
                            }
                            i10 = 8;
                        }
                        j10 = j13;
                        i10 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j10 = j13;
                        c10 = c11;
                        j11 = j14;
                        i10 = i14;
                    }
                    j13 = j10 >> i10;
                    i16++;
                    abstractC2869n2 = abstractC2869n;
                    i14 = i10;
                    c11 = c10;
                    j14 = j11;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i15 != i14) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i13 == length) {
                return;
            }
            i13++;
            abstractC2869n2 = abstractC2869n;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void i() {
        C3034a c3034a;
        p012ab.a aVar;
        AbstractC2869n abstractC2869nM = m();
        Object[] objArr = abstractC2869nM.f41780c;
        long[] jArr = abstractC2869nM.f41778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        p296v0.l lVarY = ((u) objArr[(i10 << 3) + i12]).b().y();
                        if (p296v0.m.a(lVarY, x.f44485a.s()) != null && (c3034a = (C3034a) p296v0.m.a(lVarY, p296v0.k.f44418a.a())) != null && (aVar = (p012ab.a) c3034a.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(b bVar) {
        if (bVar.p()) {
            Trace.beginSection("ContentCapture:changeChecker");
            try {
                n0.y(bVar.f17545q, false, 1, null);
                bVar.A();
                Trace.beginSection("ContentCapture:sendAppearEvents");
                try {
                    bVar.z(bVar.f17545q.getSemanticsOwner().d(), bVar.f17542C);
                    D d10 = D.f10906a;
                    Trace.endSection();
                    bVar.h(bVar.m());
                    bVar.I();
                    bVar.f17543D = false;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    private final void l(s sVar, Function2 function2) {
        List listV = sVar.v();
        int size = listV.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = listV.get(i11);
            if (m().a(((s) obj).q())) {
                function2.w(Integer.valueOf(i10), obj);
                i10++;
            }
        }
    }

    private final void o() {
        C3034a c3034a;
        Function1 function1;
        AbstractC2869n abstractC2869nM = m();
        Object[] objArr = abstractC2869nM.f41780c;
        long[] jArr = abstractC2869nM.f41778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        p296v0.l lVarY = ((u) objArr[(i10 << 3) + i12]).b().y();
                        if (p026bb.n.c(p296v0.m.a(lVarY, x.f44485a.s()), Boolean.TRUE) && (c3034a = (C3034a) p296v0.m.a(lVarY, p296v0.k.f44418a.z())) != null && (function1 = (Function1) c3034a.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void q() {
        p240r0.d dVar = this.f17547s;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || this.f17548t.isEmpty()) {
            return;
        }
        List list = this.f17548t;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = (m) list.get(i10);
            int i11 = d.f17560a[mVar.c().ordinal()];
            if (i11 == 1) {
                p240r0.f fVarB = mVar.b();
                if (fVarB != null) {
                    dVar.d(fVarB.h());
                }
            } else {
                if (i11 != 2) {
                    throw new Ma.n();
                }
                AutofillId autofillIdB = dVar.b(mVar.a());
                if (autofillIdB != null) {
                    dVar.e(autofillIdB);
                }
            }
        }
        dVar.a();
        this.f17548t.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        this.f17552x.d(D.f10906a);
    }

    private final void z(s sVar, T0 t10) {
        l(sVar, new f(t10, this));
        List listV = sVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar2 = (s) listV.get(i10);
            if (m().a(sVar2.q()) && this.f17541B.a(sVar2.q())) {
                Object objB = this.f17541B.b(sVar2.q());
                if (objB == null) {
                    p156l0.a.c("node not present in pruned tree before this change");
                    throw new Ma.g();
                }
                z(sVar2, (T0) objB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (p336xc.Y.a(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Qa.e r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof V.b.e
            if (r0 == 0) goto L13
            r0 = r9
            V.b$e r0 = (V.b.e) r0
            int r1 = r0.f17564w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17564w = r1
            goto L18
        L13:
            V.b$e r0 = new V.b$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f17562u
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f17564w
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r2 = r0.f17561t
            zc.i r2 = (p364zc.i) r2
            Ma.r.b(r9)
        L2f:
            r9 = r2
            goto L4a
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            java.lang.Object r2 = r0.f17561t
            zc.i r2 = (p364zc.i) r2
            Ma.r.b(r9)
            goto L58
        L41:
            Ma.r.b(r9)
            zc.g r9 = r8.f17552x
            zc.i r9 = r9.iterator()
        L4a:
            r0.f17561t = r9
            r0.f17564w = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L55
            goto L85
        L55:
            r7 = r2
            r2 = r9
            r9 = r7
        L58:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r2.next()
            boolean r9 = r8.p()
            if (r9 == 0) goto L6c
            r8.q()
        L6c:
            boolean r9 = r8.f17543D
            if (r9 != 0) goto L79
            r8.f17543D = r4
            android.os.Handler r9 = r8.f17553y
            java.lang.Runnable r5 = r8.f17544E
            r9.post(r5)
        L79:
            long r5 = r8.f17549u
            r0.f17561t = r2
            r0.f17564w = r3
            java.lang.Object r9 = p336xc.Y.a(r5, r0)
            if (r9 != r1) goto L2f
        L85:
            return r1
        L86:
            Ma.D r9 = Ma.D.f10906a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: V.b.d(Qa.e):java.lang.Object");
    }

    public final AbstractC2869n m() {
        if (this.f17551w) {
            this.f17551w = false;
            this.f17554z = w.a(this.f17545q.getSemanticsOwner(), -1);
            this.f17540A = System.currentTimeMillis();
        }
        return this.f17554z;
    }

    public final AndroidComposeView n() {
        return this.f17545q;
    }

    @Override // androidx.lifecycle.InterfaceC1797e
    public void onStart(r rVar) {
        this.f17547s = (p240r0.d) this.f17546r.invoke();
        G(-1, this.f17545q.getSemanticsOwner().d());
        q();
    }

    @Override // androidx.lifecycle.InterfaceC1797e
    public void onStop(r rVar) {
        H(this.f17545q.getSemanticsOwner().d());
        q();
        this.f17547s = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f17553y.removeCallbacks(this.f17544E);
        this.f17547s = null;
    }

    public final boolean p() {
        return o.f17578e.a() && this.f17547s != null;
    }

    public final void s() {
        this.f17550v = EnumC0252b.SHOW_ORIGINAL;
        i();
    }

    public final void t(long[] jArr, int[] iArr, Consumer consumer) {
        c.f17559a.c(this, jArr, iArr, consumer);
    }

    public final void u() {
        this.f17550v = EnumC0252b.SHOW_ORIGINAL;
        o();
    }

    public final void v() {
        this.f17551w = true;
        if (p()) {
            r();
        }
    }

    public final void w() {
        this.f17551w = true;
        if (!p() || this.f17543D) {
            return;
        }
        this.f17543D = true;
        this.f17553y.post(this.f17544E);
    }

    public final void x() {
        this.f17550v = EnumC0252b.SHOW_TRANSLATED;
        D();
    }

    public final void y(b bVar, LongSparseArray longSparseArray) {
        c.f17559a.d(bVar, longSparseArray);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
