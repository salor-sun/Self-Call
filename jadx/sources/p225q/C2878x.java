package p225q;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.a;
import p239r.d;

/* JADX INFO: renamed from: q.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2878x implements Cloneable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ boolean f41815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ long[] f41816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object[] f41817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ int f41818t;

    public C2878x() {
        this(0, 1, null);
    }

    public void c() {
        int i10 = this.f41818t;
        Object[] objArr = this.f41817s;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f41818t = 0;
        this.f41815q = false;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2878x clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        n.e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C2878x c2878x = (C2878x) objClone;
        c2878x.f41816r = (long[]) this.f41816r.clone();
        c2878x.f41817s = (Object[]) this.f41817s.clone();
        return c2878x;
    }

    public boolean e(long j10) {
        return g(j10) >= 0;
    }

    public Object f(long j10) {
        int iB = a.b(this.f41816r, this.f41818t, j10);
        if (iB < 0 || this.f41817s[iB] == AbstractC2879y.f41819a) {
            return null;
        }
        return this.f41817s[iB];
    }

    public int g(long j10) {
        if (this.f41815q) {
            int i10 = this.f41818t;
            long[] jArr = this.f41816r;
            Object[] objArr = this.f41817s;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC2879y.f41819a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f41815q = false;
            this.f41818t = i11;
        }
        return a.b(this.f41816r, this.f41818t, j10);
    }

    public boolean h() {
        return m() == 0;
    }

    public long i(int i10) {
        if (!(i10 >= 0 && i10 < this.f41818t)) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f41815q) {
            int i11 = this.f41818t;
            long[] jArr = this.f41816r;
            Object[] objArr = this.f41817s;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC2879y.f41819a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f41815q = false;
            this.f41818t = i12;
        }
        return this.f41816r[i10];
    }

    public void j(long j10, Object obj) {
        int iB = a.b(this.f41816r, this.f41818t, j10);
        if (iB >= 0) {
            this.f41817s[iB] = obj;
            return;
        }
        int i10 = ~iB;
        if (i10 < this.f41818t && this.f41817s[i10] == AbstractC2879y.f41819a) {
            this.f41816r[i10] = j10;
            this.f41817s[i10] = obj;
            return;
        }
        if (this.f41815q) {
            int i11 = this.f41818t;
            long[] jArr = this.f41816r;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f41817s;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != AbstractC2879y.f41819a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f41815q = false;
                this.f41818t = i12;
                i10 = ~a.b(this.f41816r, i12, j10);
            }
        }
        int i14 = this.f41818t;
        if (i14 >= this.f41816r.length) {
            int iF = a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f41816r, iF);
            n.f(jArrCopyOf, "copyOf(...)");
            this.f41816r = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41817s, iF);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41817s = objArrCopyOf;
        }
        int i15 = this.f41818t;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f41816r;
            int i16 = i10 + 1;
            AbstractC1193n.k(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f41817s;
            AbstractC1193n.l(objArr2, objArr2, i16, i10, this.f41818t);
        }
        this.f41816r[i10] = j10;
        this.f41817s[i10] = obj;
        this.f41818t++;
    }

    public void k(long j10) {
        int iB = a.b(this.f41816r, this.f41818t, j10);
        if (iB < 0 || this.f41817s[iB] == AbstractC2879y.f41819a) {
            return;
        }
        this.f41817s[iB] = AbstractC2879y.f41819a;
        this.f41815q = true;
    }

    public void l(int i10) {
        if (this.f41817s[i10] != AbstractC2879y.f41819a) {
            this.f41817s[i10] = AbstractC2879y.f41819a;
            this.f41815q = true;
        }
    }

    public int m() {
        if (this.f41815q) {
            int i10 = this.f41818t;
            long[] jArr = this.f41816r;
            Object[] objArr = this.f41817s;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC2879y.f41819a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f41815q = false;
            this.f41818t = i11;
        }
        return this.f41818t;
    }

    public Object n(int i10) {
        if (!(i10 >= 0 && i10 < this.f41818t)) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f41815q) {
            int i11 = this.f41818t;
            long[] jArr = this.f41816r;
            Object[] objArr = this.f41817s;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC2879y.f41819a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f41815q = false;
            this.f41818t = i12;
        }
        return this.f41817s[i10];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f41818t * 28);
        sb2.append('{');
        int i10 = this.f41818t;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(i(i11));
            sb2.append('=');
            Object objN = n(i11);
            if (objN != sb2) {
                sb2.append(objN);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public C2878x(int i10) {
        if (i10 == 0) {
            this.f41816r = a.f42287b;
            this.f41817s = a.f42288c;
        } else {
            int iF = a.f(i10);
            this.f41816r = new long[iF];
            this.f41817s = new Object[iF];
        }
    }

    public /* synthetic */ C2878x(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
