package androidx.compose.ui.tooling;

import E.E;
import G.AbstractC0823h;
import G.AbstractC0867w;
import G.F1;
import G.I;
import G.InterfaceC0838m;
import G.InterfaceC0871x0;
import G.g2;
import Ma.D;
import O.g;
import T.d;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.h;
import androidx.compose.ui.e;
import com.swmansion.reanimated.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.n;
import p028c.j;
import p170m0.s;
import p198o0.InterfaceC2696g;
import p308vc.q;
import p337y.AbstractC3185f;
import p337y.C3190k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Lc/j;", "<init>", "()V", "", "composableFqn", "LMa/D;", "c0", "(Ljava/lang/String;)V", "className", "methodName", "parameterProvider", "d0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "M", "Ljava/lang/String;", "TAG", "ui-tooling"}, k = 1, mv = {2, BuildConfig.EXOPACKAGE_FLAGS, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class PreviewActivity extends j {

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "PreviewActivity";

    static final class a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22657q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f22658r;

        a(String str, String str2) {
            this.f22657q = str;
            this.f22658r = str2;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) throws Exception {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-840626948, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setComposableContent.<anonymous> (PreviewActivity.android.kt:74)");
            }
            J0.a.f7754a.g(this.f22657q, this.f22658r, interfaceC0838m, new Object[0]);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Exception {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    static final class b implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object[] f22659q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f22660r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f22661s;

        static final class a implements Function2 {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Object[] f22662q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ InterfaceC0871x0 f22663r;

            a(Object[] objArr, InterfaceC0871x0 interfaceC0871x0) {
                this.f22662q = objArr;
                this.f22663r = interfaceC0871x0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final D d(InterfaceC0871x0 interfaceC0871x0, Object[] objArr) {
                interfaceC0871x0.f((interfaceC0871x0.d() + 1) % objArr.length);
                return D.f10906a;
            }

            public final void b(InterfaceC0838m interfaceC0838m, int i10) {
                if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                    interfaceC0838m.M();
                    return;
                }
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(958604965, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:117)");
                }
                Function2 function2A = J0.b.f7755a.a();
                boolean zE = interfaceC0838m.E(this.f22662q);
                final InterfaceC0871x0 interfaceC0871x0 = this.f22663r;
                final Object[] objArr = this.f22662q;
                Object objC = interfaceC0838m.C();
                if (zE || objC == InterfaceC0838m.f5942a.a()) {
                    objC = new p012ab.a() { // from class: androidx.compose.ui.tooling.a
                        @Override // p012ab.a
                        public final Object invoke() {
                            return PreviewActivity.b.a.d(interfaceC0871x0, objArr);
                        }
                    };
                    interfaceC0838m.u(objC);
                }
                E.a(function2A, (p012ab.a) objC, null, null, null, null, 0L, 0L, null, interfaceC0838m, 6, 508);
                if (AbstractC0867w.L()) {
                    AbstractC0867w.T();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                b((InterfaceC0838m) obj, ((Number) obj2).intValue());
                return D.f10906a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.PreviewActivity$b$b, reason: collision with other inner class name */
        static final class C0314b implements o {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f22664q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f22665r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Object[] f22666s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ InterfaceC0871x0 f22667t;

            C0314b(String str, String str2, Object[] objArr, InterfaceC0871x0 interfaceC0871x0) {
                this.f22664q = str;
                this.f22665r = str2;
                this.f22666s = objArr;
                this.f22667t = interfaceC0871x0;
            }

            public final void a(p337y.D d10, InterfaceC0838m interfaceC0838m, int i10) throws Exception {
                if ((i10 & 6) == 0) {
                    i10 |= interfaceC0838m.W(d10) ? 4 : 2;
                }
                if (!interfaceC0838m.p((i10 & 19) != 18, i10 & 1)) {
                    interfaceC0838m.M();
                    return;
                }
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(57310875, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:107)");
                }
                e eVarF = h.f(e.f21722a, d10);
                String str = this.f22664q;
                String str2 = this.f22665r;
                Object[] objArr = this.f22666s;
                InterfaceC0871x0 interfaceC0871x0 = this.f22667t;
                s sVarI = AbstractC3185f.i(d.f16442a.n(), false);
                int iHashCode = Long.hashCode(AbstractC0823h.b(interfaceC0838m, 0));
                I iS = interfaceC0838m.s();
                e eVarE = androidx.compose.ui.c.e(interfaceC0838m, eVarF);
                InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
                p012ab.a aVarA = aVar.a();
                if (interfaceC0838m.l() == null) {
                    AbstractC0823h.d();
                }
                interfaceC0838m.J();
                if (interfaceC0838m.g()) {
                    interfaceC0838m.b(aVarA);
                } else {
                    interfaceC0838m.t();
                }
                InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838m);
                g2.b(interfaceC0838mA, sVarI, aVar.e());
                g2.b(interfaceC0838mA, iS, aVar.g());
                Function2 function2B = aVar.b();
                if (interfaceC0838mA.g() || !n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
                    interfaceC0838mA.u(Integer.valueOf(iHashCode));
                    interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
                }
                g2.b(interfaceC0838mA, eVarE, aVar.f());
                C3190k c3190k = C3190k.f45465a;
                J0.a.f7754a.g(str, str2, interfaceC0838m, objArr[interfaceC0871x0.d()]);
                interfaceC0838m.w();
                if (AbstractC0867w.L()) {
                    AbstractC0867w.T();
                }
            }

            @Override // p012ab.o
            public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) throws Exception {
                a((p337y.D) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
                return D.f10906a;
            }
        }

        b(Object[] objArr, String str, String str2) {
            this.f22659q = objArr;
            this.f22660r = str;
            this.f22661s = str2;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-861939235, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:103)");
            }
            Object objC = interfaceC0838m.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = F1.a(0);
                interfaceC0838m.u(objC);
            }
            InterfaceC0871x0 interfaceC0871x0 = (InterfaceC0871x0) objC;
            E.I.a(null, null, null, null, null, g.e(958604965, true, new a(this.f22659q, interfaceC0871x0), interfaceC0838m, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, g.e(57310875, true, new C0314b(this.f22660r, this.f22661s, this.f22659q, interfaceC0871x0), interfaceC0838m, 54), interfaceC0838m, 196608, 12582912, 131039);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    static final class c implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22668q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f22669r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Object[] f22670s;

        c(String str, String str2, Object[] objArr) {
            this.f22668q = str;
            this.f22669r = str2;
            this.f22670s = objArr;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) throws Exception {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1901447514, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:128)");
            }
            J0.a aVar = J0.a.f7754a;
            String str = this.f22668q;
            String str2 = this.f22669r;
            Object[] objArr = this.f22670s;
            aVar.g(str, str2, interfaceC0838m, Arrays.copyOf(objArr, objArr.length));
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Exception {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    private final void c0(String composableFqn) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Log.d(this.TAG, "PreviewActivity has composable " + composableFqn);
        String strD1 = q.d1(composableFqn, '.', null, 2, null);
        String strV0 = q.V0(composableFqn, '.', null, 2, null);
        String stringExtra = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra != null) {
            d0(strD1, strV0, stringExtra);
            return;
        }
        Log.d(this.TAG, "Previewing '" + strV0 + "' without a parameter provider.");
        p043d.a.b(this, null, g.c(-840626948, true, new a(strD1, strV0)), 1, null);
    }

    private final void d0(String className, String methodName, String parameterProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Log.d(this.TAG, "Previewing '" + methodName + "' with parameter provider: '" + parameterProvider + '\'');
        Object[] objArrB = J0.d.b(J0.d.a(parameterProvider), getIntent().getIntExtra("parameterProviderIndex", -1));
        if (objArrB.length > 1) {
            p043d.a.b(this, null, g.c(-861939235, true, new b(objArrB, className, methodName)), 1, null);
        } else {
            p043d.a.b(this, null, g.c(-1901447514, true, new c(className, methodName, objArrB)), 1, null);
        }
    }

    @Override // p028c.j, U0.j, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String stringExtra;
        super.onCreate(savedInstanceState);
        if ((getApplicationInfo().flags & 2) == 0) {
            Log.d(this.TAG, "Application is not debuggable. Compose Preview not allowed.");
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        c0(stringExtra);
    }
}
