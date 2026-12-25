package L9;

import android.util.Log;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8610a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f8611b = Ma.j.b(new p012ab.a() { // from class: L9.h
        @Override // p012ab.a
        public final Object invoke() {
            return i.c();
        }
    });

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return (r) i.f8611b.getValue();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r c() {
        try {
            Object objNewInstance = R8.d.class.getConstructor(null).newInstance(null);
            p026bb.n.e(objNewInstance, "null cannot be cast to non-null type expo.modules.kotlin.ModulesProvider");
            return (r) objNewInstance;
        } catch (Exception e10) {
            Log.e("ExpoModulesHelper", "Couldn't get expo modules list.", e10);
            return null;
        }
    }
}
