package p114i0;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p225q.C2878x;

/* JADX INFO: loaded from: classes.dex */
final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2878x f37381a = new C2878x(0, 1, null);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f37383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f37384c;

        public /* synthetic */ a(long j10, long j11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10);
        }

        public final boolean a() {
            return this.f37384c;
        }

        public final long b() {
            return this.f37383b;
        }

        public final long c() {
            return this.f37382a;
        }

        private a(long j10, long j11, boolean z10) {
            this.f37382a = j10;
            this.f37383b = j11;
            this.f37384c = z10;
        }
    }

    public final void a() {
        this.f37381a.c();
    }

    public final C2511g b(E e10, M m10) {
        long jC;
        boolean zA;
        long jA;
        C2878x c2878x = new C2878x(e10.b().size());
        List listB = e10.b();
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            F f10 = (F) listB.get(i10);
            a aVar = (a) this.f37381a.f(f10.d());
            if (aVar == null) {
                zA = false;
                jC = f10.k();
                jA = f10.f();
            } else {
                jC = aVar.c();
                zA = aVar.a();
                jA = m10.A(aVar.b());
            }
            c2878x.j(f10.d(), new C(f10.d(), f10.k(), f10.f(), f10.b(), f10.h(), jC, jA, zA, false, f10.j(), f10.c(), f10.i(), f10.e(), null));
            if (f10.b()) {
                this.f37381a.j(f10.d(), new a(f10.k(), f10.g(), f10.b(), null));
            } else {
                this.f37381a.k(f10.d());
            }
        }
        return new C2511g(c2878x, e10);
    }
}
