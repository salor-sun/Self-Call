package B8;

import A8.AbstractC0627d;
import com.facebook.react.bridge.WritableMap;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2077d;

    public b(AbstractC0627d abstractC0627d) {
        n.g(abstractC0627d, "handler");
        this.f2074a = abstractC0627d.O();
        this.f2075b = abstractC0627d.T();
        this.f2076c = abstractC0627d.S();
        this.f2077d = abstractC0627d.Q();
    }

    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        writableMap.putInt("numberOfPointers", this.f2074a);
        writableMap.putInt("handlerTag", this.f2075b);
        writableMap.putInt("state", this.f2076c);
        writableMap.putInt("pointerType", this.f2077d);
    }
}
