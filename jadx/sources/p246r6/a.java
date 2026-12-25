package p246r6;

import G5.b;
import Ma.v;
import Na.O;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C2125u;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0563a f42413e = new C0563a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f42414f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Interpolator f42415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f42417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42418d;

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    public static final class C0563a {
        public /* synthetic */ C0563a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Interpolator a(d dVar, ReadableMap readableMap) {
            n.g(dVar, "type");
            n.g(readableMap, "params");
            Interpolator oVar = dVar == d.SPRING ? new o(o.f42465b.a(readableMap)) : (Interpolator) a.f42414f.get(dVar);
            if (oVar != null) {
                return oVar;
            }
            throw new IllegalArgumentException(("Missing interpolator for type : " + dVar).toString());
        }

        private C0563a() {
        }
    }

    static {
        b.a("AbstractLayoutAnimation", G5.a.ERROR);
        f42414f = O.l(v.a(d.LINEAR, new LinearInterpolator()), v.a(d.EASE_IN, new AccelerateInterpolator()), v.a(d.EASE_OUT, new DecelerateInterpolator()), v.a(d.EASE_IN_EASE_OUT, new AccelerateDecelerateInterpolator()));
    }

    public final Animation b(View view, int i10, int i11, int i12, int i13) {
        Animation animationC;
        n.g(view, "view");
        if (!g() || (animationC = c(view, i10, i11, i12, i13)) == null) {
            return null;
        }
        animationC.setDuration(this.f42418d);
        animationC.setStartOffset(this.f42416b);
        animationC.setInterpolator(this.f42415a);
        return animationC;
    }

    public abstract Animation c(View view, int i10, int i11, int i12, int i13);

    public final b d() {
        return this.f42417c;
    }

    public final int e() {
        return this.f42418d;
    }

    public final void f(ReadableMap readableMap, int i10) {
        b bVarA;
        n.g(readableMap, "data");
        if (readableMap.hasKey("property")) {
            b.a aVar = b.f42419q;
            String string = readableMap.getString("property");
            if (string == null) {
                string = "";
            }
            bVarA = aVar.a(string);
        } else {
            bVarA = null;
        }
        this.f42417c = bVarA;
        if (readableMap.hasKey("duration")) {
            i10 = readableMap.getInt("duration");
        }
        this.f42418d = i10;
        this.f42416b = readableMap.hasKey("delay") ? readableMap.getInt("delay") : 0;
        if (!readableMap.hasKey("type")) {
            throw new IllegalArgumentException("Missing interpolation type.");
        }
        C0563a c0563a = f42413e;
        d.a aVar2 = d.f42428q;
        String string2 = readableMap.getString("type");
        this.f42415a = c0563a.a(aVar2.a(string2 != null ? string2 : ""), readableMap);
        if (g()) {
            return;
        }
        throw new C2125u("Invalid layout animation : " + readableMap);
    }

    public abstract boolean g();

    public final void h() {
        this.f42417c = null;
        this.f42418d = 0;
        this.f42416b = 0;
        this.f42415a = null;
    }
}
