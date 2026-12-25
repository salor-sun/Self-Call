package Ia;

import L9.s;
import Ma.D;
import T9.k;
import U9.g;
import U9.h;
import U9.i;
import U9.j;
import U9.l;
import U9.m;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.f;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.I;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"LIa/b;", "LW9/c;", "<init>", "()V", "", "color", "LMa/D;", "t", "(I)V", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "q", "()Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "r", "()Landroid/content/SharedPreferences;", "prefs", "s", "()I", "systemBackgroundColor", "a", "expo-system-ui_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class b extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Ia.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int i10) {
            I i11 = I.f27321a;
            String str = String.format("#%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10))}, 3));
            n.f(str, "format(...)");
            return str;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Ia.b$b, reason: collision with other inner class name */
    public static final class C0111b implements Function2 {
        public C0111b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Integer num = (Integer) sVar;
            b.this.r().edit().putInt("expoRootBackgroundColor", num.intValue()).apply();
            b.this.t(num.intValue());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f7614q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.e(Integer.class);
        }
    }

    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            Integer num = (Integer) objArr[0];
            if (num != null) {
                b.this.r().edit().putInt("expoRootBackgroundColor", num.intValue()).apply();
            } else {
                b.this.r().edit().remove("expoRootBackgroundColor").apply();
            }
            b bVar = b.this;
            bVar.t(num != null ? num.intValue() : bVar.s());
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
            Drawable background = b.this.a().A().getWindow().getDecorView().getBackground();
            if (!(background instanceof ColorDrawable)) {
                return null;
            }
            Companion companion = b.INSTANCE;
            Drawable drawableMutate = ((ColorDrawable) background).mutate();
            n.e(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            return companion.a(((ColorDrawable) drawableMutate).getColor());
        }
    }

    private final Context q() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences r() throws k {
        SharedPreferences sharedPreferences = q().getSharedPreferences("expo_ui_preferences", 0);
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s() {
        int iO = f.o();
        if (iO != -1) {
            return (iO == 1 || iO != 2) ? -1 : -16777216;
        }
        int i10 = q().getResources().getConfiguration().uiMode & 48;
        return (i10 == 16 || i10 != 32) ? -1 : -16777216;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int color) {
        Window window = a().A().getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        int color2 = Color.parseColor(INSTANCE.a(color));
        if (decorView != null) {
            decorView.setBackgroundColor(color2);
        }
    }

    @Override // W9.c
    public W9.e d() {
        g nVar;
        g fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoSystemUI");
            if (n.c(Integer.class, s.class)) {
                fVar = new U9.f("setBackgroundColorAsync", new C1967b[0], new C0111b());
            } else {
                a0 a0VarP = dVar.p();
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(Integer.class), Boolean.TRUE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(E.b(Integer.class), true, c.f7614q), a0VarP);
                }
                C1967b[] c1967bArr = {c1967b};
                d dVar2 = new d();
                if (n.c(D.class, Integer.TYPE)) {
                    nVar = new l("setBackgroundColorAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, Boolean.TYPE)) {
                    nVar = new h("setBackgroundColorAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, Double.TYPE)) {
                    nVar = new i("setBackgroundColorAsync", c1967bArr, dVar2);
                } else if (n.c(D.class, Float.TYPE)) {
                    nVar = new j("setBackgroundColorAsync", c1967bArr, dVar2);
                } else {
                    nVar = n.c(D.class, String.class) ? new U9.n("setBackgroundColorAsync", c1967bArr, dVar2) : new U9.s("setBackgroundColorAsync", c1967bArr, dVar2);
                }
                fVar = nVar;
            }
            dVar.n().put("setBackgroundColorAsync", fVar);
            fVar.n(m.MAIN);
            dVar.n().put("getBackgroundColorAsync", new U9.s("getBackgroundColorAsync", new C1967b[0], new e()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
