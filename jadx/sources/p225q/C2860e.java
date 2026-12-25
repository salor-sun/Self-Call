package p225q;

import Na.AbstractC1193n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p239r.d;

/* JADX INFO: renamed from: q.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2860e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f41730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41733d;

    public C2860e() {
        this(0, 1, null);
    }

    private final void c() {
        int[] iArr = this.f41730a;
        int length = iArr.length;
        int i10 = this.f41731b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i12];
        AbstractC1193n.j(iArr, iArr2, 0, i10, length);
        AbstractC1193n.j(this.f41730a, iArr2, i11, 0, this.f41731b);
        this.f41730a = iArr2;
        this.f41731b = 0;
        this.f41732c = length;
        this.f41733d = i12 - 1;
    }

    public final void a(int i10) {
        int[] iArr = this.f41730a;
        int i11 = this.f41732c;
        iArr[i11] = i10;
        int i12 = this.f41733d & (i11 + 1);
        this.f41732c = i12;
        if (i12 == this.f41731b) {
            c();
        }
    }

    public final void b() {
        this.f41732c = this.f41731b;
    }

    public final boolean d() {
        return this.f41731b == this.f41732c;
    }

    public final int e() {
        int i10 = this.f41731b;
        if (i10 == this.f41732c) {
            C2861f c2861f = C2861f.f41735a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f41730a[i10];
        this.f41731b = (i10 + 1) & this.f41733d;
        return i11;
    }

    public C2860e(int i10) {
        if (!(i10 >= 1)) {
            d.a("capacity must be >= 1");
        }
        if (!(i10 <= 1073741824)) {
            d.a("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f41733d = i10 - 1;
        this.f41730a = new int[i10];
    }

    public /* synthetic */ C2860e(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}
