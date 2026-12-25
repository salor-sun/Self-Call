package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import M1.K1;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1834j implements InterfaceC1847p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p046d2.g f25024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f25027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f25028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f25029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f25030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f25031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f25032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap f25033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f25034k;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.j$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25036b;

        private b() {
        }
    }

    public C1834j() {
        this(new p046d2.g(true, 65536), 50000, 50000, 1000, 2000, -1, false, 0, false);
    }

    private static void k(int i10, int i11, String str, String str2) {
        AbstractC0879a.b(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int n(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
                return 131072;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 26214400;
            case 5:
            case 6:
                return 131072;
            default:
                throw new IllegalArgumentException();
        }
    }

    private void o(K1 k10) {
        if (this.f25033j.remove(k10) != null) {
            q();
        }
    }

    private void p(K1 k10) {
        b bVar = (b) AbstractC0879a.e((b) this.f25033j.get(k10));
        int i10 = this.f25029f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        bVar.f25036b = i10;
        bVar.f25035a = false;
    }

    private void q() {
        if (this.f25033j.isEmpty()) {
            this.f25024a.g();
        } else {
            this.f25024a.h(m());
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public boolean a(InterfaceC1847p0.a aVar) {
        long jQ0 = G1.Y.q0(aVar.f25179e, aVar.f25180f);
        long jMin = aVar.f25182h ? this.f25028e : this.f25027d;
        long j10 = aVar.f25183i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jQ0 >= jMin) {
            return true;
        }
        return !this.f25030g && this.f25024a.f() >= m();
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public boolean b(K1 k10) {
        return this.f25032i;
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public long c(K1 k10) {
        return this.f25031h;
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public p046d2.b d() {
        return this.f25024a;
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public boolean e(InterfaceC1847p0.a aVar) {
        b bVar = (b) AbstractC0879a.e((b) this.f25033j.get(aVar.f25175a));
        boolean z10 = true;
        boolean z11 = this.f25024a.f() >= m();
        long jMin = this.f25025b;
        float f10 = aVar.f25180f;
        if (f10 > 1.0f) {
            jMin = Math.min(G1.Y.k0(jMin, f10), this.f25026c);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f25179e;
        if (j10 < jMax) {
            if (!this.f25030g && z11) {
                z10 = false;
            }
            bVar.f25035a = z10;
            if (!z10 && j10 < 500000) {
                AbstractC0899v.i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f25026c || z11) {
            bVar.f25035a = false;
        }
        return bVar.f25035a;
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public void f(K1 k10) {
        o(k10);
        if (this.f25033j.isEmpty()) {
            this.f25034k = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public boolean g(D1.V v10, Z1.D.b bVar, long j10) {
        Iterator it = this.f25033j.values().iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f25035a) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public void h(InterfaceC1847p0.a aVar, Z1.n0 n0Var, p031c2.A[] aArr) {
        b bVar = (b) AbstractC0879a.e((b) this.f25033j.get(aVar.f25175a));
        int iL = this.f25029f;
        if (iL == -1) {
            iL = l(aArr);
        }
        bVar.f25036b = iL;
        q();
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public void i(K1 k10) {
        o(k10);
    }

    @Override // androidx.media3.exoplayer.InterfaceC1847p0
    public void j(K1 k10) {
        long id = Thread.currentThread().getId();
        long j10 = this.f25034k;
        AbstractC0879a.h(j10 == -1 || j10 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f25034k = id;
        if (!this.f25033j.containsKey(k10)) {
            this.f25033j.put(k10, new b());
        }
        p(k10);
    }

    protected int l(p031c2.A[] aArr) {
        int iN = 0;
        for (p031c2.A a10 : aArr) {
            if (a10 != null) {
                iN += n(a10.l().f3039c);
            }
        }
        return Math.max(13107200, iN);
    }

    int m() {
        Iterator it = this.f25033j.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((b) it.next()).f25036b;
        }
        return i10;
    }

    protected C1834j(p046d2.g gVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        k(i12, 0, "bufferForPlaybackMs", "0");
        k(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        k(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        k(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        k(i11, i10, "maxBufferMs", "minBufferMs");
        k(i15, 0, "backBufferDurationMs", "0");
        this.f25024a = gVar;
        this.f25025b = G1.Y.U0(i10);
        this.f25026c = G1.Y.U0(i11);
        this.f25027d = G1.Y.U0(i12);
        this.f25028e = G1.Y.U0(i13);
        this.f25029f = i14;
        this.f25030g = z10;
        this.f25031h = G1.Y.U0(i15);
        this.f25032i = z11;
        this.f25033j = new HashMap();
        this.f25034k = -1L;
    }
}
