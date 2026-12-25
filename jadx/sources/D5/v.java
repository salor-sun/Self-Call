package D5;

import android.view.View;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC0745b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f3576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final JavaOnlyMap f3577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private UIManager f3578j;

    public v(ReadableMap readableMap, t tVar) {
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3574f = tVar;
        this.f3575g = -1;
        this.f3577i = new JavaOnlyMap();
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        this.f3576h = new LinkedHashMap();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.f3576h.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "PropsAnimatedNode[" + this.f3491d + "] connectedViewTag: " + this.f3575g + " propNodeMapping: " + this.f3576h + " propMap: " + this.f3577i;
    }

    public final void i(int i10, UIManager uIManager) {
        if (this.f3575g == -1) {
            this.f3575g = i10;
            this.f3578j = uIManager;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node " + this.f3491d + " is already attached to a view: " + this.f3575g);
    }

    public final void j(int i10) {
        int i11 = this.f3575g;
        if (i11 == i10 || i11 == -1) {
            this.f3575g = -1;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Attempting to disconnect view that has not been connected with the given animated node: " + i10 + " but is connected to view " + this.f3575g);
    }

    public final View k() {
        Object objB;
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            UIManager uIManager = this.f3578j;
            objB = Ma.q.b(uIManager != null ? uIManager.resolveView(this.f3575g) : null);
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(Ma.r.a(th));
        }
        return (View) (Ma.q.f(objB) ? null : objB);
    }

    public final void l() {
        int i10 = this.f3575g;
        if (i10 == -1 || p176m6.a.a(i10) == 2) {
            return;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.f3577i.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            this.f3577i.putNull(readableMapKeySetIteratorKeySetIterator.nextKey());
        }
        UIManager uIManager = this.f3578j;
        if (uIManager != null) {
            uIManager.synchronouslyUpdateViewOnUIThread(this.f3575g, this.f3577i);
        }
    }

    public final void m() {
        if (this.f3575g == -1) {
            return;
        }
        for (Map.Entry entry : this.f3576h.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC0745b abstractC0745bK = this.f3574f.k(((Number) entry.getValue()).intValue());
            if (abstractC0745bK == null) {
                throw new IllegalArgumentException("Mapped property node does not exist");
            }
            if (abstractC0745bK instanceof x) {
                ((x) abstractC0745bK).i(this.f3577i);
            } else if (abstractC0745bK instanceof B) {
                B b10 = (B) abstractC0745bK;
                Object objK = b10.k();
                if (objK instanceof Integer) {
                    this.f3577i.putInt(str, ((Number) objK).intValue());
                } else if (objK instanceof String) {
                    this.f3577i.putString(str, (String) objK);
                } else {
                    this.f3577i.putDouble(str, b10.l());
                }
            } else if (abstractC0745bK instanceof f) {
                this.f3577i.putInt(str, ((f) abstractC0745bK).i());
            } else {
                if (!(abstractC0745bK instanceof u)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + abstractC0745bK.getClass());
                }
                ((u) abstractC0745bK).i(str, this.f3577i);
            }
        }
        UIManager uIManager = this.f3578j;
        if (uIManager != null) {
            uIManager.synchronouslyUpdateViewOnUIThread(this.f3575g, this.f3577i);
        }
    }
}
