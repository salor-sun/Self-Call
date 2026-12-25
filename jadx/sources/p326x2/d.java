package p326x2;

import G1.H;
import G1.M;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p326x2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f45125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f45129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f45130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f45131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f45133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f45134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f45135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f45136m;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f45138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f45139c;

        private b(int i10, long j10, long j11) {
            this.f45137a = i10;
            this.f45138b = j10;
            this.f45139c = j11;
        }
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f45124a = j10;
        this.f45125b = z10;
        this.f45126c = z11;
        this.f45127d = z12;
        this.f45128e = z13;
        this.f45129f = j11;
        this.f45130g = j12;
        this.f45131h = Collections.unmodifiableList(list);
        this.f45132i = z14;
        this.f45133j = j13;
        this.f45134k = i10;
        this.f45135l = i11;
        this.f45136m = i12;
    }

    static d d(H h10, long j10, M m10) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iM;
        int iM2;
        boolean z14;
        long jO = h10.O();
        boolean z15 = (h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jO2 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iM = 0;
            iM2 = 0;
        } else {
            int iM3 = h10.M();
            boolean z16 = (iM3 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            boolean z17 = (iM3 & 64) != 0;
            boolean z18 = (iM3 & 32) != 0;
            boolean z19 = (iM3 & 16) != 0;
            long jE = (!z17 || z19) ? -9223372036854775807L : g.e(h10, j10);
            if (!z17) {
                int iM4 = h10.M();
                ArrayList arrayList = new ArrayList(iM4);
                int i11 = 0;
                while (i11 < iM4) {
                    int iM5 = h10.M();
                    long jE2 = !z19 ? g.e(h10, j10) : -9223372036854775807L;
                    arrayList.add(new b(iM5, jE2, m10.b(jE2)));
                    i11++;
                    iM4 = iM4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jM = h10.M();
                boolean z20 = (128 & jM) != 0;
                jO2 = ((((jM & 1) << 32) | h10.O()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iU = h10.U();
            long j12 = jE;
            j11 = jO2;
            jO2 = j12;
            iM = h10.M();
            iM2 = h10.M();
            i10 = iU;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new d(jO, z15, z10, z11, z12, jO2, m10.b(jO2), list, z13, j11, i10, iM, iM2);
    }

    @Override // p326x2.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f45129f + ", programSplicePlaybackPositionUs= " + this.f45130g + " }";
    }
}
