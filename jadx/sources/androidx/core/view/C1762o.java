package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: androidx.core.view.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1762o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1764p f23477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f23478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f23479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f23480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f23481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f23485j;

    /* JADX INFO: renamed from: androidx.core.view.o$a */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.o$b */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C1762o(Context context, InterfaceC1764p interfaceC1764p) {
        this(context, interfaceC1764p, new b() { // from class: androidx.core.view.m
            @Override // androidx.core.view.C1762o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C1762o.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.n
            @Override // androidx.core.view.C1762o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C1762o.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC1741d0.i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = AbstractC1741d0.h(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f23483h == source && this.f23484i == deviceId && this.f23482g == i10) {
            return false;
        }
        this.f23478c.a(this.f23476a, this.f23485j, motionEvent, i10);
        this.f23483h = source;
        this.f23484i = deviceId;
        this.f23482g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f23480e == null) {
            this.f23480e = VelocityTracker.obtain();
        }
        return this.f23479d.a(this.f23480e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        X.a(velocityTracker, motionEvent);
        X.b(velocityTracker, 1000);
        return X.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f23485j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f23480e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f23480e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f23477b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f23481f) && fSignum != 0.0f)) {
            this.f23477b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f23485j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f23481f = this.f23477b.a(fMax) ? fMax : 0.0f;
    }

    C1762o(Context context, InterfaceC1764p interfaceC1764p, b bVar, a aVar) {
        this.f23482g = -1;
        this.f23483h = -1;
        this.f23484i = -1;
        this.f23485j = new int[]{Integer.MAX_VALUE, 0};
        this.f23476a = context;
        this.f23477b = interfaceC1764p;
        this.f23478c = bVar;
        this.f23479d = aVar;
    }
}
