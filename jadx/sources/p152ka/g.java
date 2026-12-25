package p152ka;

import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import S9.f;
import U9.r;
import android.content.Context;
import android.content.SharedPreferences;
import android.icu.util.LocaleData;
import android.icu.util.ULocale;
import android.os.Build;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.X;
import p039ca.Y;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001f¨\u0006!"}, d2 = {"Lka/g;", "LW9/c;", "<init>", "()V", "Landroid/content/Context;", "context", "LMa/D;", "z", "(Landroid/content/Context;)V", "Ljava/util/Locale;", "locale", "", "w", "(Ljava/util/Locale;)Ljava/lang/String;", "", "", "v", "(Ljava/util/Locale;)Ljava/util/Map;", "", "x", "()Ljava/util/List;", "", "A", "()Z", "t", "()Ljava/lang/String;", "u", "LW9/e;", "d", "()LW9/e;", "Lkotlin/Function0;", "Lab/a;", "observer", "expo-localization_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class g extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p012ab.a observer = new p012ab.a() { // from class: ka.f
        @Override // p012ab.a
        public final Object invoke() {
            return g.y();
        }
    };

    static final class a implements p012ab.a {
        a() {
        }

        public final void a() {
            W9.c.k(g.this, "onLocaleSettingsChanged", null, 2, null);
            W9.c.k(g.this, "onCalendarSettingsChanged", null, 2, null);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return g.this.x();
        }
    }

    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return g.this.u();
        }
    }

    public static final class d implements p012ab.a {
        public d() {
        }

        public final void a() {
            Context contextY = g.this.a().y();
            if (contextY != null) {
                g.this.z(contextY);
            }
            g gVar = g.this;
            gVar.observer = gVar.new a();
            i.f38568a.c(g.this.observer);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class e implements p012ab.a {
        public e() {
        }

        public final void a() {
            i.f38568a.a(g.this.observer);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    private final boolean A() {
        if (a().y() == null) {
            return false;
        }
        return DateFormat.is24HourFormat(a().y());
    }

    private final String t() {
        return Build.VERSION.SDK_INT >= 26 ? Calendar.getInstance().getCalendarType().toString() : "gregory";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List u() {
        return AbstractC1199u.e(O.l(v.a("calendar", t()), v.a("uses24hourClock", Boolean.valueOf(A())), v.a("firstWeekday", Integer.valueOf(Calendar.getInstance().getFirstDayOfWeek())), v.a("timeZone", Calendar.getInstance().getTimeZone().getID())));
    }

    private final Map v(Locale locale) {
        try {
            return O.l(v.a("currencyCode", Currency.getInstance(locale).getCurrencyCode()), v.a("currencySymbol", Currency.getInstance(locale).getSymbol(locale)), v.a("languageCurrencyCode", Currency.getInstance(locale).getCurrencyCode()), v.a("languageCurrencySymbol", Currency.getInstance(locale).getSymbol(locale)));
        } catch (Exception unused) {
            return O.l(v.a("currencyCode", null), v.a("currencySymbol", null), v.a("languageCurrencyCode", null), v.a("languageCurrencySymbol", null));
        }
    }

    private final String w(Locale locale) {
        if (Build.VERSION.SDK_INT < 28) {
            if (q.z(h.b(locale), "uk", false, 2, null)) {
                return "uk";
            }
            return AbstractC1199u.b0(h.e(), h.b(locale)) ? "us" : "metric";
        }
        LocaleData.MeasurementSystem measurementSystem = LocaleData.getMeasurementSystem(ULocale.forLocale(locale));
        if (n.c(measurementSystem, LocaleData.MeasurementSystem.SI)) {
            return "metric";
        }
        if (n.c(measurementSystem, LocaleData.MeasurementSystem.UK)) {
            return "uk";
        }
        return n.c(measurementSystem, LocaleData.MeasurementSystem.US) ? "us" : "metric";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List x() {
        ArrayList arrayList = new ArrayList();
        p016b1.g gVarD = p016b1.g.d();
        n.f(gVarD, "getDefault(...)");
        int iG = gVarD.g();
        for (int i10 = 0; i10 < iG; i10++) {
            try {
                Locale localeC = gVarD.c(i10);
                if (localeC != null) {
                    DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(localeC);
                    Pair pairA = v.a("languageTag", localeC.toLanguageTag());
                    Pair pairA2 = v.a("regionCode", h.b(localeC));
                    Pair pairA3 = v.a("languageRegionCode", h.a(localeC));
                    Pair pairA4 = v.a("textDirection", TextUtils.getLayoutDirectionFromLocale(localeC) == 1 ? "rtl" : "ltr");
                    Pair pairA5 = v.a("languageCode", localeC.getLanguage());
                    String script = localeC.getScript();
                    if (script.length() == 0) {
                        script = null;
                    }
                    arrayList.add(O.o(O.l(pairA, pairA2, pairA3, pairA4, pairA5, v.a("languageScriptCode", script), v.a("decimalSeparator", String.valueOf(decimalFormatSymbols.getDecimalSeparator())), v.a("digitGroupingSeparator", String.valueOf(decimalFormatSymbols.getGroupingSeparator())), v.a("measurementSystem", w(localeC)), v.a("temperatureUnit", h.d(localeC))), v(localeC)));
                }
            } catch (Exception e10) {
                Log.w("expo-localization", "Failed to get locale for index " + i10, e10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D y() {
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Context context) {
        Context contextY = a().y();
        String string = contextY != null ? contextY.getString(j.f38571b) : null;
        Context contextY2 = a().y();
        String string2 = contextY2 != null ? contextY2.getString(j.f38570a) : null;
        if (n.c(string2, "true")) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
            editorEdit.putBoolean("RCTI18nUtil_allowRTL", true);
            editorEdit.putBoolean("RCTI18nUtil_forceRTL", true);
            editorEdit.apply();
            return;
        }
        if (n.c(string, "true") || n.c(string, "false")) {
            SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
            editorEdit2.putBoolean("RCTI18nUtil_allowRTL", n.c(string, "true"));
            if (n.c(string2, "false")) {
                editorEdit2.putBoolean("RCTI18nUtil_forceRTL", false);
            }
            editorEdit2.apply();
        }
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoLocalization");
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Object.class));
            if (x10 == null) {
                x10 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x10);
            }
            dVar.s().put("getLocales", new r("getLocales", c1967bArr, x10, new b()));
            C1967b[] c1967bArr2 = new C1967b[0];
            X x11 = (X) y10.a().get(E.b(Object.class));
            if (x11 == null) {
                x11 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x11);
            }
            dVar.s().put("getCalendars", new r("getCalendars", c1967bArr2, x11, new c()));
            dVar.g("onLocaleSettingsChanged", "onCalendarSettingsChanged");
            Map mapY = dVar.y();
            f fVar = f.MODULE_CREATE;
            mapY.put(fVar, new S9.a(fVar, new d()));
            Map mapY2 = dVar.y();
            f fVar2 = f.MODULE_DESTROY;
            mapY2.put(fVar2, new S9.a(fVar2, new e()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
