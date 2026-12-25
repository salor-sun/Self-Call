package F4;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: renamed from: F4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0801f extends AbstractC0796a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f5424A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f5425B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f5426C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f5427D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    long f5428E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int[] f5429F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int[] f5430G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f5431H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean[] f5432I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f5433J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private V4.m f5434K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f5435L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f5436M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f5437N;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Drawable[] f5438y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f5439z;

    public C0801f(Drawable[] drawableArr, boolean z10, int i10) {
        super(drawableArr);
        this.f5437N = true;
        p132j4.k.j(drawableArr.length >= 1, "At least one layer required!");
        this.f5438y = drawableArr;
        this.f5429F = new int[drawableArr.length];
        this.f5430G = new int[drawableArr.length];
        this.f5431H = 255;
        this.f5432I = new boolean[drawableArr.length];
        this.f5433J = 0;
        this.f5439z = z10;
        this.f5424A = z10 ? 255 : 0;
        this.f5425B = i10;
        t();
    }

    private void i(Canvas canvas, Drawable drawable, int i10) {
        if (drawable == null || i10 <= 0) {
            return;
        }
        this.f5433J++;
        if (this.f5437N) {
            drawable.mutate();
        }
        drawable.setAlpha(i10);
        this.f5433J--;
        drawable.draw(canvas);
    }

    private void q() {
        if (this.f5435L) {
            this.f5435L = false;
            V4.m mVar = this.f5434K;
            if (mVar != null) {
                mVar.c();
            }
        }
    }

    private void r() {
        int i10;
        if (!this.f5435L && (i10 = this.f5425B) >= 0) {
            boolean[] zArr = this.f5432I;
            if (i10 < zArr.length && zArr[i10]) {
                this.f5435L = true;
                V4.m mVar = this.f5434K;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    private void s() {
        if (this.f5436M && this.f5426C == 2 && this.f5432I[this.f5425B]) {
            V4.m mVar = this.f5434K;
            if (mVar != null) {
                mVar.b();
            }
            this.f5436M = false;
        }
    }

    private void t() {
        this.f5426C = 2;
        Arrays.fill(this.f5429F, this.f5424A);
        this.f5429F[0] = 255;
        Arrays.fill(this.f5430G, this.f5424A);
        this.f5430G[0] = 255;
        Arrays.fill(this.f5432I, this.f5439z);
        this.f5432I[0] = true;
    }

    private boolean v(float f10) {
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f5438y.length; i10++) {
            boolean z11 = this.f5432I[i10];
            int i11 = z11 ? 1 : -1;
            int[] iArr = this.f5430G;
            int i12 = (int) (this.f5429F[i10] + (i11 * 255 * f10));
            iArr[i10] = i12;
            if (i12 < 0) {
                iArr[i10] = 0;
            }
            if (iArr[i10] > 255) {
                iArr[i10] = 255;
            }
            if (z11 && iArr[i10] < 255) {
                z10 = false;
            }
            if (!z11 && iArr[i10] > 0) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[EDGE_INSN: B:33:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zV;
        Drawable[] drawableArr;
        int i10 = this.f5426C;
        int i11 = 0;
        boolean z10 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                p132j4.k.i(this.f5427D > 0);
                zV = v((p() - this.f5428E) / this.f5427D);
                this.f5426C = zV ? 2 : 1;
            }
            while (true) {
                drawableArr = this.f5438y;
                if (i11 < drawableArr.length) {
                    break;
                }
                i(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f5430G[i11] * this.f5431H)) / 255.0d));
                i11++;
            }
            if (z10) {
                invalidateSelf();
            } else {
                q();
                s();
            }
        }
        System.arraycopy(this.f5430G, 0, this.f5429F, 0, this.f5438y.length);
        this.f5428E = p();
        zV = v(this.f5427D == 0 ? 1.0f : 0.0f);
        r();
        this.f5426C = zV ? 2 : 1;
        z10 = zV;
        while (true) {
            drawableArr = this.f5438y;
            if (i11 < drawableArr.length) {
                break;
                break;
            } else {
                i(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f5430G[i11] * this.f5431H)) / 255.0d));
                i11++;
            }
        }
        if (z10) {
            invalidateSelf();
        } else {
            q();
            s();
        }
    }

    public void g() {
        this.f5433J++;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5431H;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f5433J == 0) {
            super.invalidateSelf();
        }
    }

    public void j() {
        this.f5433J--;
        invalidateSelf();
    }

    public void k() {
        this.f5426C = 0;
        Arrays.fill(this.f5432I, true);
        invalidateSelf();
    }

    public void l(int i10) {
        this.f5426C = 0;
        this.f5432I[i10] = true;
        invalidateSelf();
    }

    public void m(int i10) {
        this.f5426C = 0;
        this.f5432I[i10] = false;
        invalidateSelf();
    }

    public void n() {
        this.f5426C = 2;
        for (int i10 = 0; i10 < this.f5438y.length; i10++) {
            this.f5430G[i10] = this.f5432I[i10] ? 255 : 0;
        }
        invalidateSelf();
    }

    protected long p() {
        return SystemClock.uptimeMillis();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f5431H != i10) {
            this.f5431H = i10;
            invalidateSelf();
        }
    }

    public void u(int i10) {
        this.f5427D = i10;
        if (this.f5426C == 1) {
            this.f5426C = 0;
        }
    }
}
