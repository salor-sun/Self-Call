package p198o0;

import I.c;
import java.util.Comparator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f40306c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f40307d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f40308a = new c(new I[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private I[] f40309b;

    public static final class a {

        /* JADX INFO: renamed from: o0.k0$a$a, reason: collision with other inner class name */
        private static final class C0539a implements Comparator {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0539a f40310q = new C0539a();

            private C0539a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(I i10, I i11) {
                int iH = n.h(i11.R(), i10.R());
                return iH != 0 ? iH : n.h(i10.hashCode(), i11.hashCode());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void b(I i10) {
        if (i10.T() > 0) {
            i10.G();
            i10.G1(false);
            c cVarF0 = i10.F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i11 = 0; i11 < iO; i11++) {
                b((I) objArr[i11]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        I[] iArr;
        this.f40308a.A(a.C0539a.f40310q);
        int iO = this.f40308a.o();
        I[] iArr2 = this.f40309b;
        if (iArr2 != null) {
            int length = iArr2.length;
            iArr = iArr2;
            if (length < iO) {
                iArr = new I[Math.max(16, this.f40308a.o())];
            }
        } else {
            iArr = new I[Math.max(16, this.f40308a.o())];
        }
        this.f40309b = null;
        for (int i10 = 0; i10 < iO; i10++) {
            iArr[i10] = this.f40308a.f7230q[i10];
        }
        this.f40308a.l();
        while (true) {
            iO--;
            if (-1 >= iO) {
                this.f40309b = iArr;
                return;
            }
            I i11 = iArr[iO];
            n.d(i11);
            if (i11.p0()) {
                b(i11);
            }
            iArr[iO] = 0;
        }
    }

    public final boolean c() {
        return this.f40308a.o() != 0;
    }

    public final void d(I i10) {
        if (i10.T() > 0) {
            this.f40308a.b(i10);
            i10.G1(true);
        }
    }

    public final void e(I i10) {
        if (i10.T() > 0) {
            this.f40308a.l();
            this.f40308a.b(i10);
            i10.G1(true);
        }
    }

    public final void f(I i10) {
        this.f40308a.r(i10);
    }
}
