package Wc;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class V {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18304h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f18310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V f18311g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public V() {
        this.f18305a = new byte[8192];
        this.f18309e = true;
        this.f18308d = false;
    }

    public final void a() {
        int i10;
        V v10 = this.f18311g;
        if (v10 == this) {
            throw new IllegalStateException("cannot compact");
        }
        p026bb.n.d(v10);
        if (v10.f18309e) {
            int i11 = this.f18307c - this.f18306b;
            V v11 = this.f18311g;
            p026bb.n.d(v11);
            int i12 = 8192 - v11.f18307c;
            V v12 = this.f18311g;
            p026bb.n.d(v12);
            if (v12.f18308d) {
                i10 = 0;
            } else {
                V v13 = this.f18311g;
                p026bb.n.d(v13);
                i10 = v13.f18306b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            V v14 = this.f18311g;
            p026bb.n.d(v14);
            g(v14, i11);
            b();
            W.b(this);
        }
    }

    public final V b() {
        V v10 = this.f18310f;
        if (v10 == this) {
            v10 = null;
        }
        V v11 = this.f18311g;
        p026bb.n.d(v11);
        v11.f18310f = this.f18310f;
        V v12 = this.f18310f;
        p026bb.n.d(v12);
        v12.f18311g = this.f18311g;
        this.f18310f = null;
        this.f18311g = null;
        return v10;
    }

    public final V c(V v10) {
        p026bb.n.g(v10, "segment");
        v10.f18311g = this;
        v10.f18310f = this.f18310f;
        V v11 = this.f18310f;
        p026bb.n.d(v11);
        v11.f18311g = v10;
        this.f18310f = v10;
        return v10;
    }

    public final V d() {
        this.f18308d = true;
        return new V(this.f18305a, this.f18306b, this.f18307c, true, false);
    }

    public final V e(int i10) {
        V vC;
        if (i10 <= 0 || i10 > this.f18307c - this.f18306b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            vC = d();
        } else {
            vC = W.c();
            byte[] bArr = this.f18305a;
            byte[] bArr2 = vC.f18305a;
            int i11 = this.f18306b;
            AbstractC1193n.m(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        vC.f18307c = vC.f18306b + i10;
        this.f18306b += i10;
        V v10 = this.f18311g;
        p026bb.n.d(v10);
        v10.c(vC);
        return vC;
    }

    public final V f() {
        byte[] bArr = this.f18305a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        p026bb.n.f(bArrCopyOf, "copyOf(...)");
        return new V(bArrCopyOf, this.f18306b, this.f18307c, false, true);
    }

    public final void g(V v10, int i10) {
        p026bb.n.g(v10, "sink");
        if (!v10.f18309e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = v10.f18307c;
        if (i11 + i10 > 8192) {
            if (v10.f18308d) {
                throw new IllegalArgumentException();
            }
            int i12 = v10.f18306b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = v10.f18305a;
            AbstractC1193n.m(bArr, bArr, 0, i12, i11, 2, null);
            v10.f18307c -= v10.f18306b;
            v10.f18306b = 0;
        }
        byte[] bArr2 = this.f18305a;
        byte[] bArr3 = v10.f18305a;
        int i13 = v10.f18307c;
        int i14 = this.f18306b;
        AbstractC1193n.h(bArr2, bArr3, i13, i14, i14 + i10);
        v10.f18307c += i10;
        this.f18306b += i10;
    }

    public V(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        p026bb.n.g(bArr, "data");
        this.f18305a = bArr;
        this.f18306b = i10;
        this.f18307c = i11;
        this.f18308d = z10;
        this.f18309e = z11;
    }
}
