package Jb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f7918a = new F();

    private F() {
    }

    private final String c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(String str) {
        p026bb.n.g(str, "it");
        return f7918a.c(str);
    }

    public final String[] b(String... strArr) {
        p026bb.n.g(strArr, "signatures");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Set d(String str, String... strArr) {
        p026bb.n.g(str, "internalName");
        p026bb.n.g(strArr, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + '.' + str2);
        }
        return linkedHashSet;
    }

    public final Set e(String str, String... strArr) {
        p026bb.n.g(str, "name");
        p026bb.n.g(strArr, "signatures");
        return d(h(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final Set f(String str, String... strArr) {
        p026bb.n.g(str, "name");
        p026bb.n.g(strArr, "signatures");
        return d(i(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final String g(String str) {
        p026bb.n.g(str, "name");
        return "java/util/function/" + str;
    }

    public final String h(String str) {
        p026bb.n.g(str, "name");
        return "java/lang/" + str;
    }

    public final String i(String str) {
        p026bb.n.g(str, "name");
        return "java/util/" + str;
    }

    public final String j(String str) {
        p026bb.n.g(str, "name");
        return "java/util/concurrent/atomic/" + str;
    }

    public final String k(String str, List list, String str2) {
        p026bb.n.g(str, "name");
        p026bb.n.g(list, "parameters");
        p026bb.n.g(str2, "ret");
        return str + '(' + AbstractC1199u.t0(list, "", null, null, 0, null, E.f7917q, 30, null) + ')' + c(str2);
    }

    public final String m(String str, String str2) {
        p026bb.n.g(str, "internalName");
        p026bb.n.g(str2, "jvmDescriptor");
        return str + '.' + str2;
    }
}
