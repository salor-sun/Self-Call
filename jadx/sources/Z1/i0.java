package Z1;

import G1.AbstractC0879a;
import G1.InterfaceC0891m;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
final class i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0891m f19420c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f19419b = new SparseArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19418a = -1;

    public i0(InterfaceC0891m interfaceC0891m) {
        this.f19420c = interfaceC0891m;
    }

    public void a(int i10, Object obj) {
        if (this.f19418a == -1) {
            AbstractC0879a.g(this.f19419b.size() == 0);
            this.f19418a = 0;
        }
        if (this.f19419b.size() > 0) {
            SparseArray sparseArray = this.f19419b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            AbstractC0879a.a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC0891m interfaceC0891m = this.f19420c;
                SparseArray sparseArray2 = this.f19419b;
                interfaceC0891m.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f19419b.append(i10, obj);
    }

    public void b() {
        for (int i10 = 0; i10 < this.f19419b.size(); i10++) {
            this.f19420c.accept(this.f19419b.valueAt(i10));
        }
        this.f19418a = -1;
        this.f19419b.clear();
    }

    public void c(int i10) {
        for (int size = this.f19419b.size() - 1; size >= 0 && i10 < this.f19419b.keyAt(size); size--) {
            this.f19420c.accept(this.f19419b.valueAt(size));
            this.f19419b.removeAt(size);
        }
        this.f19418a = this.f19419b.size() > 0 ? Math.min(this.f19418a, this.f19419b.size() - 1) : -1;
    }

    public void d(int i10) {
        int i11 = 0;
        while (i11 < this.f19419b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f19419b.keyAt(i12)) {
                return;
            }
            this.f19420c.accept(this.f19419b.valueAt(i11));
            this.f19419b.removeAt(i11);
            int i13 = this.f19418a;
            if (i13 > 0) {
                this.f19418a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public Object e(int i10) {
        if (this.f19418a == -1) {
            this.f19418a = 0;
        }
        while (true) {
            int i11 = this.f19418a;
            if (i11 <= 0 || i10 >= this.f19419b.keyAt(i11)) {
                break;
            }
            this.f19418a--;
        }
        while (this.f19418a < this.f19419b.size() - 1 && i10 >= this.f19419b.keyAt(this.f19418a + 1)) {
            this.f19418a++;
        }
        return this.f19419b.valueAt(this.f19418a);
    }

    public Object f() {
        SparseArray sparseArray = this.f19419b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean g() {
        return this.f19419b.size() == 0;
    }
}
