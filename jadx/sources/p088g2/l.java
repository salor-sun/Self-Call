package p088g2;

import G1.AbstractC0879a;
import G1.AbstractC0895q;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p074f2.s;

/* JADX INFO: loaded from: classes.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f35722A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f35723B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList f35724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final SensorManager f35725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sensor f35726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f35727t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Handler f35728u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final m f35729v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final i f35730w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SurfaceTexture f35731x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Surface f35732y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f35733z;

    final class a implements GLSurfaceView.Renderer, m.a, d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final i f35735q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final float[] f35738t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final float[] f35739u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final float[] f35740v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private float f35741w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private float f35742x;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final float[] f35736r = new float[16];

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final float[] f35737s = new float[16];

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final float[] f35743y = new float[16];

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final float[] f35744z = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f35738t = fArr;
            float[] fArr2 = new float[16];
            this.f35739u = fArr2;
            float[] fArr3 = new float[16];
            this.f35740v = fArr3;
            this.f35735q = iVar;
            AbstractC0895q.o(fArr);
            AbstractC0895q.o(fArr2);
            AbstractC0895q.o(fArr3);
            this.f35742x = 3.1415927f;
        }

        private float c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f35739u, 0, -this.f35741w, (float) Math.cos(this.f35742x), (float) Math.sin(this.f35742x), 0.0f);
        }

        @Override // g2.d.a
        public synchronized void a(float[] fArr, float f10) {
            float[] fArr2 = this.f35738t;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f35742x = -f10;
            d();
        }

        @Override // g2.m.a
        public synchronized void b(PointF pointF) {
            this.f35741w = pointF.y;
            d();
            Matrix.setRotateM(this.f35740v, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f35744z, 0, this.f35738t, 0, this.f35740v, 0);
                Matrix.multiplyMM(this.f35743y, 0, this.f35739u, 0, this.f35744z, 0);
            }
            Matrix.multiplyMM(this.f35737s, 0, this.f35736r, 0, this.f35743y, 0);
            this.f35735q.c(this.f35737s, false);
        }

        @Override // g2.m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f35736r, 0, c(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            l.this.d(this.f35735q.d());
        }
    }

    public interface b {
        void E(Surface surface);

        void w(Surface surface);
    }

    public l(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(l lVar) {
        Surface surface = lVar.f35732y;
        if (surface != null) {
            Iterator it = lVar.f35724q.iterator();
            while (it.hasNext()) {
                ((b) it.next()).w(surface);
            }
        }
        e(lVar.f35731x, surface);
        lVar.f35731x = null;
        lVar.f35732y = null;
    }

    public static /* synthetic */ void b(l lVar, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = lVar.f35731x;
        Surface surface = lVar.f35732y;
        Surface surface2 = new Surface(surfaceTexture);
        lVar.f35731x = surfaceTexture;
        lVar.f35732y = surface2;
        Iterator it = lVar.f35724q.iterator();
        while (it.hasNext()) {
            ((b) it.next()).E(surface2);
        }
        e(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final SurfaceTexture surfaceTexture) {
        this.f35728u.post(new Runnable() { // from class: g2.k
            @Override // java.lang.Runnable
            public final void run() {
                l.b(this.f35720q, surfaceTexture);
            }
        });
    }

    private static void e(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void g() {
        boolean z10 = this.f35733z && this.f35722A;
        Sensor sensor = this.f35726s;
        if (sensor == null || z10 == this.f35723B) {
            return;
        }
        if (z10) {
            this.f35725r.registerListener(this.f35727t, sensor, 0);
        } else {
            this.f35725r.unregisterListener(this.f35727t);
        }
        this.f35723B = z10;
    }

    public void f(b bVar) {
        this.f35724q.remove(bVar);
    }

    public p088g2.a getCameraMotionListener() {
        return this.f35730w;
    }

    public s getVideoFrameMetadataListener() {
        return this.f35730w;
    }

    public Surface getVideoSurface() {
        return this.f35732y;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f35728u.post(new Runnable() { // from class: g2.j
            @Override // java.lang.Runnable
            public final void run() {
                l.a(this.f35719q);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f35722A = false;
        g();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f35722A = true;
        g();
    }

    public void setDefaultStereoMode(int i10) {
        this.f35730w.g(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f35733z = z10;
        g();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f35724q = new CopyOnWriteArrayList();
        this.f35728u = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) AbstractC0879a.e(context.getSystemService("sensor"));
        this.f35725r = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f35726s = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f35730w = iVar;
        a aVar = new a(iVar);
        m mVar = new m(context, aVar, 25.0f);
        this.f35729v = mVar;
        this.f35727t = new d(((WindowManager) AbstractC0879a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), mVar, aVar);
        this.f35733z = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(mVar);
    }
}
