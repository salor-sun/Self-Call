package H;

import G.D1;
import G.InterfaceC0811d;
import G.InterfaceC0849p1;
import Na.AbstractC1193n;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6512b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6514d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6517g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d[] f6511a = new d[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f6513c = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f6515e = new Object[16];

    public final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6520c;

        public a() {
        }

        @Override // H.e
        public Object a(int i10) {
            return i.this.f6515e[this.f6520c + i10];
        }

        public final d b() {
            return i.this.f6511a[this.f6518a];
        }

        public final boolean c() {
            if (this.f6518a >= i.this.f6512b) {
                return false;
            }
            d dVarB = b();
            this.f6519b += dVarB.d();
            this.f6520c += dVarB.f();
            int i10 = this.f6518a + 1;
            this.f6518a = i10;
            return i10 < i.this.f6512b;
        }

        @Override // H.e
        public int getInt(int i10) {
            return i.this.f6513c[this.f6519b + i10];
        }
    }

    private final int b(int i10, int i11) {
        return p111hb.g.e(i10 + p111hb.g.i(i10, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET), i11);
    }

    private final void k(int i10, int i11) {
        int[] iArr = new int[b(i10, i11)];
        AbstractC1193n.j(this.f6513c, iArr, 0, 0, i10);
        this.f6513c = iArr;
    }

    private final void l(int i10, int i11) {
        Object[] objArr = new Object[b(i10, i11)];
        System.arraycopy(this.f6515e, 0, objArr, 0, i10);
        this.f6515e = objArr;
    }

    private final void m() {
        int i10 = p111hb.g.i(this.f6512b, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        int i11 = this.f6512b;
        d[] dVarArr = new d[i10 + i11];
        System.arraycopy(this.f6511a, 0, dVarArr, 0, i11);
        this.f6511a = dVarArr;
    }

    public final void a() {
        this.f6512b = 0;
        this.f6514d = 0;
        AbstractC1193n.v(this.f6515e, null, 0, this.f6516f);
        this.f6516f = 0;
    }

    public final void c(d dVar) {
        int i10 = this.f6517g;
        int iD = dVar.d();
        if (i10 == ((iD == 0 ? 0 : -1) >>> (32 - iD))) {
            dVar.f();
        }
    }

    public final void d(InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
        if (g()) {
            a aVar = new a();
            while (true) {
                InterfaceC0811d interfaceC0811d2 = interfaceC0811d;
                D1 d11 = d10;
                InterfaceC0849p1 interfaceC0849p2 = interfaceC0849p1;
                f fVar2 = fVar;
                aVar.b().b(aVar, interfaceC0811d2, d11, interfaceC0849p2, fVar2);
                if (!aVar.c()) {
                    break;
                }
                interfaceC0811d = interfaceC0811d2;
                d10 = d11;
                interfaceC0849p1 = interfaceC0849p2;
                fVar = fVar2;
            }
        }
        a();
    }

    public final int e() {
        return this.f6512b;
    }

    public final boolean f() {
        return e() == 0;
    }

    public final boolean g() {
        return e() != 0;
    }

    public final void h(i iVar) {
        d[] dVarArr = this.f6511a;
        int i10 = this.f6512b - 1;
        this.f6512b = i10;
        d dVar = dVarArr[i10];
        dVarArr[i10] = null;
        iVar.j(dVar);
        Object[] objArr = this.f6515e;
        Object[] objArr2 = iVar.f6515e;
        int iF = iVar.f6516f - dVar.f();
        int iF2 = this.f6516f - dVar.f();
        System.arraycopy(objArr, iF2, objArr2, iF, this.f6516f - iF2);
        AbstractC1193n.v(this.f6515e, null, this.f6516f - dVar.f(), this.f6516f);
        AbstractC1193n.j(this.f6513c, iVar.f6513c, iVar.f6514d - dVar.d(), this.f6514d - dVar.d(), this.f6514d);
        this.f6516f -= dVar.f();
        this.f6514d -= dVar.d();
    }

    public final void i(d dVar) {
        j(dVar);
    }

    public final void j(d dVar) {
        if (this.f6512b == this.f6511a.length) {
            m();
        }
        int iD = this.f6514d + dVar.d();
        int length = this.f6513c.length;
        if (iD > length) {
            k(length, iD);
        }
        int iF = this.f6516f + dVar.f();
        int length2 = this.f6515e.length;
        if (iF > length2) {
            l(length2, iF);
        }
        d[] dVarArr = this.f6511a;
        int i10 = this.f6512b;
        this.f6512b = i10 + 1;
        dVarArr[i10] = dVar;
        this.f6514d += dVar.d();
        this.f6516f += dVar.f();
    }

    public String toString() {
        return super.toString();
    }

    public static final class b {
        public static final void b(i iVar, int i10, Object obj) {
            iVar.f6515e[(iVar.f6516f - iVar.f6511a[iVar.f6512b - 1].f()) + i10] = obj;
        }

        public static final void c(i iVar, int i10, Object obj, int i11, Object obj2) {
            int iF = iVar.f6516f - iVar.f6511a[iVar.f6512b - 1].f();
            Object[] objArr = iVar.f6515e;
            objArr[i10 + iF] = obj;
            objArr[iF + i11] = obj2;
        }

        public static final void d(i iVar, int i10, Object obj, int i11, Object obj2, int i12, Object obj3, int i13, Object obj4) {
            int iF = iVar.f6516f - iVar.f6511a[iVar.f6512b - 1].f();
            Object[] objArr = iVar.f6515e;
            objArr[i10 + iF] = obj;
            objArr[i11 + iF] = obj2;
            objArr[i12 + iF] = obj3;
            objArr[iF + i13] = obj4;
        }

        public static final void e(i iVar, int i10, Object obj, int i11, Object obj2, int i12, Object obj3) {
            int iF = iVar.f6516f - iVar.f6511a[iVar.f6512b - 1].f();
            Object[] objArr = iVar.f6515e;
            objArr[i10 + iF] = obj;
            objArr[i11 + iF] = obj2;
            objArr[iF + i12] = obj3;
        }

        public static i a(i iVar) {
            return iVar;
        }
    }
}
