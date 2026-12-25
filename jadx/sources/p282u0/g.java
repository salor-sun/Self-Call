package p282u0;

import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.d;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f43389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f43390c;

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f43391t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f43393v;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43391t = obj;
            this.f43393v |= Integer.MIN_VALUE;
            return g.this.e(0.0f, this);
        }
    }

    public g(int i10, Function2 function2) {
        this.f43388a = i10;
        this.f43389b = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(float f10, e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f43393v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f43393v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objW = aVar.f43391t;
        Object objE = b.e();
        int i11 = aVar.f43393v;
        if (i11 == 0) {
            r.b(objW);
            Function2 function2 = this.f43389b;
            Float fB = Sa.b.b(f10);
            aVar.f43393v = 1;
            objW = function2.w(fB, aVar);
            if (objW == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objW);
        }
        this.f43390c += ((Number) objW).floatValue();
        return D.f10906a;
    }

    public final float b() {
        return this.f43390c;
    }

    public final int c(int i10) {
        return p111hb.g.m(i10 - p055db.a.c(this.f43390c), 0, this.f43388a);
    }

    public final void d() {
        this.f43390c = 0.0f;
    }

    public final Object f(int i10, int i11, e eVar) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("Expected min=" + i10 + " ≤ max=" + i11).toString());
        }
        int i12 = i11 - i10;
        int i13 = this.f43388a;
        if (i12 > i13) {
            throw new IllegalArgumentException(("Expected range (" + i12 + ") to be ≤ viewportSize=" + this.f43388a).toString());
        }
        float f10 = i10;
        float f11 = this.f43390c;
        if (f10 >= f11 && i11 <= i13 + f11) {
            return D.f10906a;
        }
        if (f10 >= f11) {
            i10 = i11 - i13;
        }
        Object objG = g(i10, eVar);
        return objG == b.e() ? objG : D.f10906a;
    }

    public final Object g(float f10, e eVar) {
        Object objE = e(f10 - this.f43390c, eVar);
        return objE == b.e() ? objE : D.f10906a;
    }
}
