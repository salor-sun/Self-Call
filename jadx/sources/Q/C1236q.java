package Q;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Q.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1236q implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f13244u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final C1236q f13245v = new C1236q(0, 0, 0, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f13246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f13247r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f13248s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long[] f13249t;

    /* JADX INFO: renamed from: Q.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1236q a() {
            return C1236q.f13245v;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Q.q$b */
    static final class b extends Sa.k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f13250s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f13251t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f13252u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f13253v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f13254w;

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = C1236q.this.new b(eVar);
            bVar.f13254w = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Q.C1236q.b.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, Qa.e eVar) {
            return ((b) m(kVar, eVar)).t(Ma.D.f10906a);
        }
    }

    private C1236q(long j10, long j11, long j12, long[] jArr) {
        this.f13246q = j10;
        this.f13247r = j11;
        this.f13248s = j12;
        this.f13249t = jArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return p294uc.l.b(new b(null)).iterator();
    }

    public final C1236q q(C1236q c1236q) {
        C1236q c1236qR;
        C1236q c1236q2 = f13245v;
        if (c1236q == c1236q2) {
            return this;
        }
        if (this == c1236q2) {
            return c1236q2;
        }
        long j10 = c1236q.f13248s;
        long j11 = this.f13248s;
        if (j10 == j11) {
            long[] jArr = c1236q.f13249t;
            long[] jArr2 = this.f13249t;
            if (jArr == jArr2) {
                return new C1236q((~c1236q.f13246q) & this.f13246q, (~c1236q.f13247r) & this.f13247r, j11, jArr2);
            }
        }
        long[] jArr3 = c1236q.f13249t;
        if (jArr3 != null) {
            c1236qR = this;
            for (long j12 : jArr3) {
                c1236qR = c1236qR.r(j12);
            }
        } else {
            c1236qR = this;
        }
        if (c1236q.f13247r != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((c1236q.f13247r & (1 << i10)) != 0) {
                    c1236qR = c1236qR.r(c1236q.f13248s + ((long) i10));
                }
            }
        }
        if (c1236q.f13246q != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((c1236q.f13246q & (1 << i11)) != 0) {
                    c1236qR = c1236qR.r(c1236q.f13248s + ((long) i11) + ((long) 64));
                }
            }
        }
        return c1236qR;
    }

    public final C1236q r(long j10) {
        long[] jArr;
        int iA;
        long j11 = j10 - this.f13248s;
        long j12 = 0;
        if (p026bb.n.i(j11, j12) >= 0 && p026bb.n.i(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f13247r;
            if ((j14 & j13) != 0) {
                return new C1236q(this.f13246q, j14 & (~j13), this.f13248s, this.f13249t);
            }
        } else if (p026bb.n.i(j11, 64) >= 0 && p026bb.n.i(j11, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f13246q;
            if ((j16 & j15) != 0) {
                return new C1236q(j16 & (~j15), this.f13247r, this.f13248s, this.f13249t);
            }
        } else if (p026bb.n.i(j11, j12) < 0 && (jArr = this.f13249t) != null && (iA = r.a(jArr, j10)) >= 0) {
            return new C1236q(this.f13246q, this.f13247r, this.f13248s, r.e(jArr, iA));
        }
        return this;
    }

    public final boolean s(long j10) {
        long[] jArr;
        long j11 = j10 - this.f13248s;
        long j12 = 0;
        if (p026bb.n.i(j11, j12) >= 0 && p026bb.n.i(j11, 64) < 0) {
            return ((1 << ((int) j11)) & this.f13247r) != 0;
        }
        if (p026bb.n.i(j11, 64) < 0 || p026bb.n.i(j11, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) >= 0) {
            return p026bb.n.i(j11, j12) <= 0 && (jArr = this.f13249t) != null && r.a(jArr, j10) >= 0;
        }
        return ((1 << (((int) j11) - 64)) & this.f13246q) != 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        sb2.append(AbstractC1222c.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb2.append(']');
        return sb2.toString();
    }

    public final long x(long j10) {
        long[] jArr = this.f13249t;
        if (jArr != null) {
            return jArr[0];
        }
        long j11 = this.f13247r;
        if (j11 != 0) {
            return this.f13248s + ((long) Long.numberOfTrailingZeros(j11));
        }
        long j12 = this.f13246q;
        return j12 != 0 ? this.f13248s + ((long) 64) + ((long) Long.numberOfTrailingZeros(j12)) : j10;
    }

    public final C1236q y(C1236q c1236q) {
        C1236q c1236qZ;
        C1236q c1236q2 = f13245v;
        if (c1236q == c1236q2) {
            return this;
        }
        if (this == c1236q2) {
            return c1236q;
        }
        long j10 = c1236q.f13248s;
        long j11 = this.f13248s;
        if (j10 == j11) {
            long[] jArr = c1236q.f13249t;
            long[] jArr2 = this.f13249t;
            if (jArr == jArr2) {
                return new C1236q(c1236q.f13246q | this.f13246q, c1236q.f13247r | this.f13247r, j11, jArr2);
            }
        }
        int i10 = 0;
        if (this.f13249t == null) {
            long[] jArr3 = this.f13249t;
            if (jArr3 != null) {
                for (long j12 : jArr3) {
                    c1236q = c1236q.z(j12);
                }
            }
            if (this.f13247r != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.f13247r & (1 << i11)) != 0) {
                        c1236q = c1236q.z(this.f13248s + ((long) i11));
                    }
                }
            }
            if (this.f13246q != 0) {
                while (i10 < 64) {
                    if ((this.f13246q & (1 << i10)) != 0) {
                        c1236q = c1236q.z(this.f13248s + ((long) i10) + ((long) 64));
                    }
                    i10++;
                }
            }
            return c1236q;
        }
        long[] jArr4 = c1236q.f13249t;
        if (jArr4 != null) {
            c1236qZ = this;
            for (long j13 : jArr4) {
                c1236qZ = c1236qZ.z(j13);
            }
        } else {
            c1236qZ = this;
        }
        if (c1236q.f13247r != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((c1236q.f13247r & (1 << i12)) != 0) {
                    c1236qZ = c1236qZ.z(c1236q.f13248s + ((long) i12));
                }
            }
        }
        if (c1236q.f13246q != 0) {
            while (i10 < 64) {
                if ((c1236q.f13246q & (1 << i10)) != 0) {
                    c1236qZ = c1236qZ.z(c1236q.f13248s + ((long) i10) + ((long) 64));
                }
                i10++;
            }
        }
        return c1236qZ;
    }

    public final C1236q z(long j10) {
        long j11;
        long j12;
        long[] jArrB;
        long j13 = j10 - this.f13248s;
        long j14 = 0;
        if (p026bb.n.i(j13, j14) < 0 || p026bb.n.i(j13, 64) >= 0) {
            long j15 = 64;
            if (p026bb.n.i(j13, j15) < 0 || p026bb.n.i(j13, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) >= 0) {
                long j16 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                if (p026bb.n.i(j13, j16) < 0) {
                    long[] jArr = this.f13249t;
                    if (jArr == null) {
                        return new C1236q(this.f13246q, this.f13247r, this.f13248s, new long[]{j10});
                    }
                    int iA = r.a(jArr, j10);
                    if (iA < 0) {
                        return new C1236q(this.f13246q, this.f13247r, this.f13248s, r.d(jArr, -(iA + 1), j10));
                    }
                } else if (!s(j10)) {
                    long j17 = this.f13246q;
                    long j18 = this.f13247r;
                    long j19 = this.f13248s;
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j15) * j15;
                    if (p026bb.n.i(j21, j14) < 0) {
                        j21 = (Long.MAX_VALUE - j16) + j20;
                    }
                    C1235p c1235p = null;
                    long j22 = j17;
                    while (true) {
                        if (p026bb.n.i(j19, j21) >= 0) {
                            j11 = j18;
                            j12 = j19;
                            break;
                        }
                        if (j18 != 0) {
                            if (c1235p == null) {
                                c1235p = new C1235p(this.f13249t);
                            }
                            int i10 = 0;
                            while (i10 < 64) {
                                long j23 = j18;
                                if ((j18 & (1 << i10)) != 0) {
                                    c1235p.a(((long) i10) + j19);
                                }
                                i10++;
                                j18 = j23;
                            }
                        }
                        if (j22 == 0) {
                            j12 = j21;
                            j11 = 0;
                            break;
                        }
                        j19 += j15;
                        j18 = j22;
                        j22 = 0;
                    }
                    if (c1235p == null || (jArrB = c1235p.b()) == null) {
                        jArrB = this.f13249t;
                    }
                    return new C1236q(j22, j11, j12, jArrB).z(j10);
                }
            } else {
                long j24 = 1 << (((int) j13) - 64);
                long j25 = this.f13246q;
                if ((j25 & j24) == 0) {
                    return new C1236q(j25 | j24, this.f13247r, this.f13248s, this.f13249t);
                }
            }
        } else {
            long j26 = 1 << ((int) j13);
            long j27 = this.f13247r;
            if ((j27 & j26) == 0) {
                return new C1236q(this.f13246q, j27 | j26, this.f13248s, this.f13249t);
            }
        }
        return this;
    }
}
