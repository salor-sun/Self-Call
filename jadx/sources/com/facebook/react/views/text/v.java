package com.facebook.react.views.text;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30818a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.UPPERCASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.LOWERCASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.CAPITALIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30818a = iArr;
        }
    }

    public static final String a(String str, u uVar) {
        p026bb.n.g(str, "<this>");
        int i10 = uVar == null ? -1 : a.f30818a[uVar.ordinal()];
        if (i10 == 1) {
            Locale locale = Locale.getDefault();
            p026bb.n.f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            p026bb.n.f(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i10 == 2) {
            Locale locale2 = Locale.getDefault();
            p026bb.n.f(locale2, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale2);
            p026bb.n.f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        if (i10 != 3) {
            return str;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str);
        StringBuilder sb2 = new StringBuilder(str.length());
        int iFirst = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i11 = next;
            int i12 = iFirst;
            iFirst = i11;
            if (iFirst == -1) {
                String string = sb2.toString();
                p026bb.n.d(string);
                return string;
            }
            String strSubstring = str.substring(i12, iFirst);
            p026bb.n.f(strSubstring, "substring(...)");
            if (strSubstring.length() > 0) {
                char upperCase2 = Character.toUpperCase(strSubstring.charAt(0));
                String strSubstring2 = strSubstring.substring(1);
                p026bb.n.f(strSubstring2, "substring(...)");
                strSubstring = upperCase2 + strSubstring2;
            }
            sb2.append(strSubstring);
            next = wordInstance.next();
        }
    }
}
