package androidx.compose.ui.layout;

import G.InterfaceC0871x0;
import G.InterfaceC0877z0;
import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p170m0.C;
import p198o0.D;
import p198o0.F0;
import p198o0.G;
import p225q.L;
import p225q.Z;

/* JADX INFO: loaded from: classes.dex */
final class u extends androidx.compose.ui.e.c implements D, F0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f22049E = -1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private f f22050F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Function1 f22051G;

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m f22052r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar) {
            super(1);
            this.f22052r = mVar;
        }

        public final void a(m.a aVar) {
            m.a.L(aVar, this.f22052r, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return Ma.D.f10906a;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ f f22054s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar) {
            super(1);
            this.f22054s = fVar;
        }

        public final void a(p170m0.y yVar) {
            u uVar = u.this;
            uVar.R1(uVar.O1().d());
            if (u.this.P1() > 0) {
                long jG = yVar.v().g();
                Z zE = this.f22054s.e();
                int i10 = (int) (jG >> 32);
                int i11 = (int) (jG & 4294967295L);
                z[] zVarArr = B.f21941b;
                int length = zVarArr.length;
                int i12 = 0;
                while (i12 < length) {
                    z zVar = zVarArr[i12];
                    Object objE = zE.e(zVar);
                    p026bb.n.d(objE);
                    C c10 = (C) objE;
                    p170m0.y yVar2 = yVar;
                    B.f(yVar2, zVar.a(), c10.a(), i10, i11);
                    if (c10.g()) {
                        B.f(yVar2, c10.c(), c10.d(), i10, i11);
                        B.f(yVar2, c10.e(), c10.f(), i10, i11);
                    }
                    B.f(yVar2, zVar.b(), c10.b(), i10, i11);
                    i12++;
                    yVar = yVar2;
                }
                p170m0.y yVar3 = yVar;
                if (u.this.M1().g()) {
                    L lM1 = u.this.M1();
                    u uVar2 = u.this;
                    Object[] objArr = lM1.f41685a;
                    int i13 = lM1.f41686b;
                    for (int i14 = 0; i14 < i13; i14++) {
                        InterfaceC0877z0 interfaceC0877z0 = (InterfaceC0877z0) objArr[i14];
                        o oVar = (o) uVar2.N1().get(i14);
                        Rect rect = (Rect) interfaceC0877z0.getValue();
                        yVar3.o0(oVar.a(), rect.left);
                        yVar3.o0(oVar.b(), rect.top);
                        yVar3.o0(oVar.c(), rect.right);
                        yVar3.o0(oVar.d(), rect.bottom);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p170m0.y) obj);
            return Ma.D.f10906a;
        }
    }

    public u(f fVar) {
        this.f22050F = fVar;
        this.f22051G = new b(fVar);
    }

    @Override // p198o0.F0
    public Object I() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    public final L M1() {
        return this.f22050F.c();
    }

    public final List N1() {
        return this.f22050F.b();
    }

    public final InterfaceC0871x0 O1() {
        return this.f22050F.d();
    }

    public final int P1() {
        return this.f22049E;
    }

    public final void Q1(f fVar) {
        if (this.f22050F != fVar) {
            this.f22050F = fVar;
            G.d(this);
        }
    }

    public final void R1(int i10) {
        this.f22049E = i10;
    }

    @Override // p198o0.D
    public p170m0.t d0(j jVar, p170m0.r rVar, long j10) {
        m mVarU = rVar.U(j10);
        return j.G(jVar, mVarU.C0(), mVarU.t0(), null, this.f22051G, new a(mVarU), 4, null);
    }
}
