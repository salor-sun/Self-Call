package Wc;

import Na.AbstractC1183d;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends AbstractC1183d implements RandomAccess {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f18282t = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1576k[] f18283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f18284s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long j10, C1573h c1573h, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((C1576k) list.get(i17)).J() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C1576k c1576k = (C1576k) list.get(i11);
            C1576k c1576k2 = (C1576k) list.get(i12 - 1);
            if (i16 == c1576k.J()) {
                int iIntValue = ((Number) list2.get(i11)).intValue();
                int i18 = i11 + 1;
                C1576k c1576k3 = (C1576k) list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c1576k = c1576k3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c1576k.l(i16) == c1576k2.l(i16)) {
                int iMin = Math.min(c1576k.J(), c1576k2.J());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c1576k.l(i20) == c1576k2.l(i20); i20++) {
                    i19++;
                }
                long jC = j10 + c(c1573h) + ((long) 2) + ((long) i19) + 1;
                c1573h.writeInt(-i19);
                c1573h.writeInt(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c1573h.writeInt(c1576k.l(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((C1576k) list.get(i13)).J()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c1573h.writeInt(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    C1573h c1573h2 = new C1573h();
                    c1573h.writeInt(((int) (c(c1573h2) + jC)) * (-1));
                    a(jC, c1573h2, i21, list, i13, i12, list2);
                    c1573h.K(c1573h2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((C1576k) list.get(i23 - 1)).l(i16) != ((C1576k) list.get(i23)).l(i16)) {
                    i22++;
                }
            }
            long jC2 = j10 + c(c1573h) + ((long) 2) + ((long) (i22 * 2));
            c1573h.writeInt(i22);
            c1573h.writeInt(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bL = ((C1576k) list.get(i24)).l(i16);
                if (i24 == i13 || bL != ((C1576k) list.get(i24 - 1)).l(i16)) {
                    c1573h.writeInt(bL & 255);
                }
            }
            C1573h c1573h3 = new C1573h();
            while (i13 < i12) {
                byte bL2 = ((C1576k) list.get(i13)).l(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bL2 != ((C1576k) list.get(i26)).l(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == ((C1576k) list.get(i13)).J()) {
                    c1573h.writeInt(((Number) list2.get(i13)).intValue());
                    j11 = jC2;
                } else {
                    c1573h.writeInt(((int) (c(c1573h3) + jC2)) * (-1));
                    j11 = jC2;
                    a(j11, c1573h3, i16 + 1, list, i13, i15, list2);
                }
                jC2 = j11;
                i13 = i15;
            }
            c1573h.K(c1573h3);
        }

        static /* synthetic */ void b(a aVar, long j10, C1573h c1573h, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.a(j10, c1573h, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(C1573h c1573h) {
            return c1573h.size() / ((long) 4);
        }

        public final O d(C1576k... c1576kArr) {
            p026bb.n.g(c1576kArr, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (c1576kArr.length == 0) {
                return new O(new C1576k[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listR0 = AbstractC1193n.R0(c1576kArr);
            AbstractC1199u.z(listR0);
            int size = listR0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = c1576kArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(AbstractC1199u.k(listR0, c1576kArr[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C1576k) listR0.get(0)).J() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listR0.size()) {
                C1576k c1576k = (C1576k) listR0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listR0.size()) {
                    C1576k c1576k2 = (C1576k) listR0.get(i15);
                    if (!c1576k2.K(c1576k)) {
                        break;
                    }
                    if (c1576k2.J() == c1576k.J()) {
                        throw new IllegalArgumentException(("duplicate option: " + c1576k2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listR0.remove(i15);
                        arrayList.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C1573h c1573h = new C1573h();
            b(this, 0L, c1573h, 0, listR0, 0, 0, arrayList, 53, null);
            int iC = (int) c(c1573h);
            int[] iArr = new int[iC];
            for (int i16 = 0; i16 < iC; i16++) {
                iArr[i16] = c1573h.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(c1576kArr, c1576kArr.length);
            p026bb.n.f(objArrCopyOf, "copyOf(...)");
            return new O((C1576k[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ O(C1576k[] c1576kArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1576kArr, iArr);
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f18283r.length;
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1576k) {
            return o((C1576k) obj);
        }
        return false;
    }

    @Override // Na.AbstractC1183d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1576k) {
            return s((C1576k) obj);
        }
        return -1;
    }

    @Override // Na.AbstractC1183d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1576k) {
            return x((C1576k) obj);
        }
        return -1;
    }

    public /* bridge */ boolean o(C1576k c1576k) {
        return super.contains(c1576k);
    }

    @Override // Na.AbstractC1183d, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C1576k get(int i10) {
        return this.f18283r[i10];
    }

    public final C1576k[] q() {
        return this.f18283r;
    }

    public final int[] r() {
        return this.f18284s;
    }

    public /* bridge */ int s(C1576k c1576k) {
        return super.indexOf(c1576k);
    }

    public /* bridge */ int x(C1576k c1576k) {
        return super.lastIndexOf(c1576k);
    }

    private O(C1576k[] c1576kArr, int[] iArr) {
        this.f18283r = c1576kArr;
        this.f18284s = iArr;
    }
}
