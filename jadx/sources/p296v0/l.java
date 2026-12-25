package p296v0;

import Ma.InterfaceC1153e;
import androidx.compose.ui.platform.M0;
import java.util.Iterator;
import java.util.Map;
import p026bb.n;
import p040cb.a;
import p225q.O;
import p225q.P;
import p225q.a0;
import p225q.b0;
import p225q.c0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements C, Iterable, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final O f44444q = a0.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f44445r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private P f44446s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f44447t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f44448u;

    public final boolean B() {
        return this.f44447t;
    }

    public final void C(l lVar) {
        O o10 = lVar.f44444q;
        Object[] objArr = o10.f41701b;
        Object[] objArr2 = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        B b10 = (B) obj;
                        Object objE = this.f44444q.e(b10);
                        n.e(b10, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objD = b10.d(objE, obj2);
                        if (objD != null) {
                            this.f44444q.x(b10, objD);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void E(boolean z10) {
        this.f44448u = z10;
    }

    public final void F(boolean z10) {
        this.f44447t = z10;
    }

    @Override // p296v0.C
    public void a(B b10, Object obj) {
        if ((obj instanceof C3034a) && n(b10)) {
            Object objE = this.f44444q.e(b10);
            n.e(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C3034a c3034a = (C3034a) objE;
            O o10 = this.f44444q;
            C3034a c3034a2 = (C3034a) obj;
            String strB = c3034a2.b();
            if (strB == null) {
                strB = c3034a.b();
            }
            InterfaceC1153e interfaceC1153eA = c3034a2.a();
            if (interfaceC1153eA == null) {
                interfaceC1153eA = c3034a.a();
            }
            o10.x(b10, new C3034a(strB, interfaceC1153eA));
        } else {
            this.f44444q.x(b10, obj);
        }
        if (b10.a() != null) {
            if (this.f44446s == null) {
                this.f44446s = c0.b();
            }
            P p10 = this.f44446s;
            if (p10 != null) {
                p10.h(b10);
            }
        }
    }

    public final void b(l lVar) {
        if (lVar.f44447t) {
            this.f44447t = true;
        }
        if (lVar.f44448u) {
            this.f44448u = true;
        }
        O o10 = lVar.f44444q;
        Object[] objArr = o10.f41701b;
        Object[] objArr2 = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((255 & j10) < 128) {
                        int i14 = (i10 << 3) + i13;
                        Object obj = objArr[i14];
                        Object obj2 = objArr2[i14];
                        B b10 = (B) obj;
                        if (!this.f44444q.b(b10)) {
                            this.f44444q.x(b10, obj2);
                        } else if (obj2 instanceof C3034a) {
                            Object objE = this.f44444q.e(b10);
                            n.e(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            C3034a c3034a = (C3034a) objE;
                            O o11 = this.f44444q;
                            String strB = c3034a.b();
                            if (strB == null) {
                                strB = ((C3034a) obj2).b();
                            }
                            String str = strB;
                            InterfaceC1153e interfaceC1153eA = c3034a.a();
                            if (interfaceC1153eA == null) {
                                interfaceC1153eA = ((C3034a) obj2).a();
                            }
                            o11.x(b10, new C3034a(str, interfaceC1153eA));
                        }
                    }
                    j10 >>= i11;
                    i13++;
                    i11 = i11;
                }
                if (i12 != i11) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return n.c(this.f44444q, lVar.f44444q) && this.f44447t == lVar.f44447t && this.f44448u == lVar.f44448u;
    }

    public int hashCode() {
        return (((this.f44444q.hashCode() * 31) + Boolean.hashCode(this.f44447t)) * 31) + Boolean.hashCode(this.f44448u);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map mapA = this.f44445r;
        if (mapA == null) {
            mapA = this.f44444q.a();
            this.f44445r = mapA;
        }
        return mapA.entrySet().iterator();
    }

    public final boolean n(B b10) {
        return this.f44444q.c(b10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004d A[LOOP:0: B:5:0x000f->B:18:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[SYNTHETIC] */
    public final boolean o() {
        O o10 = this.f44444q;
        Object[] objArr = o10.f41701b;
        Object[] objArr2 = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            if (((B) obj).c()) {
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return false;
    }

    public final l p() {
        l lVar = new l();
        lVar.f44447t = this.f44447t;
        lVar.f44448u = this.f44448u;
        lVar.f44444q.t(this.f44444q);
        return lVar;
    }

    public final Object q(B b10) {
        Object objE = this.f44444q.e(b10);
        if (objE != null) {
            return objE;
        }
        throw new IllegalStateException("Key not present: " + b10 + " - consider getOrElse or getOrNull");
    }

    public final b0 r() {
        return this.f44446s;
    }

    public final Object s(B b10, p012ab.a aVar) {
        Object objE = this.f44444q.e(b10);
        return objE == null ? aVar.invoke() : objE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007b A[DONT_INVERT, PHI: r4
      0x007b: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0042, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x007d A[LOOP:0: B:11:0x0034->B:21:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[EDGE_INSN: B:25:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:11:0x0034->B:21:0x007d], SYNTHETIC] */
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        if (this.f44447t) {
            sb2.append("");
            sb2.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.f44448u) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        O o10 = this.f44444q;
        Object[] objArr = o10.f41701b;
        Object[] objArr2 = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((B) obj).b());
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return M0.a(this, null) + "{ " + ((Object) sb2) + " }";
    }

    public final Object x(B b10, p012ab.a aVar) {
        Object objE = this.f44444q.e(b10);
        return objE == null ? aVar.invoke() : objE;
    }

    public final O y() {
        return this.f44444q;
    }

    public final boolean z() {
        return this.f44448u;
    }
}
