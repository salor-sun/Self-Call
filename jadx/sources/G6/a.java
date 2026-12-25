package G6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends Drawable implements Animatable, com.github.penfeizhou.animation.decode.b.j {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f6384B = "a";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f6385A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f6386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.github.penfeizhou.animation.decode.b f6387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DrawFilter f6388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Matrix f6389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set f6390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bitmap f6391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Handler f6392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f6393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6394y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set f6395z;

    /* JADX INFO: renamed from: G6.a$a, reason: collision with other inner class name */
    class HandlerC0080a extends Handler {
        HandlerC0080a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Iterator it = new ArrayList(a.this.f6390u).iterator();
                while (it.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it.next()).c(a.this);
                }
            } else {
                if (i10 != 2) {
                    return;
                }
                Iterator it2 = new ArrayList(a.this.f6390u).iterator();
                while (it2.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it2.next()).b(a.this);
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.invalidateSelf();
        }
    }

    public a(com.github.penfeizhou.animation.decode.b bVar) {
        Paint paint = new Paint();
        this.f6386q = paint;
        this.f6388s = new PaintFlagsDrawFilter(0, 3);
        this.f6389t = new Matrix();
        this.f6390u = new HashSet();
        this.f6392w = new HandlerC0080a(Looper.getMainLooper());
        this.f6393x = new b();
        this.f6394y = true;
        this.f6395z = new HashSet();
        this.f6385A = false;
        paint.setAntiAlias(true);
        this.f6387r = bVar;
    }

    private void f() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z10 = false;
        for (WeakReference weakReference : new HashSet(this.f6395z)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z10 = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f6395z.remove((WeakReference) it.next());
        }
        if (z10) {
            return;
        }
        this.f6395z.add(new WeakReference(callback));
    }

    private void g() {
        this.f6387r.p(this);
        if (this.f6394y) {
            this.f6387r.S();
        } else {
            if (this.f6387r.H()) {
                return;
            }
            this.f6387r.S();
        }
    }

    private void h() {
        this.f6387r.N(this);
        if (this.f6394y) {
            this.f6387r.U();
        } else {
            this.f6387r.V();
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void a(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.f6391v;
            if (bitmap == null || bitmap.isRecycled()) {
                this.f6391v = Bitmap.createBitmap(this.f6387r.s().width() / this.f6387r.B(), this.f6387r.s().height() / this.f6387r.B(), Bitmap.Config.ARGB_8888);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.f6391v.getByteCount()) {
                Log.e(f6384B, "onRender:Buffer not large enough for pixels");
            } else {
                this.f6391v.copyPixelsFromBuffer(byteBuffer);
                this.f6392w.post(this.f6393x);
            }
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void b() {
        Message.obtain(this.f6392w, 2).sendToTarget();
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void c() {
        Message.obtain(this.f6392w, 1).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f6391v;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f6388s);
        canvas.drawBitmap(this.f6391v, this.f6389t, this.f6386q);
    }

    public int e() {
        int iY = this.f6387r.y();
        Bitmap bitmap = this.f6391v;
        if (bitmap != null && !bitmap.isRecycled()) {
            iY += this.f6391v.getAllocationByteCount();
        }
        return Math.max(1, iY);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f6385A) {
            return -1;
        }
        try {
            return this.f6387r.s().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f6385A) {
            return -1;
        }
        try {
            return this.f6387r.s().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean i() {
        return this.f6387r.G();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.f6395z).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f6387r.H();
    }

    public void j() {
        this.f6387r.J();
    }

    public void k() {
        this.f6387r.Q();
    }

    public void l(boolean z10) {
        this.f6394y = z10;
    }

    public void m(boolean z10) {
        this.f6385A = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f6386q.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        int iB = this.f6387r.B();
        int iR = this.f6387r.R(getBounds().width(), getBounds().height());
        float f10 = iR;
        this.f6389t.setScale(((getBounds().width() * 1.0f) * f10) / this.f6387r.s().width(), ((getBounds().height() * 1.0f) * f10) / this.f6387r.s().height());
        if (iR != iB) {
            this.f6391v = Bitmap.createBitmap(this.f6387r.s().width() / iR, this.f6387r.s().height() / iR, Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6386q.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        f();
        if (this.f6394y) {
            if (z10) {
                if (!isRunning()) {
                    g();
                }
            } else if (isRunning()) {
                h();
            }
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f6387r.H()) {
            this.f6387r.U();
        }
        this.f6387r.P();
        g();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        h();
    }
}
