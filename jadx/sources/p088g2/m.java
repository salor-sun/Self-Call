package p088g2;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f35747s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f35748t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final GestureDetector f35749u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PointF f35745q = new PointF();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final PointF f35746r = new PointF();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile float f35750v = 3.1415927f;

    public interface a {
        void b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public m(Context context, a aVar, float f10) {
        this.f35747s = aVar;
        this.f35748t = f10;
        this.f35749u = new GestureDetector(context, this);
    }

    @Override // g2.d.a
    public void a(float[] fArr, float f10) {
        this.f35750v = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f35745q.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f35745q.x) / this.f35748t;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f35745q;
        float f12 = (y10 - pointF.y) / this.f35748t;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f35750v;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f35746r;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f35747s.b(this.f35746r);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f35747s.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f35749u.onTouchEvent(motionEvent);
    }
}
