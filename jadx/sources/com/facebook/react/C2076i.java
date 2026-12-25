package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2076i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f29575c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f29576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f29577b;

    /* JADX INFO: renamed from: com.facebook.react.i$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("NativeModuleRegistryBuilder", G5.a.ERROR);
    }

    public C2076i(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        this.f29576a = reactApplicationContext;
        this.f29577b = new HashMap();
    }

    public final NativeModuleRegistry a() {
        return new NativeModuleRegistry(this.f29576a, this.f29577b);
    }

    public final void b(P p10) {
        p026bb.n.g(p10, "reactPackage");
        for (ModuleHolder moduleHolder : p10 instanceof AbstractC2041a ? ((AbstractC2041a) p10).getNativeModuleIterator$ReactAndroid_release(this.f29576a) : Q.f29143a.a(p10, this.f29576a)) {
            String name = moduleHolder.getName();
            ModuleHolder moduleHolder2 = (ModuleHolder) this.f29577b.get(name);
            if (moduleHolder2 != null && !moduleHolder.getCanOverrideExistingModule()) {
                throw new IllegalStateException(("\nNative module " + name + " tried to override " + moduleHolder2.getClassName() + ".\n\nCheck the getPackages() method in MainApplication.java, it might be that module is being created twice.\nIf this was your intention, set canOverrideExistingModule=true. This error may also be present if the\npackage is present only once in getPackages() but is also automatically added later during build time\nby autolinking. Try removing the existing entry and rebuild.\n").toString());
            }
            this.f29577b.put(name, moduleHolder);
        }
    }
}
