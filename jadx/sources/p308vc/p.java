package p308vc;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p111hb.f;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    /* JADX INFO: Access modifiers changed from: private */
    public static final l d(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new m(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l e(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new m(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f f(MatchResult matchResult, int i10) {
        return g.q(matchResult.start(i10), matchResult.end(i10));
    }
}
