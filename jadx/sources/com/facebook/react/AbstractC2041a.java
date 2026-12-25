package com.facebook.react;

import Ma.InterfaceC1149a;
import Na.AbstractC1199u;
import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.facebook.react.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2041a implements P {

    /* JADX INFO: renamed from: com.facebook.react.a$a, reason: collision with other inner class name */
    private final class C0395a implements Provider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactApplicationContext f29178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2041a f29179c;

        public C0395a(AbstractC2041a abstractC2041a, String str, ReactApplicationContext reactApplicationContext) {
            p026bb.n.g(str, "name");
            p026bb.n.g(reactApplicationContext, "reactContext");
            this.f29179c = abstractC2041a;
            this.f29177a = str;
            this.f29178b = reactApplicationContext;
        }

        @Override // javax.inject.Provider
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NativeModule get() {
            return this.f29179c.getModule(this.f29177a, this.f29178b);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.a$b */
    public static final class b implements Iterable, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Iterator f29180q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AbstractC2041a f29181r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29182s;

        public b(Iterator it, AbstractC2041a abstractC2041a, ReactApplicationContext reactApplicationContext) {
            this.f29180q = it;
            this.f29181r = abstractC2041a;
            this.f29182s = reactApplicationContext;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new c(this.f29180q, this.f29181r, this.f29182s);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.a$c */
    public static final class c implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Map.Entry f29183q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Iterator f29184r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ AbstractC2041a f29185s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29186t;

        c(Iterator it, AbstractC2041a abstractC2041a, ReactApplicationContext reactApplicationContext) {
            this.f29184r = it;
            this.f29185s = abstractC2041a;
            this.f29186t = reactApplicationContext;
        }

        private final void a() {
            while (this.f29184r.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f29184r.next();
                ReactModuleInfo reactModuleInfo = (ReactModuleInfo) entry.getValue();
                if (!Q5.i.e() || !reactModuleInfo.d()) {
                    this.f29183q = entry;
                    return;
                }
            }
            this.f29183q = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ModuleHolder next() {
            if (this.f29183q == null) {
                a();
            }
            Map.Entry entry = this.f29183q;
            if (entry == null) {
                throw new NoSuchElementException("ModuleHolder not found");
            }
            a();
            return new ModuleHolder((ReactModuleInfo) entry.getValue(), new C0395a(this.f29185s, (String) entry.getKey(), this.f29186t));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f29183q == null) {
                a();
            }
            return this.f29183q != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // com.facebook.react.P
    @InterfaceC1149a
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        throw new UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
    }

    @Override // com.facebook.react.P
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        List<ModuleSpec> viewManagers = getViewManagers(reactApplicationContext);
        if (viewManagers == null || viewManagers.isEmpty()) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ModuleSpec> it = viewManagers.iterator();
        while (it.hasNext()) {
            Object obj = it.next().provider().get();
            p026bb.n.e(obj, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<*, *>");
            arrayList.add((ViewManager) obj);
        }
        return arrayList;
    }

    public abstract NativeModule getModule(String str, ReactApplicationContext reactApplicationContext);

    public final Iterable<ModuleHolder> getNativeModuleIterator$ReactAndroid_release(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        return new b(getReactModuleInfoProvider().a().entrySet().iterator(), this, reactApplicationContext);
    }

    public abstract U5.a getReactModuleInfoProvider();

    protected List<ModuleSpec> getViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.l();
    }
}
