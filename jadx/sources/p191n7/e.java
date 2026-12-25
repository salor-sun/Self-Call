package p191n7;

import A7.f;
import A7.g;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.b;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Collections;
import p205o7.AbstractC2731n;
import p205o7.AbstractServiceConnectionC2727j;
import p205o7.C2718a;
import p205o7.C2719b;
import p205o7.C2722e;
import p205o7.C2734q;
import p205o7.C2741y;
import p205o7.D;
import p205o7.InterfaceC2730m;
import p205o7.N;
import p219p7.AbstractC2796c;
import p219p7.AbstractC2807n;
import p219p7.C2797d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p191n7.a f39706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.a.d f39707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2719b f39708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f39709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f39710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f39711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC2730m f39712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final C2722e f39713j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f39714c = new C0528a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC2730m f39715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f39716b;

        /* JADX INFO: renamed from: n7.e$a$a, reason: collision with other inner class name */
        public static class C0528a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private InterfaceC2730m f39717a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f39718b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f39717a == null) {
                    this.f39717a = new C2718a();
                }
                if (this.f39718b == null) {
                    this.f39718b = Looper.getMainLooper();
                }
                return new a(this.f39717a, this.f39718b);
            }
        }

        private a(InterfaceC2730m interfaceC2730m, Account account, Looper looper) {
            this.f39715a = interfaceC2730m;
            this.f39716b = looper;
        }
    }

    private e(Context context, Activity activity, p191n7.a aVar, n7.a.d dVar, a aVar2) {
        AbstractC2807n.g(context, "Null context is not permitted.");
        AbstractC2807n.g(aVar, "Api must not be null.");
        AbstractC2807n.g(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC2807n.g(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f39704a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : d(context);
        this.f39705b = attributionTag;
        this.f39706c = aVar;
        this.f39707d = dVar;
        this.f39709f = aVar2.f39716b;
        C2719b c2719bA = C2719b.a(aVar, dVar, attributionTag);
        this.f39708e = c2719bA;
        this.f39711h = new D(this);
        C2722e c2722eT = C2722e.t(context2);
        this.f39713j = c2722eT;
        this.f39710g = c2722eT.k();
        this.f39712i = aVar2.f39715a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C2734q.u(activity, c2722eT, c2719bA);
        }
        c2722eT.D(this);
    }

    private final f j(int i10, AbstractC2731n abstractC2731n) {
        g gVar = new g();
        this.f39713j.z(this, i10, abstractC2731n, gVar, this.f39712i);
        return gVar.a();
    }

    protected C2797d.a b() {
        C2797d.a aVar = new C2797d.a();
        aVar.d(null);
        aVar.c(Collections.EMPTY_SET);
        aVar.e(this.f39704a.getClass().getName());
        aVar.b(this.f39704a.getPackageName());
        return aVar;
    }

    public f c(AbstractC2731n abstractC2731n) {
        return j(2, abstractC2731n);
    }

    protected String d(Context context) {
        return null;
    }

    public final C2719b e() {
        return this.f39708e;
    }

    protected String f() {
        return this.f39705b;
    }

    public final int g() {
        return this.f39710g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n7.a.f h(Looper looper, C2741y c2741y) {
        C2797d c2797dA = b().a();
        n7.a.f fVarA = ((p191n7.a.AbstractC0527a) AbstractC2807n.f(this.f39706c.a())).a(this.f39704a, looper, c2797dA, this.f39707d, c2741y, c2741y);
        String strF = f();
        if (strF != null && (fVarA instanceof AbstractC2796c)) {
            ((AbstractC2796c) fVarA).N(strF);
        }
        if (strF == null || !(fVarA instanceof AbstractServiceConnectionC2727j)) {
            return fVarA;
        }
        b.a(fVarA);
        throw null;
    }

    public final N i(Context context, Handler handler) {
        return new N(context, handler, b().a());
    }

    public e(Context context, p191n7.a aVar, n7.a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
