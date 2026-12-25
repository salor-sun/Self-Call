package G;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: G.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0804a1 implements InterfaceC0869w1, Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f5780h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5781i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0810c1 f5782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0805b f5784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function2 f5785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p225q.K f5787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p225q.O f5788g;

    /* JADX INFO: renamed from: G.a1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(D1 d10, List list, InterfaceC0810c1 interfaceC0810c1) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objW0 = d10.W0((C0805b) list.get(i10), 0);
                C0804a1 c0804a1 = objW0 instanceof C0804a1 ? (C0804a1) objW0 : null;
                if (c0804a1 != null) {
                    c0804a1.c(interfaceC0810c1);
                }
            }
        }

        private a() {
        }
    }

    public C0804a1(InterfaceC0810c1 interfaceC0810c1) {
        this.f5782a = interfaceC0810c1;
    }

    private final void J(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 32 : i10 & (-33);
    }

    private final void N(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 16 : i10 & (-17);
    }

    private final boolean d(U u10, p225q.O o10) {
        p026bb.n.e(u10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        P1 p1C = u10.c();
        if (p1C == null) {
            p1C = Q1.k();
        }
        return !p1C.b(u10.l().a(), o10.e(u10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[LOOP:0: B:11:0x0020->B:35:0x0087, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a A[EDGE_INSN: B:39:0x008a->B:36:0x008a BREAK  A[LOOP:0: B:11:0x0020->B:35:0x0087], SYNTHETIC] */
    public static final Ma.D g(C0804a1 c0804a1, int i10, p225q.K k10, InterfaceC0870x interfaceC0870x) {
        int i11;
        if (c0804a1.f5786e == i10 && p026bb.n.c(k10, c0804a1.f5787f) && (interfaceC0870x instanceof B)) {
            long[] jArr = k10.f41679a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j10 = jArr[i12];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i12 != length) {
                            break;
                            break;
                        }
                        i12++;
                    } else {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((255 & j10) < 128) {
                                int i16 = (i12 << 3) + i15;
                                Object obj = k10.f41680b[i16];
                                boolean z10 = k10.f41681c[i16] != i10;
                                if (z10) {
                                    B b10 = (B) interfaceC0870x;
                                    b10.W(obj, c0804a1);
                                    i11 = i13;
                                    if (obj instanceof U) {
                                        b10.V((U) obj);
                                        p225q.O o10 = c0804a1.f5788g;
                                        if (o10 != null) {
                                            o10.u(obj);
                                        }
                                    }
                                } else {
                                    i11 = i13;
                                }
                                if (z10) {
                                    k10.s(i16);
                                }
                            } else {
                                i11 = i13;
                            }
                            j10 >>= i11;
                            i15++;
                            i13 = i11;
                        }
                        if (i14 != i13) {
                            break;
                        }
                        if (i12 != length) {
                            break;
                        }
                        i12++;
                    }
                }
            }
        }
        return Ma.D.f10906a;
    }

    private final boolean o() {
        return (this.f5783b & 32) != 0;
    }

    public final void A() {
        InterfaceC0810c1 interfaceC0810c1 = this.f5782a;
        if (interfaceC0810c1 != null) {
            interfaceC0810c1.e(this);
        }
        this.f5782a = null;
        this.f5787f = null;
        this.f5788g = null;
        this.f5785d = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[EDGE_INSN: B:32:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    public final void B() {
        p225q.K k10;
        InterfaceC0810c1 interfaceC0810c1 = this.f5782a;
        if (interfaceC0810c1 == null || (k10 = this.f5787f) == null) {
            return;
        }
        J(true);
        try {
            Object[] objArr = k10.f41680b;
            int[] iArr = k10.f41681c;
            long[] jArr = k10.f41679a;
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
                                Object obj = objArr[i13];
                                int i14 = iArr[i13];
                                interfaceC0810c1.b(obj);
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
        } finally {
            J(false);
        }
    }

    public final void C() {
        if (r()) {
            return;
        }
        N(true);
    }

    public final void D(C0805b c0805b) {
        this.f5784c = c0805b;
    }

    public final void E(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 2 : i10 & (-3);
    }

    public final void F(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 4 : i10 & (-5);
    }

    public final void G(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 64 : i10 & (-65);
    }

    public final void H(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : i10 & (-257);
    }

    public final void I(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 8 : i10 & (-9);
    }

    public final void K(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET : i10 & (-1025);
    }

    public final void L(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING : i10 & (-513);
    }

    public final void M(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : i10 & (-129);
    }

    public final void O(boolean z10) {
        int i10 = this.f5783b;
        this.f5783b = z10 ? i10 | 1 : i10 & (-2);
    }

    public final void P(int i10) {
        this.f5786e = i10;
        N(false);
    }

    @Override // G.InterfaceC0869w1
    public void a(Function2 function2) {
        this.f5785d = function2;
    }

    public final void c(InterfaceC0810c1 interfaceC0810c1) {
        this.f5782a = interfaceC0810c1;
    }

    public final void e(InterfaceC0838m interfaceC0838m) {
        Function2 function2 = this.f5785d;
        if (function2 == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        function2.w(interfaceC0838m, 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[LOOP:0: B:9:0x001c->B:22:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[SYNTHETIC] */
    public final Function1 f(final int i10) {
        final p225q.K k10 = this.f5787f;
        if (k10 != null && !s()) {
            Object[] objArr = k10.f41680b;
            int[] iArr = k10.f41681c;
            long[] jArr = k10.f41679a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr[i14];
                                if (iArr[i14] != i10) {
                                    return new Function1() { // from class: G.Z0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object c(Object obj2) {
                                            return C0804a1.g(this.f5772q, i10, k10, (InterfaceC0870x) obj2);
                                        }
                                    };
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 == 8) {
                            if (i11 != length) {
                                i11++;
                            }
                        }
                    } else if (i11 != length) {
                        i11++;
                    }
                }
            }
        }
        return null;
    }

    public final C0805b h() {
        return this.f5784c;
    }

    public final boolean i() {
        return this.f5785d != null;
    }

    @Override // G.Y0
    public void invalidate() {
        InterfaceC0810c1 interfaceC0810c1 = this.f5782a;
        if (interfaceC0810c1 != null) {
            interfaceC0810c1.j(this, null);
        }
    }

    public final boolean j() {
        return (this.f5783b & 2) != 0;
    }

    public final boolean k() {
        return (this.f5783b & 4) != 0;
    }

    public final boolean l() {
        return (this.f5783b & 64) != 0;
    }

    public final boolean m() {
        return (this.f5783b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
    }

    public final boolean n() {
        return (this.f5783b & 8) != 0;
    }

    public final boolean p() {
        return (this.f5783b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
    }

    public final boolean q() {
        return (this.f5783b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0;
    }

    public final boolean r() {
        return (this.f5783b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    public final boolean s() {
        return (this.f5783b & 16) != 0;
    }

    public final boolean t() {
        return (this.f5783b & 1) != 0;
    }

    public final boolean u() {
        if (this.f5782a != null) {
            C0805b c0805b = this.f5784c;
            if (c0805b != null ? c0805b.b() : false) {
                return true;
            }
        }
        return false;
    }

    public final EnumC0833k0 v(Object obj) {
        EnumC0833k0 enumC0833k0J;
        InterfaceC0810c1 interfaceC0810c1 = this.f5782a;
        return (interfaceC0810c1 == null || (enumC0833k0J = interfaceC0810c1.j(this, obj)) == null) ? EnumC0833k0.IGNORED : enumC0833k0J;
    }

    public final boolean w() {
        return this.f5788g != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[LOOP:0: B:19:0x002f->B:33:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[EDGE_INSN: B:36:0x0071->B:34:0x0071 BREAK  A[LOOP:0: B:19:0x002f->B:33:0x006e], SYNTHETIC] */
    public final boolean x(Object obj) {
        p225q.O o10;
        if (obj == null || (o10 = this.f5788g) == null) {
            return true;
        }
        if (obj instanceof U) {
            return d((U) obj, o10);
        }
        if (!(obj instanceof p225q.b0)) {
            return true;
        }
        p225q.b0 b0Var = (p225q.b0) obj;
        if (b0Var.e()) {
            Object[] objArr = b0Var.f41724b;
            long[] jArr = b0Var.f41723a;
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
                                Object obj2 = objArr[(i10 << 3) + i12];
                                if (!(obj2 instanceof U) || d((U) obj2, o10)) {
                                    return true;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return false;
    }

    public final void y(U u10, Object obj) {
        p225q.O o10 = this.f5788g;
        if (o10 == null) {
            o10 = new p225q.O(0, 1, null);
            this.f5788g = o10;
        }
        o10.x(u10, obj);
    }

    public final boolean z(Object obj) {
        int i10 = 0;
        if (o()) {
            return false;
        }
        p225q.K k10 = this.f5787f;
        int i11 = 1;
        if (k10 == null) {
            k10 = new p225q.K(i10, i11, null);
            this.f5787f = k10;
        }
        return k10.q(obj, this.f5786e, -1) == this.f5786e;
    }
}
