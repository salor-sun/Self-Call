package H4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    InterfaceC0087a f6710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f6711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f6714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f6715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f6716g;

    /* JADX INFO: renamed from: H4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0087a {
        boolean b();
    }

    public a(Context context) {
        this.f6711b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static a c(Context context) {
        return new a(context);
    }

    public void a() {
        this.f6710a = null;
        e();
    }

    public boolean b() {
        return this.f6712c;
    }

    public boolean d(MotionEvent motionEvent) {
        InterfaceC0087a interfaceC0087a;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6712c = true;
            this.f6713d = true;
            this.f6714e = motionEvent.getEventTime();
            this.f6715f = motionEvent.getX();
            this.f6716g = motionEvent.getY();
        } else if (action == 1) {
            this.f6712c = false;
            if (Math.abs(motionEvent.getX() - this.f6715f) > this.f6711b || Math.abs(motionEvent.getY() - this.f6716g) > this.f6711b) {
                this.f6713d = false;
            }
            if (this.f6713d && motionEvent.getEventTime() - this.f6714e <= ViewConfiguration.getLongPressTimeout() && (interfaceC0087a = this.f6710a) != null) {
                interfaceC0087a.b();
            }
            this.f6713d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f6712c = false;
                this.f6713d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f6715f) > this.f6711b || Math.abs(motionEvent.getY() - this.f6716g) > this.f6711b) {
            this.f6713d = false;
        }
        return true;
    }

    public void e() {
        this.f6712c = false;
        this.f6713d = false;
    }

    public void f(InterfaceC0087a interfaceC0087a) {
        this.f6710a = interfaceC0087a;
    }
}
