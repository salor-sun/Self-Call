package O2;

import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public final class E implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f11856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11857b = new G1.H(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11861f;

    public E(D d10) {
        this.f11856a = d10;
    }

    @Override // O2.L
    public void a(G1.M m10, p102h2.r rVar, L.d dVar) {
        this.f11856a.a(m10, rVar, dVar);
        this.f11861f = true;
    }

    @Override // O2.L
    public void b(G1.H h10, int i10) {
        int iG;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iG = h10.g() + h10.M();
        } else {
            iG = -1;
        }
        if (this.f11861f) {
            if (!z10) {
                return;
            }
            this.f11861f = false;
            h10.b0(iG);
            this.f11859d = 0;
        }
        while (h10.a() > 0) {
            int i11 = this.f11859d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iM = h10.M();
                    h10.b0(h10.g() - 1);
                    if (iM == 255) {
                        this.f11861f = true;
                        return;
                    }
                }
                int iMin = Math.min(h10.a(), 3 - this.f11859d);
                h10.q(this.f11857b.f(), this.f11859d, iMin);
                int i12 = this.f11859d + iMin;
                this.f11859d = i12;
                if (i12 == 3) {
                    this.f11857b.b0(0);
                    this.f11857b.a0(3);
                    this.f11857b.c0(1);
                    int iM2 = this.f11857b.M();
                    int iM3 = this.f11857b.M();
                    this.f11860e = (iM2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
                    this.f11858c = (((iM2 & 15) << 8) | iM3) + 3;
                    int iB = this.f11857b.b();
                    int i13 = this.f11858c;
                    if (iB < i13) {
                        this.f11857b.d(Math.min(4098, Math.max(i13, this.f11857b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(h10.a(), this.f11858c - this.f11859d);
                h10.q(this.f11857b.f(), this.f11859d, iMin2);
                int i14 = this.f11859d + iMin2;
                this.f11859d = i14;
                int i15 = this.f11858c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f11860e) {
                        this.f11857b.a0(i15);
                    } else {
                        if (Y.z(this.f11857b.f(), 0, this.f11858c, -1) != 0) {
                            this.f11861f = true;
                            return;
                        }
                        this.f11857b.a0(this.f11858c - 4);
                    }
                    this.f11857b.b0(0);
                    this.f11856a.b(this.f11857b);
                    this.f11859d = 0;
                }
            }
        }
    }

    @Override // O2.L
    public void c() {
        this.f11861f = true;
    }
}
