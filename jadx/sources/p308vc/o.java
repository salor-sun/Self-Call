package p308vc;

import Na.AbstractC1199u;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Serializable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f44847r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Pattern f44848q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public o(Pattern pattern) {
        n.g(pattern, "nativePattern");
        this.f44848q = pattern;
    }

    public static /* synthetic */ l b(o oVar, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return oVar.a(charSequence, i10);
    }

    public final l a(CharSequence charSequence, int i10) {
        n.g(charSequence, "input");
        Matcher matcher = this.f44848q.matcher(charSequence);
        n.f(matcher, "matcher(...)");
        return p.d(matcher, i10, charSequence);
    }

    public final l c(CharSequence charSequence) {
        n.g(charSequence, "input");
        Matcher matcher = this.f44848q.matcher(charSequence);
        n.f(matcher, "matcher(...)");
        return p.e(matcher, charSequence);
    }

    public final boolean d(CharSequence charSequence) {
        n.g(charSequence, "input");
        return this.f44848q.matcher(charSequence).matches();
    }

    public final String e(CharSequence charSequence, String str) {
        n.g(charSequence, "input");
        n.g(str, "replacement");
        String strReplaceAll = this.f44848q.matcher(charSequence).replaceAll(str);
        n.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List f(CharSequence charSequence, int i10) {
        n.g(charSequence, "input");
        E.E0(i10);
        Matcher matcher = this.f44848q.matcher(charSequence);
        if (i10 == 1 || !matcher.find()) {
            return AbstractC1199u.e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i10 > 0 ? g.i(i10, 10) : 10);
        int i11 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i11 >= 0 && arrayList.size() == i11) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.f44848q.toString();
        n.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String str) {
        n.g(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        n.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
