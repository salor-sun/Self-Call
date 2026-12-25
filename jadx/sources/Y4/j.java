package Y4;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18876a = "calendar";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f18877b = "ca";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f18878c = "numbers";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f18879d = "nu";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f18880e = "hours";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f18881f = "hc";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f18882g = "collation";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f18883h = "co";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f18884i = "colnumeric";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f18885j = "kn";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f18886k = "colcasefirst";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f18887l = "kf";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static HashMap f18888m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static HashMap f18889n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f18890o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Map f18891p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Map f18892q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Map f18893r = new f();

    class a extends HashMap {
        a() {
            put(j.f18877b, j.f18876a);
            put(j.f18879d, j.f18878c);
            put(j.f18881f, j.f18880e);
            put(j.f18883h, j.f18882g);
            put(j.f18885j, j.f18884i);
            put(j.f18887l, j.f18886k);
        }
    }

    class b extends HashMap {
        b() {
            put(j.f18876a, j.f18877b);
            put(j.f18878c, j.f18879d);
            put(j.f18880e, j.f18881f);
            put(j.f18882g, j.f18883h);
            put(j.f18884i, j.f18885j);
            put(j.f18886k, j.f18887l);
        }
    }

    class c extends HashMap {
        c() {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    }

    class d extends HashMap {
        d() {
            put("gregorian", "gregory");
        }
    }

    class e extends HashMap {
        e() {
            put("traditional", "traditio");
        }
    }

    class f extends HashMap {
        f() {
            put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
            put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
            put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
        }
    }

    public static String a(String str) {
        return f18888m.containsKey(str) ? (String) f18888m.get(str) : str;
    }

    public static String b(String str) {
        return f18889n.containsKey(str) ? (String) f18889n.get(str) : str;
    }

    public static boolean c(String str, String str2, Y4.b bVar) {
        ULocale uLocale = (ULocale) bVar.h();
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            availableNames = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            availableNames = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    public static String d(String str) {
        return !f18891p.containsKey(str) ? str : (String) f18891p.get(str);
    }

    public static String e(String str) {
        Map map = f18890o;
        return !map.containsKey(str) ? str : (String) map.get(str);
    }

    public static Object f(String str, Object obj) {
        if (str.equals("ca") && Y4.d.m(obj)) {
            return d((String) obj);
        }
        if (str.equals("nu") && Y4.d.m(obj)) {
            return g((String) obj);
        }
        if (str.equals("co") && Y4.d.m(obj)) {
            return e((String) obj);
        }
        if (str.equals("kn") && Y4.d.m(obj) && obj.equals("yes")) {
            return Y4.d.r("true");
        }
        return ((str.equals("kn") || str.equals("kf")) && Y4.d.m(obj) && obj.equals("no")) ? Y4.d.r("false") : obj;
    }

    public static String g(String str) {
        return !f18892q.containsKey(str) ? str : (String) f18892q.get(str);
    }
}
