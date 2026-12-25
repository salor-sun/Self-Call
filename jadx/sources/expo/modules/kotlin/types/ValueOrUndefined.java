package expo.modules.kotlin.types;

import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u0004\u0005\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/kotlin/types/ValueOrUndefined;", "T", "", "a", "c", "b", "Lexpo/modules/kotlin/types/ValueOrUndefined$b;", "Lexpo/modules/kotlin/types/ValueOrUndefined$c;", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public interface ValueOrUndefined<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f35017a;

    /* JADX INFO: renamed from: expo.modules.kotlin.types.ValueOrUndefined$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f35017a = new Companion();

        private Companion() {
        }

        public final Object getUndefined() {
            return b.f35018b;
        }
    }

    public static final class b implements ValueOrUndefined {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35018b = new b();

        private b() {
        }
    }

    public static final class c implements ValueOrUndefined {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f35019b;

        public c(Object obj) {
            this.f35019b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && n.c(this.f35019b, ((c) obj).f35019b);
        }

        public int hashCode() {
            Object obj = this.f35019b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Value(value=" + this.f35019b + ")";
        }
    }

    static Object getUndefined() {
        return INSTANCE.getUndefined();
    }
}
