package p088g2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0895q;
import G1.AbstractC0899v;
import G1.L;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p074f2.s;

/* JADX INFO: loaded from: classes.dex */
final class i implements s, a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private byte[] f35708C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f35717y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SurfaceTexture f35718z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f35709q = new AtomicBoolean();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f35710r = new AtomicBoolean(true);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g f35711s = new g();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c f35712t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L f35713u = new L();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final L f35714v = new L();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float[] f35715w = new float[16];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f35716x = new float[16];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile int f35706A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f35707B = -1;

    private void h(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f35708C;
        int i11 = this.f35707B;
        this.f35708C = bArr;
        if (i10 == -1) {
            i10 = this.f35706A;
        }
        this.f35707B = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f35708C)) {
            return;
        }
        byte[] bArr3 = this.f35708C;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f35707B) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f35707B);
        }
        this.f35714v.a(j10, eVarA);
    }

    @Override // p088g2.a
    public void b(long j10, float[] fArr) {
        this.f35712t.e(j10, fArr);
    }

    public void c(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            AbstractC0895q.b();
        } catch (AbstractC0895q.a e10) {
            AbstractC0899v.e("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f35709q.compareAndSet(true, false)) {
            ((SurfaceTexture) AbstractC0879a.e(this.f35718z)).updateTexImage();
            try {
                AbstractC0895q.b();
            } catch (AbstractC0895q.a e11) {
                AbstractC0899v.e("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f35710r.compareAndSet(true, false)) {
                AbstractC0895q.o(this.f35715w);
            }
            long timestamp = this.f35718z.getTimestamp();
            Long l10 = (Long) this.f35713u.g(timestamp);
            if (l10 != null) {
                this.f35712t.c(this.f35715w, l10.longValue());
            }
            e eVar = (e) this.f35714v.j(timestamp);
            if (eVar != null) {
                this.f35711s.d(eVar);
            }
        }
        Matrix.multiplyMM(this.f35716x, 0, fArr, 0, this.f35715w, 0);
        this.f35711s.a(this.f35717y, this.f35716x, z10);
    }

    public SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            AbstractC0895q.b();
            this.f35711s.b();
            AbstractC0895q.b();
            this.f35717y = AbstractC0895q.f();
        } catch (AbstractC0895q.a e10) {
            AbstractC0899v.e("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f35717y);
        this.f35718z = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: g2.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f35705q.f35709q.set(true);
            }
        });
        return this.f35718z;
    }

    @Override // p074f2.s
    public void e(long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
        this.f35713u.a(j11, Long.valueOf(j10));
        h(c0739v.f3328C, c0739v.f3329D, j11);
    }

    @Override // p088g2.a
    public void f() {
        this.f35713u.c();
        this.f35712t.d();
        this.f35710r.set(true);
    }

    public void g(int i10) {
        this.f35706A = i10;
    }
}
