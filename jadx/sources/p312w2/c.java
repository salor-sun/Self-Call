package p312w2;

import D1.H;
import G1.AbstractC0879a;
import G1.Y;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1930m;

/* JADX INFO: loaded from: classes.dex */
public final class c implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f44885a;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator f44886d = new Comparator() { // from class: w2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                c.a aVar = (c.a) obj;
                c.a aVar2 = (c.a) obj2;
                return AbstractC1930m.j().e(aVar.f44887a, aVar2.f44887a).e(aVar.f44888b, aVar2.f44888b).d(aVar.f44889c, aVar2.f44889c).i();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f44887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f44888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f44889c;

        public a(long j10, long j11, int i10) {
            AbstractC0879a.a(j10 < j11);
            this.f44887a = j10;
            this.f44888b = j11;
            this.f44889c = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f44887a == aVar.f44887a && this.f44888b == aVar.f44888b && this.f44889c == aVar.f44889c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f44887a), Long.valueOf(this.f44888b), Integer.valueOf(this.f44889c));
        }

        public String toString() {
            return Y.J("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f44887a), Long.valueOf(this.f44888b), Integer.valueOf(this.f44889c));
        }
    }

    public c(List list) {
        this.f44885a = list;
        AbstractC0879a.a(!d(list));
    }

    private static boolean d(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = ((a) list.get(0)).f44888b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (((a) list.get(i10)).f44887a < j10) {
                return true;
            }
            j10 = ((a) list.get(i10)).f44888b;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f44885a.equals(((c) obj).f44885a);
    }

    public int hashCode() {
        return this.f44885a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f44885a;
    }
}
