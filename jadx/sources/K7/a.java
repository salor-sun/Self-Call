package K7;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Dialog f8268q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f8269r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f8270s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f8271t;

    public a(Dialog dialog, Rect rect) {
        this.f8268q = dialog;
        this.f8269r = rect.left;
        this.f8270s = rect.top;
        this.f8271t = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f8269r + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f8270s + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f8271t;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f8268q.onTouchEvent(motionEventObtain);
    }
}
