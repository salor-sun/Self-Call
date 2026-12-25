package Y8;

import Na.O;
import U9.s;
import W9.d;
import W9.e;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LY8/a;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "expo-constants_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: Y8.a$a, reason: collision with other inner class name */
    static final class C0278a implements p012ab.a {
        C0278a() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            Map constants;
            G9.a aVarO = a.this.a().o();
            return (aVarO == null || (constants = aVarO.getConstants()) == null) ? O.i() : constants;
        }
    }

    public static final class b implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return System.getProperty("http.agent");
        }
    }

    @Override // W9.c
    public e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            d dVar = new d(this);
            dVar.u("ExponentConstants");
            dVar.d(new C0278a());
            dVar.n().put("getWebViewUserAgentAsync", new s("getWebViewUserAgentAsync", new C1967b[0], new b()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
