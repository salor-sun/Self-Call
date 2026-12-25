package expo.modules.quickactions;

import Z9.c;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.swmansion.reanimated.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fBA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u0012\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0016\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0018\u0010\u0011R.\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u0012\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lexpo/modules/quickactions/ActionObject;", "LZ9/c;", "", "id", "title", "subtitle", "icon", "", "", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getId$annotations", "()V", "getTitle", "getTitle$annotations", "getSubtitle", "getSubtitle$annotations", "getIcon", "getIcon$annotations", "Ljava/util/Map;", "getParams", "()Ljava/util/Map;", "getParams$annotations", "Companion", "a", "expo-quick-actions_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ActionObject implements c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String icon;
    private final String id;
    private final Map<String, Object> params;
    private final String subtitle;
    private final String title;

    /* JADX INFO: renamed from: expo.modules.quickactions.ActionObject$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map a(PersistableBundle persistableBundle) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setKeySet = persistableBundle.keySet();
            n.f(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Object obj = persistableBundle.get(str);
                if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof String) || (obj instanceof Boolean)) {
                    linkedHashMap.put(str, obj);
                }
            }
            if (linkedHashMap.isEmpty()) {
                return null;
            }
            return linkedHashMap;
        }

        public final ActionObject b(PersistableBundle persistableBundle) {
            n.g(persistableBundle, "bundle");
            String string = persistableBundle.getString("id", "");
            String string2 = persistableBundle.getString("title", "");
            String string3 = persistableBundle.getString("subtitle");
            String string4 = persistableBundle.getString("icon");
            PersistableBundle persistableBundle2 = persistableBundle.getPersistableBundle("params");
            Map mapA = persistableBundle2 != null ? ActionObject.INSTANCE.a(persistableBundle2) : null;
            n.d(string);
            n.d(string2);
            return new ActionObject(string, string2, string3, string4, mapA);
        }

        private Companion() {
        }
    }

    public ActionObject(String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        n.g(str, "id");
        n.g(str2, "title");
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.icon = str4;
        this.params = map;
    }

    @Z9.b
    public static /* synthetic */ void getIcon$annotations() {
    }

    @Z9.b
    public static /* synthetic */ void getId$annotations() {
    }

    @Z9.b
    public static /* synthetic */ void getParams$annotations() {
    }

    @Z9.b
    public static /* synthetic */ void getSubtitle$annotations() {
    }

    @Z9.b
    public static /* synthetic */ void getTitle$annotations() {
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.id);
        bundle.putString("title", this.title);
        bundle.putString("subtitle", this.subtitle);
        bundle.putString("icon", this.icon);
        Map<String, Object> map = this.params;
        if (map != null) {
            bundle.putBundle("params", Ea.n.b(map));
        }
        return bundle;
    }
}
