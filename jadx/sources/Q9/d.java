package Q9;

import Ma.D;
import Na.AbstractC1199u;
import android.os.Bundle;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.exception.CodedException;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"LQ9/d;", "LW9/c;", "<init>", "()V", "", "message", "Landroid/os/Bundle;", "p", "(Ljava/lang/String;)Landroid/os/Bundle;", "Lg9/c;", "type", "LMa/D;", "s", "(Lg9/c;Ljava/lang/String;)V", "LW9/e;", "d", "()LW9/e;", "Lexpo/modules/kotlin/exception/CodedException;", "codedException", "r", "(Lexpo/modules/kotlin/exception/CodedException;)V", "Lg9/d;", "value", "Lg9/d;", "q", "()Lg9/d;", "logger", "a", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class d extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p095g9.d logger;

    private static final class a extends p095g9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f13795a;

        public a(d dVar) {
            n.g(dVar, "module");
            this.f13795a = new WeakReference(dVar);
        }

        @Override // p095g9.a
        public void a(p095g9.c cVar, String str, Throwable th) {
            n.g(cVar, "type");
            n.g(str, "message");
            if (th != null) {
                str = str + ". " + th.getMessage();
            }
            d dVar = (d) this.f13795a.get();
            if (dVar != null) {
                dVar.s(cVar, str);
            }
        }
    }

    public static final class b implements p012ab.a {
        public b() {
        }

        public final void a() {
            a aVar = new a(d.this);
            d.this.logger = new p095g9.d(AbstractC1199u.e(aVar));
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    private final Bundle p(String message) {
        Bundle bundle = new Bundle();
        bundle.putString("message", message);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(p095g9.c type, String message) {
        String strB = e.b(type);
        Bundle bundle = new Bundle();
        bundle.putString("message", message);
        D d10 = D.f10906a;
        i(strB, bundle);
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoModulesCoreJSLogger");
            dVar.g("ExpoModulesCoreJSLogger.onNewError", "ExpoModulesCoreJSLogger.onNewWarning", "ExpoModulesCoreJSLogger.onNewDebug", "ExpoModulesCoreJSLogger.onNewInfo", "ExpoModulesCoreJSLogger.onNewTrace");
            Map mapY = dVar.y();
            S9.f fVar = S9.f.MODULE_CREATE;
            mapY.put(fVar, new S9.a(fVar, new b()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final p095g9.d getLogger() {
        return this.logger;
    }

    public final void r(CodedException codedException) {
        n.g(codedException, "codedException");
        String message = codedException.getMessage();
        if (message == null) {
            message = codedException.toString();
        }
        i("ExpoModulesCoreJSLogger.onNewError", p(message));
    }
}
