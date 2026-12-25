package expo.modules.kotlin.views;

import com.facebook.react.bridge.ReadableMapKeySetIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements ReadableMapKeySetIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadableMapKeySetIterator f35035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L9.j f35036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35037c;

    public l(ReadableMapKeySetIterator readableMapKeySetIterator, L9.j jVar) {
        p026bb.n.g(readableMapKeySetIterator, "iterator");
        p026bb.n.g(jVar, "filter");
        this.f35035a = readableMapKeySetIterator;
        this.f35036b = jVar;
        a();
    }

    private final void a() {
        while (this.f35035a.hasNextKey()) {
            String strNextKey = this.f35035a.nextKey();
            this.f35037c = strNextKey;
            if (this.f35036b.apply(strNextKey)) {
                return;
            }
        }
        this.f35037c = null;
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public boolean hasNextKey() {
        return this.f35037c != null;
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public String nextKey() {
        String str = this.f35037c;
        p026bb.n.d(str);
        a();
        return str;
    }
}
