package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f29143a = new Q();

    public static final class a implements Iterable, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f29144q;

        public a(List list) {
            this.f29144q = list;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.f29144q);
        }
    }

    public static final class b implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f29145q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ List f29146r;

        b(List list) {
            this.f29146r = list;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ModuleHolder next() {
            List list = this.f29146r;
            int i10 = this.f29145q;
            this.f29145q = i10 + 1;
            return new ModuleHolder((NativeModule) list.get(i10));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29145q < this.f29146r.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private Q() {
    }

    public final Iterable a(P p10, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(p10, "reactPackage");
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        p146k4.a.b("ReactNative", p10.getClass().getSimpleName() + " is not a LazyReactPackage, falling back to old version.");
        return new a(p10.createNativeModules(reactApplicationContext));
    }
}
