package p102h2;

import D1.C0739v;
import D1.InterfaceC0730l;
import G1.H;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface O {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f36882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36884d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f36881a = i10;
            this.f36882b = bArr;
            this.f36883c = i11;
            this.f36884d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f36881a == aVar.f36881a && this.f36883c == aVar.f36883c && this.f36884d == aVar.f36884d && Arrays.equals(this.f36882b, aVar.f36882b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f36881a * 31) + Arrays.hashCode(this.f36882b)) * 31) + this.f36883c) * 31) + this.f36884d;
        }
    }

    void a(long j10, int i10, int i11, int i12, a aVar);

    default int b(InterfaceC0730l interfaceC0730l, int i10, boolean z10) {
        return d(interfaceC0730l, i10, z10, 0);
    }

    default void c(H h10, int i10) {
        g(h10, i10, 0);
    }

    int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11);

    void e(C0739v c0739v);

    void g(H h10, int i10, int i11);

    default void f(long j10) {
    }
}
