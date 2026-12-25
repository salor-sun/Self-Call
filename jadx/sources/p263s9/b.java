package p263s9;

import L9.s;
import Ma.D;
import T9.k;
import U9.l;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.haptics.HapticType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ls9/b;", "LW9/c;", "<init>", "()V", "Lt9/g;", "type", "LMa/D;", "q", "(Lt9/g;)V", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "Landroid/os/Vibrator;", "p", "()Landroid/os/Vibrator;", "vibrator", "expo-haptics_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class b extends W9.c {

    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            HapticType hapticType = (HapticType) objArr[0];
            Activity activityA = b.this.a().a();
            View viewFindViewById = activityA != null ? activityA.findViewById(R.id.content) : null;
            if (viewFindViewById != null) {
                return Boolean.valueOf(viewFindViewById.performHapticFeedback(hapticType.toHapticFeedbackType()));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: s9.b$b, reason: collision with other inner class name */
    public static final class C0576b implements Function2 {
        public C0576b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            b.this.q(p277t9.e.f43254a.a((String) sVar));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f43025q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            b.this.q(p277t9.e.f43254a.a((String) objArr[0]));
            return D.f10906a;
        }
    }

    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            b.this.q(p277t9.f.a());
            return D.f10906a;
        }
    }

    public static final class f implements Function2 {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            b.this.q(p277t9.b.f43252a.a((String) sVar));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f43029q = new g();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            b.this.q(p277t9.b.f43252a.a((String) objArr[0]));
            return D.f10906a;
        }
    }

    public static final class i implements Function2 {
        public i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            HapticType hapticType = (HapticType) sVar;
            Activity activityA = b.this.a().a();
            View viewFindViewById = activityA != null ? activityA.findViewById(R.id.content) : null;
            if (viewFindViewById != null) {
                viewFindViewById.performHapticFeedback(hapticType.toHapticFeedbackType());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class j implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f43032q = new j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(HapticType.class);
        }
    }

    private final Context o() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final Vibrator p() {
        if (Build.VERSION.SDK_INT < 31) {
            Object systemService = o().getSystemService("vibrator");
            n.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            return (Vibrator) systemService;
        }
        Object systemService2 = o().getSystemService("vibrator_manager");
        n.e(systemService2, "null cannot be cast to non-null type android.os.VibratorManager");
        Vibrator defaultVibrator = p078f6.d.a(systemService2).getDefaultVibrator();
        n.d(defaultVibrator);
        return defaultVibrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(p277t9.g type) {
        if (Build.VERSION.SDK_INT >= 26) {
            p().vibrate(VibrationEffect.createWaveform(type.c(), type.a(), -1));
        } else {
            p().vibrate(type.b(), -1);
        }
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a fVar;
        U9.a nVar2;
        U9.a nVar3;
        U9.a sVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoHaptics");
            boolean zC = n.c(String.class, s.class);
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                fVar = new U9.f("notificationAsync", new C1967b[0], new C0576b());
                dVar = dVar;
            } else {
                a0 a0VarP = dVar.p();
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(String.class), Boolean.FALSE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(E.b(String.class), false, c.f43025q), a0VarP);
                }
                C1967b[] c1967bArr = {c1967b};
                d dVar2 = new d();
                if (n.c(D.class, cls)) {
                    nVar = new l("notificationAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, cls4)) {
                    nVar = new U9.h("notificationAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, cls3)) {
                    nVar = new U9.i("notificationAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, cls2)) {
                    nVar = new U9.j("notificationAsync", c1967bArr, dVar2);
                } else {
                    nVar = n.c(D.class, String.class) ? new U9.n("notificationAsync", c1967bArr, dVar2) : new U9.s("notificationAsync", c1967bArr, dVar2);
                }
                fVar = nVar;
            }
            dVar.n().put("notificationAsync", fVar);
            C1967b[] c1967bArr2 = new C1967b[0];
            e eVar = new e();
            if (n.c(D.class, cls)) {
                nVar2 = new l("selectionAsync", c1967bArr2, eVar);
            } else if (n.c(D.class, cls4)) {
                nVar2 = new U9.h("selectionAsync", c1967bArr2, eVar);
            } else if (n.c(D.class, cls3)) {
                nVar2 = new U9.i("selectionAsync", c1967bArr2, eVar);
            } else if (n.c(D.class, cls2)) {
                nVar2 = new U9.j("selectionAsync", c1967bArr2, eVar);
            } else {
                nVar2 = n.c(D.class, String.class) ? new U9.n("selectionAsync", c1967bArr2, eVar) : new U9.s("selectionAsync", c1967bArr2, eVar);
            }
            dVar.n().put("selectionAsync", nVar2);
            if (n.c(String.class, s.class)) {
                nVar3 = new U9.f("impactAsync", new C1967b[0], new f());
            } else {
                a0 a0VarP2 = dVar.p();
                C1967b c1967b2 = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(String.class), Boolean.FALSE));
                if (c1967b2 == null) {
                    c1967b2 = new C1967b(new P(E.b(String.class), false, g.f43029q), a0VarP2);
                }
                C1967b[] c1967bArr3 = {c1967b2};
                h hVar = new h();
                if (n.c(D.class, cls)) {
                    nVar3 = new l("impactAsync", c1967bArr3, hVar);
                } else if (n.c(D.class, cls4)) {
                    nVar3 = new U9.h("impactAsync", c1967bArr3, hVar);
                } else if (n.c(D.class, cls3)) {
                    nVar3 = new U9.i("impactAsync", c1967bArr3, hVar);
                } else if (n.c(D.class, cls2)) {
                    nVar3 = new U9.j("impactAsync", c1967bArr3, hVar);
                } else {
                    nVar3 = n.c(D.class, String.class) ? new U9.n("impactAsync", c1967bArr3, hVar) : new U9.s("impactAsync", c1967bArr3, hVar);
                }
            }
            dVar.n().put("impactAsync", nVar3);
            if (n.c(HapticType.class, s.class)) {
                sVar = new U9.f("performHapticsAsync", new C1967b[0], new i());
            } else {
                a0 a0VarP3 = dVar.p();
                C1967b c1967b3 = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(HapticType.class), Boolean.FALSE));
                if (c1967b3 == null) {
                    c1967b3 = new C1967b(new P(E.b(HapticType.class), false, j.f43032q), a0VarP3);
                }
                sVar = new U9.s("performHapticsAsync", new C1967b[]{c1967b3}, new a());
            }
            dVar.n().put("performHapticsAsync", sVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
