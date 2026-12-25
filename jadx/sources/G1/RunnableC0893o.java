package G1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: renamed from: G1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0893o implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f6184w = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f6185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f6186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private EGLDisplay f6187s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private EGLContext f6188t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private EGLSurface f6189u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SurfaceTexture f6190v;

    /* JADX INFO: renamed from: G1.o$a */
    public interface a {
    }

    public RunnableC0893o(Handler handler) {
        this(handler, null);
    }

    private static EGLConfig a(EGLDisplay eGLDisplay) throws AbstractC0895q.a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f6184w, 0, eGLConfigArr, 0, 1, iArr, 0);
        AbstractC0895q.c(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, Y.J("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    private static EGLContext b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) throws AbstractC0895q.a {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC0895q.c(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    private static EGLSurface c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) throws AbstractC0895q.a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC0895q.c(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        AbstractC0895q.c(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    private static void e(int[] iArr) throws AbstractC0895q.a {
        GLES20.glGenTextures(1, iArr, 0);
        AbstractC0895q.b();
    }

    private static EGLDisplay f() throws AbstractC0895q.a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC0895q.c(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        AbstractC0895q.c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    public SurfaceTexture g() {
        return (SurfaceTexture) AbstractC0879a.e(this.f6190v);
    }

    public void h(int i10) throws AbstractC0895q.a {
        EGLDisplay eGLDisplayF = f();
        this.f6187s = eGLDisplayF;
        EGLConfig eGLConfigA = a(eGLDisplayF);
        EGLContext eGLContextB = b(this.f6187s, eGLConfigA, i10);
        this.f6188t = eGLContextB;
        this.f6189u = c(this.f6187s, eGLConfigA, eGLContextB, i10);
        e(this.f6186r);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6186r[0]);
        this.f6190v = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        this.f6185q.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f6190v;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f6186r, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f6187s;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f6187s;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f6189u;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f6187s, this.f6189u);
            }
            EGLContext eGLContext = this.f6188t;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f6187s, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f6187s;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f6187s);
            }
            this.f6187s = null;
            this.f6188t = null;
            this.f6189u = null;
            this.f6190v = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f6185q.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        d();
        SurfaceTexture surfaceTexture = this.f6190v;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public RunnableC0893o(Handler handler, a aVar) {
        this.f6185q = handler;
        this.f6186r = new int[1];
    }

    private void d() {
    }
}
