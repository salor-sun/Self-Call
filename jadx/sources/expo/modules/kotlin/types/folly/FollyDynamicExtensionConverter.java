package expo.modules.kotlin.types.folly;

import android.util.ArrayMap;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p054da.a;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;", "", "<init>", "()V", "a", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class FollyDynamicExtensionConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ArrayMap f35022b = new ArrayMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f35023c;

    /* JADX INFO: renamed from: expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Object get(String str) {
            String strSubstring;
            n.g(str, "payload");
            if (!q.N(str, "__expo_dynamic_extension__#", false, 2, null)) {
                throw new a();
            }
            strSubstring = str.substring(27);
            n.f(strSubstring, "substring(...)");
            return FollyDynamicExtensionConverter.f35022b.remove(Integer.valueOf(Integer.parseInt(strSubstring)));
        }

        public final synchronized String put(Object obj) {
            int i10;
            n.g(obj, "any");
            i10 = FollyDynamicExtensionConverter.f35023c;
            FollyDynamicExtensionConverter.f35023c = i10 + 1;
            FollyDynamicExtensionConverter.f35022b.put(Integer.valueOf(i10), obj);
            return "__expo_dynamic_extension__#" + i10;
        }

        private Companion() {
        }
    }

    public static final synchronized Object get(String str) {
        return INSTANCE.get(str);
    }

    public static final synchronized String put(Object obj) {
        return INSTANCE.put(obj);
    }
}
