package p111hb;

import Na.N;
import Ua.c;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class d implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f37318t = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f37319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f37320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f37321s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(int i10, int i11, int i12) {
            return new d(i10, i11, i12);
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f37319q = i10;
        this.f37320r = c.b(i10, i11, i12);
        this.f37321s = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f37319q == dVar.f37319q && this.f37320r == dVar.f37320r && this.f37321s == dVar.f37321s;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f37319q * 31) + this.f37320r) * 31) + this.f37321s;
    }

    public boolean isEmpty() {
        if (this.f37321s > 0) {
            return this.f37319q > this.f37320r;
        }
        return this.f37319q < this.f37320r;
    }

    public final int n() {
        return this.f37319q;
    }

    public final int o() {
        return this.f37320r;
    }

    public final int p() {
        return this.f37321s;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public N iterator() {
        return new e(this.f37319q, this.f37320r, this.f37321s);
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f37321s > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f37319q);
            sb2.append("..");
            sb2.append(this.f37320r);
            sb2.append(" step ");
            i10 = this.f37321s;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f37319q);
            sb2.append(" downTo ");
            sb2.append(this.f37320r);
            sb2.append(" step ");
            i10 = -this.f37321s;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
