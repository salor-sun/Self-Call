package H2;

import E2.d;
import E2.r;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import android.graphics.Bitmap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f6663a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f6664b = new H();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0085a f6665c = new C0085a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f6666d;

    /* JADX INFO: renamed from: H2.a$a, reason: collision with other inner class name */
    private static final class C0085a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H f6667a = new H();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f6668b = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6670d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6671e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6672f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6673g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f6674h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f6675i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(H h10, int i10) {
            int iP;
            if (i10 < 4) {
                return;
            }
            h10.c0(3);
            int i11 = i10 - 4;
            if ((h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                if (i11 < 7 || (iP = h10.P()) < 4) {
                    return;
                }
                this.f6674h = h10.U();
                this.f6675i = h10.U();
                this.f6667a.X(iP - 4);
                i11 = i10 - 11;
            }
            int iG = this.f6667a.g();
            int iJ = this.f6667a.j();
            if (iG >= iJ || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iJ - iG);
            h10.q(this.f6667a.f(), iG, iMin);
            this.f6667a.b0(iG + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(H h10, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f6670d = h10.U();
            this.f6671e = h10.U();
            h10.c0(11);
            this.f6672f = h10.U();
            this.f6673g = h10.U();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(H h10, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            h10.c0(2);
            Arrays.fill(this.f6668b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iM = h10.M();
                int iM2 = h10.M();
                int iM3 = h10.M();
                int iM4 = h10.M();
                double d10 = iM2;
                double d11 = iM3 - 128;
                double d12 = iM4 - 128;
                this.f6668b[iM] = (Y.r((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (h10.M() << 24) | (Y.r((int) ((1.402d * d11) + d10), 0, 255) << 16) | Y.r((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f6669c = true;
        }

        public F1.a d() {
            int iM;
            if (this.f6670d == 0 || this.f6671e == 0 || this.f6674h == 0 || this.f6675i == 0 || this.f6667a.j() == 0 || this.f6667a.g() != this.f6667a.j() || !this.f6669c) {
                return null;
            }
            this.f6667a.b0(0);
            int i10 = this.f6674h * this.f6675i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iM2 = this.f6667a.M();
                if (iM2 != 0) {
                    iM = i11 + 1;
                    iArr[i11] = this.f6668b[iM2];
                } else {
                    int iM3 = this.f6667a.M();
                    if (iM3 != 0) {
                        iM = ((iM3 & 64) == 0 ? iM3 & 63 : ((iM3 & 63) << 8) | this.f6667a.M()) + i11;
                        Arrays.fill(iArr, i11, iM, (iM3 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 ? this.f6668b[0] : this.f6668b[this.f6667a.M()]);
                    }
                }
                i11 = iM;
            }
            return new F1.a.b().f(Bitmap.createBitmap(iArr, this.f6674h, this.f6675i, Bitmap.Config.ARGB_8888)).k(this.f6672f / this.f6670d).l(0).h(this.f6673g / this.f6671e, 0).i(0).n(this.f6674h / this.f6670d).g(this.f6675i / this.f6671e).a();
        }

        public void h() {
            this.f6670d = 0;
            this.f6671e = 0;
            this.f6672f = 0;
            this.f6673g = 0;
            this.f6674h = 0;
            this.f6675i = 0;
            this.f6667a.X(0);
            this.f6669c = false;
        }
    }

    private static F1.a d(H h10, C0085a c0085a) {
        int iJ = h10.j();
        int iM = h10.M();
        int iU = h10.U();
        int iG = h10.g() + iU;
        F1.a aVarD = null;
        if (iG > iJ) {
            h10.b0(iJ);
            return null;
        }
        if (iM != 128) {
            switch (iM) {
                case 20:
                    c0085a.g(h10, iU);
                    break;
                case 21:
                    c0085a.e(h10, iU);
                    break;
                case 22:
                    c0085a.f(h10, iU);
                    break;
            }
        } else {
            aVarD = c0085a.d();
            c0085a.h();
        }
        h10.b0(iG);
        return aVarD;
    }

    @Override // E2.r
    public int b() {
        return 2;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        this.f6663a.Z(bArr, i11 + i10);
        this.f6663a.b0(i10);
        if (this.f6666d == null) {
            this.f6666d = new Inflater();
        }
        if (Y.R0(this.f6663a, this.f6664b, this.f6666d)) {
            this.f6663a.Z(this.f6664b.f(), this.f6664b.j());
        }
        this.f6665c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f6663a.a() >= 3) {
            F1.a aVarD = d(this.f6663a, this.f6665c);
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        interfaceC0891m.accept(new d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
