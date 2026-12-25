package S1;

import D1.C0734p;
import G1.AbstractC0879a;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;
import p023b8.AbstractC1940x;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f15698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f15699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f15701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f15702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f15704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f15705n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f15706o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f15707p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0734p f15708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f15709r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f15710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map f15711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f15712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final h f15713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AbstractC1937u f15714w;

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f15720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f15721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f15722d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f15723e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f15724f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f15725g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f15726h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f15727i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f15728j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f15729k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final AbstractC1937u f15730l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AbstractC1937u f15731m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final AbstractC1937u f15732n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f15733o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final String f15734p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f15735q;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f15736a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Uri f15738c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Uri f15739d;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f15745j;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private Boolean f15750o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private String f15751p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private String f15752q;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Map f15737b = new HashMap();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private long f15740e = -9223372036854775807L;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private long f15741f = -9223372036854775807L;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private long f15742g = -9223372036854775807L;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private long f15743h = -9223372036854775807L;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List f15744i = new ArrayList();

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private long f15746k = -9223372036854775807L;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private long f15747l = -9223372036854775807L;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private List f15748m = new ArrayList();

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private List f15749n = new ArrayList();

            public a(String str) {
                this.f15736a = str;
            }

            public c a() {
                Uri uri = this.f15739d;
                if ((uri != null || this.f15738c == null) && (uri == null || this.f15738c != null)) {
                    return null;
                }
                long j10 = this.f15740e;
                if (j10 == -9223372036854775807L) {
                    return null;
                }
                String str = this.f15736a;
                Uri uri2 = this.f15738c;
                long j11 = this.f15741f;
                long j12 = this.f15742g;
                long j13 = this.f15743h;
                List list = this.f15744i;
                boolean z10 = this.f15745j;
                long j14 = this.f15746k;
                long j15 = this.f15747l;
                List list2 = this.f15748m;
                List list3 = this.f15749n;
                ArrayList arrayList = new ArrayList(this.f15737b.values());
                Boolean bool = this.f15750o;
                boolean z11 = bool == null || bool.booleanValue();
                String str2 = this.f15751p;
                if (str2 == null) {
                    str2 = "POINT";
                }
                String str3 = str2;
                String str4 = this.f15752q;
                if (str4 == null) {
                    str4 = "HIGHLIGHT";
                }
                return new c(str, uri2, uri, j10, j11, j12, j13, list, z10, j14, j15, list2, list3, arrayList, z11, str3, str4);
            }

            public a b(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.f15739d;
                if (uri2 != null) {
                    AbstractC0879a.b(uri2.equals(uri), "Can't change assetListUri from " + this.f15739d + " to " + uri);
                }
                this.f15739d = uri;
                return this;
            }

            public a c(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.f15738c;
                if (uri2 != null) {
                    AbstractC0879a.b(uri2.equals(uri), "Can't change assetUri from " + this.f15738c + " to " + uri);
                }
                this.f15738c = uri;
                return this;
            }

            public a d(List list) {
                if (!list.isEmpty()) {
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        b bVar = (b) list.get(i10);
                        String str = bVar.f15715a;
                        b bVar2 = (b) this.f15737b.get(str);
                        if (bVar2 != null) {
                            AbstractC0879a.b(bVar2.equals(bVar), "Can't change " + str + " from " + bVar2.f15718d + " " + bVar2.f15717c + " to " + bVar.f15718d + " " + bVar.f15717c);
                        }
                        this.f15737b.put(str, bVar);
                    }
                }
                return this;
            }

            public a e(Boolean bool) {
                if (bool == null) {
                    return this;
                }
                Boolean bool2 = this.f15750o;
                if (bool2 != null) {
                    AbstractC0879a.b(bool2.equals(bool), "Can't change contentMayVary from " + this.f15750o + " to " + bool);
                }
                this.f15750o = bool;
                return this;
            }

            public a f(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f15744i.isEmpty()) {
                    AbstractC0879a.b(this.f15744i.equals(list), "Can't change cue from " + S1.h.a(", ", this.f15744i) + " to " + S1.h.a(", ", list));
                }
                this.f15744i = list;
                return this;
            }

            public a g(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15742g;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change durationUs from " + this.f15742g + " to " + j10);
                }
                this.f15742g = j10;
                return this;
            }

            public a h(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15741f;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change endDateUnixUs from " + this.f15741f + " to " + j10);
                }
                this.f15741f = j10;
                return this;
            }

            public a i(boolean z10) {
                if (!z10) {
                    return this;
                }
                this.f15745j = true;
                return this;
            }

            public a j(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15743h;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change plannedDurationUs from " + this.f15743h + " to " + j10);
                }
                this.f15743h = j10;
                return this;
            }

            public a k(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15747l;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change playoutLimitUs from " + this.f15747l + " to " + j10);
                }
                this.f15747l = j10;
                return this;
            }

            public a l(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f15749n.isEmpty()) {
                    AbstractC0879a.b(this.f15749n.equals(list), "Can't change restrictions from " + S1.h.a(", ", this.f15749n) + " to " + S1.h.a(", ", list));
                }
                this.f15749n = list;
                return this;
            }

            public a m(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15746k;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change resumeOffsetUs from " + this.f15746k + " to " + j10);
                }
                this.f15746k = j10;
                return this;
            }

            public a n(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f15748m.isEmpty()) {
                    AbstractC0879a.b(this.f15748m.equals(list), "Can't change snapTypes from " + S1.h.a(", ", this.f15748m) + " to " + S1.h.a(", ", list));
                }
                this.f15748m = list;
                return this;
            }

            public a o(long j10) {
                if (j10 == -9223372036854775807L) {
                    return this;
                }
                long j11 = this.f15740e;
                if (j11 != -9223372036854775807L) {
                    AbstractC0879a.b(j11 == j10, "Can't change startDateUnixUs from " + this.f15740e + " to " + j10);
                }
                this.f15740e = j10;
                return this;
            }

            public a p(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.f15751p;
                if (str2 != null) {
                    AbstractC0879a.b(str2.equals(str), "Can't change timelineOccupies from " + this.f15751p + " to " + str);
                }
                this.f15751p = str;
                return this;
            }

            public a q(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.f15752q;
                if (str2 != null) {
                    AbstractC0879a.b(str2.equals(str), "Can't change timelineStyle from " + this.f15752q + " to " + str);
                }
                this.f15752q = str;
                return this;
            }
        }

        public c(String str, Uri uri, Uri uri2, long j10, long j11, long j12, long j13, List list, boolean z10, long j14, long j15, List list2, List list3, List list4, boolean z11, String str2, String str3) {
            AbstractC0879a.a((uri == null || uri2 == null) && !(uri == null && uri2 == null));
            this.f15719a = str;
            this.f15720b = uri;
            this.f15721c = uri2;
            this.f15722d = j10;
            this.f15723e = j11;
            this.f15724f = j12;
            this.f15725g = j13;
            this.f15726h = list;
            this.f15727i = z10;
            this.f15728j = j14;
            this.f15729k = j15;
            this.f15730l = AbstractC1937u.z(list2);
            this.f15731m = AbstractC1937u.z(list3);
            this.f15732n = AbstractC1937u.N(new Comparator() { // from class: S1.g
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((f.b) obj).f15715a.compareTo(((f.b) obj2).f15715a);
                }
            }, list4);
            this.f15733o = z11;
            this.f15734p = str2;
            this.f15735q = str3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f15722d == cVar.f15722d && this.f15723e == cVar.f15723e && this.f15724f == cVar.f15724f && this.f15725g == cVar.f15725g && this.f15727i == cVar.f15727i && this.f15728j == cVar.f15728j && this.f15729k == cVar.f15729k && this.f15733o == cVar.f15733o && Objects.equals(this.f15719a, cVar.f15719a) && Objects.equals(this.f15720b, cVar.f15720b) && Objects.equals(this.f15721c, cVar.f15721c) && Objects.equals(this.f15726h, cVar.f15726h) && Objects.equals(this.f15730l, cVar.f15730l) && Objects.equals(this.f15731m, cVar.f15731m) && Objects.equals(this.f15732n, cVar.f15732n) && Objects.equals(this.f15734p, cVar.f15734p) && Objects.equals(this.f15735q, cVar.f15735q);
        }

        public int hashCode() {
            return Objects.hash(this.f15719a, this.f15720b, this.f15721c, Long.valueOf(this.f15722d), Long.valueOf(this.f15723e), Long.valueOf(this.f15724f), Long.valueOf(this.f15725g), this.f15726h, Boolean.valueOf(this.f15727i), Long.valueOf(this.f15728j), Long.valueOf(this.f15729k), this.f15730l, this.f15731m, this.f15732n, Boolean.valueOf(this.f15733o), this.f15734p, this.f15735q);
        }
    }

    public static final class d extends g {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public final boolean f15753B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final boolean f15754C;

        public d(String str, C0220f c0220f, long j10, int i10, long j11, C0734p c0734p, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, c0220f, j10, i10, j11, c0734p, str2, str3, j12, j13, z10);
            this.f15753B = z11;
            this.f15754C = z12;
        }

        public d f(long j10, int i10) {
            return new d(this.f15761q, this.f15762r, this.f15763s, i10, j10, this.f15766v, this.f15767w, this.f15768x, this.f15769y, this.f15770z, this.f15760A, this.f15753B, this.f15754C);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15757c;

        public e(Uri uri, long j10, int i10) {
            this.f15755a = uri;
            this.f15756b = j10;
            this.f15757c = i10;
        }
    }

    public static class g implements Comparable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public final boolean f15760A;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f15761q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final C0220f f15762r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final long f15763s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f15764t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final long f15765u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final C0734p f15766v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final String f15767w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final String f15768x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final long f15769y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final long f15770z;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l10) {
            if (this.f15765u > l10.longValue()) {
                return 1;
            }
            return this.f15765u < l10.longValue() ? -1 : 0;
        }

        private g(String str, C0220f c0220f, long j10, int i10, long j11, C0734p c0734p, String str2, String str3, long j12, long j13, boolean z10) {
            this.f15761q = str;
            this.f15762r = c0220f;
            this.f15763s = j10;
            this.f15764t = i10;
            this.f15765u = j11;
            this.f15766v = c0734p;
            this.f15767w = str2;
            this.f15768x = str3;
            this.f15769y = j12;
            this.f15770z = j13;
            this.f15760A = z10;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f15771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f15774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f15775e;

        public h(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f15771a = j10;
            this.f15772b = z10;
            this.f15773c = j11;
            this.f15774d = j12;
            this.f15775e = z11;
        }
    }

    public f(int i10, String str, List list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, C0734p c0734p, List list2, List list3, h hVar, Map map, List list4) {
        super(str, list, z12);
        this.f15695d = i10;
        this.f15699h = j11;
        this.f15698g = z10;
        this.f15700i = z11;
        this.f15701j = i11;
        this.f15702k = j12;
        this.f15703l = i12;
        this.f15704m = j13;
        this.f15705n = j14;
        this.f15706o = z13;
        this.f15707p = z14;
        this.f15708q = c0734p;
        this.f15709r = AbstractC1937u.z(list2);
        this.f15710s = AbstractC1937u.z(list3);
        this.f15711t = AbstractC1938v.c(map);
        this.f15714w = AbstractC1937u.z(list4);
        if (!list3.isEmpty()) {
            d dVar = (d) AbstractC1940x.d(list3);
            this.f15712u = dVar.f15765u + dVar.f15763s;
        } else if (list2.isEmpty()) {
            this.f15712u = 0L;
        } else {
            C0220f c0220f = (C0220f) AbstractC1940x.d(list2);
            this.f15712u = c0220f.f15765u + c0220f.f15763s;
        }
        this.f15696e = j10 != -9223372036854775807L ? j10 >= 0 ? Math.min(this.f15712u, j10) : Math.max(0L, this.f15712u + j10) : -9223372036854775807L;
        this.f15697f = j10 >= 0;
        this.f15713v = hVar;
    }

    public f c(long j10, int i10) {
        return new f(this.f15695d, this.f15797a, this.f15798b, this.f15696e, this.f15698g, j10, true, i10, this.f15702k, this.f15703l, this.f15704m, this.f15705n, this.f15799c, this.f15706o, this.f15707p, this.f15708q, this.f15709r, this.f15710s, this.f15713v, this.f15711t, this.f15714w);
    }

    public f d() {
        return this.f15706o ? this : new f(this.f15695d, this.f15797a, this.f15798b, this.f15696e, this.f15698g, this.f15699h, this.f15700i, this.f15701j, this.f15702k, this.f15703l, this.f15704m, this.f15705n, this.f15799c, true, this.f15707p, this.f15708q, this.f15709r, this.f15710s, this.f15713v, this.f15711t, this.f15714w);
    }

    public long e() {
        return this.f15699h + this.f15712u;
    }

    public boolean f(f fVar) {
        if (fVar != null) {
            long j10 = this.f15702k;
            long j11 = fVar.f15702k;
            if (j10 <= j11) {
                if (j10 < j11) {
                    return false;
                }
                int size = this.f15709r.size() - fVar.f15709r.size();
                if (size != 0) {
                    return size > 0;
                }
                int size2 = this.f15710s.size();
                int size3 = fVar.f15710s.size();
                if (size2 <= size3 && (size2 != size3 || !this.f15706o || fVar.f15706o)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: S1.f$f, reason: collision with other inner class name */
    public static final class C0220f extends g {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public final String f15758B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final List f15759C;

        public C0220f(String str, long j10, long j11, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, AbstractC1937u.F());
        }

        public C0220f f(long j10, int i10) {
            ArrayList arrayList = new ArrayList();
            long j11 = j10;
            for (int i11 = 0; i11 < this.f15759C.size(); i11++) {
                d dVar = (d) this.f15759C.get(i11);
                arrayList.add(dVar.f(j11, i10));
                j11 += dVar.f15763s;
            }
            return new C0220f(this.f15761q, this.f15762r, this.f15758B, this.f15763s, i10, j10, this.f15766v, this.f15767w, this.f15768x, this.f15769y, this.f15770z, this.f15760A, arrayList);
        }

        public C0220f(String str, C0220f c0220f, String str2, long j10, int i10, long j11, C0734p c0734p, String str3, String str4, long j12, long j13, boolean z10, List list) {
            super(str, c0220f, j10, i10, j11, c0734p, str3, str4, j12, j13, z10);
            this.f15758B = str2;
            this.f15759C = AbstractC1937u.z(list);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f15717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f15718d;

        public b(String str, double d10) {
            this.f15715a = str;
            this.f15716b = 2;
            this.f15717c = d10;
            this.f15718d = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f15716b == bVar.f15716b && Double.compare(this.f15717c, bVar.f15717c) == 0 && Objects.equals(this.f15715a, bVar.f15715a) && Objects.equals(this.f15718d, bVar.f15718d);
        }

        public int hashCode() {
            return Objects.hash(this.f15715a, Integer.valueOf(this.f15716b), Double.valueOf(this.f15717c), this.f15718d);
        }

        public b(String str, String str2, int i10) {
            boolean z10 = true;
            if (i10 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
                z10 = false;
            }
            AbstractC0879a.g(z10);
            this.f15715a = str;
            this.f15716b = i10;
            this.f15718d = str2;
            this.f15717c = 0.0d;
        }
    }

    @Override // W1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(List list) {
        return this;
    }
}
