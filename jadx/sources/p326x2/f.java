package p326x2;

import G1.H;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p326x2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45140a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f45142b;

        private b(int i10, long j10) {
            this.f45141a = i10;
            this.f45142b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f45143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f45144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f45145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f45146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f45147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f45148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f45149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f45150h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f45151i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f45152j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f45153k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f45143a = j10;
            this.f45144b = z10;
            this.f45145c = z11;
            this.f45146d = z12;
            this.f45148f = Collections.unmodifiableList(list);
            this.f45147e = j11;
            this.f45149g = z13;
            this.f45150h = j12;
            this.f45151i = i10;
            this.f45152j = i11;
            this.f45153k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(H h10) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iM;
            boolean z13;
            long jO;
            long jO2 = h10.O();
            boolean z14 = true;
            if ((h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iM = 0;
            } else {
                int iM2 = h10.M();
                boolean z15 = (iM2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
                boolean z16 = (iM2 & 64) != 0 ? z14 : false;
                boolean z17 = (iM2 & 32) != 0 ? z14 : false;
                long jO3 = z16 ? h10.O() : -9223372036854775807L;
                if (!z16) {
                    int iM3 = h10.M();
                    ArrayList arrayList3 = new ArrayList(iM3);
                    int i12 = 0;
                    while (i12 < iM3) {
                        arrayList3.add(new b(h10.M(), h10.O()));
                        i12++;
                        iM3 = iM3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jM = h10.M();
                    boolean z18 = (128 & jM) != 0;
                    jO = ((((jM & 1) << 32) | h10.O()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    jO = -9223372036854775807L;
                }
                int iU = h10.U();
                int iM4 = h10.M();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iM = h10.M();
                long j12 = jO3;
                i10 = iU;
                i11 = iM4;
                long j13 = jO;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new c(jO2, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iM);
        }
    }

    private f(List list) {
        this.f45140a = Collections.unmodifiableList(list);
    }

    static f d(H h10) {
        int iM = h10.M();
        ArrayList arrayList = new ArrayList(iM);
        for (int i10 = 0; i10 < iM; i10++) {
            arrayList.add(c.b(h10));
        }
        return new f(arrayList);
    }
}
