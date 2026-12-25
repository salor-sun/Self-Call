package com.facebook.react.devsupport;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2081n;
import com.facebook.react.bridge.ReactContext;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class V extends FrameLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f29409t = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextView f29410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.facebook.react.modules.debug.h f29411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f29412s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f29413q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f29414r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f29415s;

        public b() {
        }

        public final void a() {
            this.f29413q = false;
            V.this.post(this);
        }

        public final void b() {
            this.f29413q = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f29413q) {
                return;
            }
            this.f29414r += V.this.f29411r.d() - V.this.f29411r.g();
            this.f29415s += V.this.f29411r.c();
            V v10 = V.this;
            v10.c(v10.f29411r.e(), V.this.f29411r.f(), this.f29414r, this.f29415s, V.this.f29411r.j());
            V.this.f29411r.k();
            V.this.postDelayed(this, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(ReactContext reactContext) {
        super(reactContext);
        p026bb.n.d(reactContext);
        View.inflate(reactContext, AbstractC2081n.f29780c, this);
        View viewFindViewById = findViewById(AbstractC2079l.f29606p);
        p026bb.n.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f29410q = (TextView) viewFindViewById;
        com.facebook.react.modules.debug.h hVar = new com.facebook.react.modules.debug.h(reactContext);
        this.f29411r = hVar;
        this.f29412s = new b();
        c(0.0d, 0.0d, 0, 0, hVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(double d10, double d11, int i10, int i11, boolean z10) {
        p026bb.I i12 = p026bb.I.f27321a;
        Locale locale = Locale.US;
        String str = String.format(locale, "UI: %.1f fps\n%d dropped so far\n%d stutters (4+) so far", Arrays.copyOf(new Object[]{Double.valueOf(d10), Integer.valueOf(i10), Integer.valueOf(i11)}, 3));
        p026bb.n.f(str, "format(...)");
        if (!z10) {
            String str2 = String.format(locale, "\nJS: %.1f fps", Arrays.copyOf(new Object[]{Double.valueOf(d11)}, 1));
            p026bb.n.f(str2, "format(...)");
            str = str + str2;
        }
        this.f29410q.setText(str);
        p146k4.a.b("ReactNative", str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f29411r.k();
        com.facebook.react.modules.debug.h.m(this.f29411r, 0.0d, 1, null);
        this.f29412s.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29411r.o();
        this.f29412s.b();
    }
}
