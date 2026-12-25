package p130j2;

import G1.AbstractC0879a;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.K;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O f38007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f38010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f38018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f38019n;

    public e(int i10, d dVar, O o10) {
        this.f38006a = dVar;
        int iB = dVar.b();
        boolean z10 = true;
        if (iB != 1 && iB != 2) {
            z10 = false;
        }
        AbstractC0879a.a(z10);
        this.f38008c = d(i10, iB == 2 ? 1667497984 : 1651965952);
        this.f38010e = dVar.a();
        this.f38007b = o10;
        this.f38009d = iB == 2 ? d(i10, 1650720768) : -1;
        this.f38017l = -1L;
        this.f38018m = new long[IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING];
        this.f38019n = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING];
        this.f38011f = dVar.f38003e;
    }

    private static int d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long e(int i10) {
        return (this.f38010e * ((long) i10)) / ((long) this.f38011f);
    }

    private K h(int i10) {
        return new K(((long) this.f38019n[i10]) * g(), this.f38018m[i10]);
    }

    public void a() {
        this.f38014i++;
    }

    public void b(long j10, boolean z10) {
        if (this.f38017l == -1) {
            this.f38017l = j10;
        }
        if (z10) {
            if (this.f38016k == this.f38019n.length) {
                long[] jArr = this.f38018m;
                this.f38018m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f38019n;
                this.f38019n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f38018m;
            int i10 = this.f38016k;
            jArr2[i10] = j10;
            this.f38019n[i10] = this.f38015j;
            this.f38016k = i10 + 1;
        }
        this.f38015j++;
    }

    public void c() {
        int i10;
        this.f38018m = Arrays.copyOf(this.f38018m, this.f38016k);
        this.f38019n = Arrays.copyOf(this.f38019n, this.f38016k);
        if (!k() || this.f38006a.f38005g == 0 || (i10 = this.f38016k) <= 0) {
            return;
        }
        this.f38011f = i10;
    }

    public long f() {
        return e(this.f38014i);
    }

    public long g() {
        return e(1);
    }

    public J.a i(long j10) {
        if (this.f38016k == 0) {
            return new J.a(new K(0L, this.f38017l));
        }
        int iG = (int) (j10 / g());
        int iJ = Y.j(this.f38019n, iG, true, true);
        if (this.f38019n[iJ] == iG) {
            return new J.a(h(iJ));
        }
        K kH = h(iJ);
        int i10 = iJ + 1;
        return i10 < this.f38018m.length ? new J.a(kH, h(i10)) : new J.a(kH);
    }

    public boolean j(int i10) {
        return this.f38008c == i10 || this.f38009d == i10;
    }

    public boolean k() {
        return (this.f38008c & 1651965952) == 1651965952;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f38019n, this.f38014i) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean m(InterfaceC2473q interfaceC2473q) {
        int i10 = this.f38013h;
        int iB = i10 - this.f38007b.b(interfaceC2473q, i10, false);
        this.f38013h = iB;
        boolean z10 = iB == 0;
        if (z10) {
            if (this.f38012g > 0) {
                this.f38007b.a(f(), l() ? 1 : 0, this.f38012g, 0, null);
            }
            a();
        }
        return z10;
    }

    public void n(int i10) {
        this.f38012g = i10;
        this.f38013h = i10;
    }

    public void o(long j10) {
        if (this.f38016k == 0) {
            this.f38014i = 0;
        } else {
            this.f38014i = this.f38019n[Y.k(this.f38018m, j10, true, true)];
        }
    }
}
