package D5;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC0745b implements d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f3496n = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReactApplicationContext f3498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ReadableMap f3503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3504m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Context b(AbstractC0745b abstractC0745b) {
            List list = abstractC0745b.f3488a;
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    AbstractC0745b abstractC0745b2 = (AbstractC0745b) it.next();
                    if (!(abstractC0745b2 instanceof v)) {
                        return f.f3496n.b(abstractC0745b2);
                    }
                    View viewK = ((v) abstractC0745b2).k();
                    if (viewK != null) {
                        return viewK.getContext();
                    }
                    return null;
                }
            }
            return null;
        }

        private a() {
        }
    }

    public f(ReadableMap readableMap, t tVar, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        this.f3497f = tVar;
        this.f3498g = reactApplicationContext;
        a(readableMap);
    }

    private final Context j() {
        Activity currentActivity = this.f3498g.getCurrentActivity();
        return currentActivity != null ? currentActivity : f3496n.b(this);
    }

    private final void k() {
        Context contextJ;
        Integer color;
        if (this.f3503l == null || this.f3504m || (contextJ = j()) == null || (color = ColorPropConverter.getColor(this.f3503l, contextJ)) == null) {
            return;
        }
        int iIntValue = color.intValue();
        B b10 = (B) this.f3497f.k(this.f3499h);
        B b11 = (B) this.f3497f.k(this.f3500i);
        B b12 = (B) this.f3497f.k(this.f3501j);
        B b13 = (B) this.f3497f.k(this.f3502k);
        if (b10 != null) {
            b10.f3482f = Color.red(iIntValue);
        }
        if (b11 != null) {
            b11.f3482f = Color.green(iIntValue);
        }
        if (b12 != null) {
            b12.f3482f = Color.blue(iIntValue);
        }
        if (b13 != null) {
            b13.f3482f = ((double) Color.alpha(iIntValue)) / 255.0d;
        }
        this.f3504m = true;
    }

    @Override // D5.d
    public void a(ReadableMap readableMap) {
        if (readableMap == null) {
            this.f3499h = 0;
            this.f3500i = 0;
            this.f3501j = 0;
            this.f3502k = 0;
            this.f3503l = null;
            this.f3504m = false;
            return;
        }
        this.f3499h = readableMap.getInt("r");
        this.f3500i = readableMap.getInt("g");
        this.f3501j = readableMap.getInt("b");
        this.f3502k = readableMap.getInt("a");
        this.f3503l = readableMap.getMap("nativeColor");
        this.f3504m = false;
        k();
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "ColorAnimatedNode[" + this.f3491d + "]: r: " + this.f3499h + "  g: " + this.f3500i + " b: " + this.f3501j + " a: " + this.f3502k;
    }

    public final int i() {
        k();
        B b10 = (B) this.f3497f.k(this.f3499h);
        B b11 = (B) this.f3497f.k(this.f3500i);
        B b12 = (B) this.f3497f.k(this.f3501j);
        B b13 = (B) this.f3497f.k(this.f3502k);
        return com.facebook.react.views.view.b.b(b10 != null ? b10.f3482f : 0.0d, b11 != null ? b11.f3482f : 0.0d, b12 != null ? b12.f3482f : 0.0d, b13 != null ? b13.f3482f : 0.0d);
    }
}
