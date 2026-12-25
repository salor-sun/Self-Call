package p031c2;

import D1.C0739v;
import D1.V;
import D1.X;
import G1.AbstractC0899v;
import Z1.D;
import java.util.List;
import p003a2.e;
import p003a2.n;
import p046d2.d;

/* JADX INFO: loaded from: classes.dex */
public interface A extends E {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X f27620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f27621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27622c;

        public a(X x10, int... iArr) {
            this(x10, iArr, 0);
        }

        public a(X x10, int[] iArr, int i10) {
            if (iArr.length == 0) {
                AbstractC0899v.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f27620a = x10;
            this.f27621b = iArr;
            this.f27622c = i10;
        }
    }

    public interface b {
        A[] a(a[] aVarArr, d dVar, D.b bVar, V v10);
    }

    boolean a(int i10, long j10);

    default boolean b(long j10, e eVar, List list) {
        return false;
    }

    int c();

    void disable();

    void enable();

    boolean g(int i10, long j10);

    void h(float f10);

    Object i();

    void m(boolean z10);

    int n(long j10, List list);

    int o();

    C0739v p();

    int q();

    void r(long j10, long j11, long j12, List list, n[] nVarArr);

    default void j() {
    }

    default void s() {
    }
}
