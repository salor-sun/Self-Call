package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f26215b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f26214a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f26216c = new ArrayList();

    public v(View view) {
        this.f26215b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f26215b == vVar.f26215b && this.f26214a.equals(vVar.f26214a);
    }

    public int hashCode() {
        return (this.f26215b.hashCode() * 31) + this.f26214a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f26215b + "\n") + "    values:";
        for (String str2 : this.f26214a.keySet()) {
            str = str + "    " + str2 + ": " + this.f26214a.get(str2) + "\n";
        }
        return str;
    }
}
