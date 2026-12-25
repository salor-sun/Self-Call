package p150k8;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements p150k8.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f38483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f38484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f38485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f38486t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f38487u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f38488v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f38489w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ b[] f38490x;

    final enum a extends b {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p150k8.c
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f38483q = aVar;
        b bVar = new b("UPPER_CAMEL_CASE", 1) { // from class: k8.b.b
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.g(field.getName());
            }
        };
        f38484r = bVar;
        b bVar2 = new b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: k8.b.c
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.g(b.f(field.getName(), ' '));
            }
        };
        f38485s = bVar2;
        b bVar3 = new b("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: k8.b.d
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.f(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f38486t = bVar3;
        b bVar4 = new b("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: k8.b.e
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.f(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f38487u = bVar4;
        b bVar5 = new b("LOWER_CASE_WITH_DASHES", 5) { // from class: k8.b.f
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.f(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f38488v = bVar5;
        b bVar6 = new b("LOWER_CASE_WITH_DOTS", 6) { // from class: k8.b.g
            {
                a aVar2 = null;
            }

            @Override // p150k8.c
            public String a(Field field) {
                return b.f(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f38489w = bVar6;
        f38490x = new b[]{aVar, bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
    }

    private b(String str, int i10) {
        super(str, i10);
    }

    static String f(String str, char c10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c10);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    static String g(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i10 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
            }
        }
        return str;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f38490x.clone();
    }

    /* synthetic */ b(String str, int i10, a aVar) {
        this(str, i10);
    }
}
