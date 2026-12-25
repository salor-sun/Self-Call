.class public interface abstract Lo0/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li0/M;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/n0$a;,
        Lo0/n0$b;
    }
.end annotation


# static fields
.field public static final l:Lo0/n0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lo0/n0$a;->a:Lo0/n0$a;

    .line 2
    .line 3
    sput-object v0, Lo0/n0;->l:Lo0/n0$a;

    .line 4
    .line 5
    return-void
.end method

.method public static synthetic d(Lo0/n0;Lo0/I;ZZILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p5, :cond_2

    .line 2
    .line 3
    and-int/lit8 p5, p4, 0x2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p5, :cond_0

    .line 7
    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 10
    .line 11
    if-eqz p4, :cond_1

    .line 12
    .line 13
    move p3, v0

    .line 14
    :cond_1
    invoke-interface {p0, p1, p2, p3}, Lo0/n0;->h(Lo0/I;ZZ)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: onRequestRelayout"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static synthetic p(Lo0/n0;Lo0/I;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2}, Lo0/n0;->k(Lo0/I;Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public static synthetic r(Lo0/n0;Lo0/I;ZZZILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p6, :cond_3

    .line 2
    .line 3
    and-int/lit8 p6, p5, 0x2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 7
    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 10
    .line 11
    if-eqz p6, :cond_1

    .line 12
    .line 13
    move p3, v0

    .line 14
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 15
    .line 16
    if-eqz p5, :cond_2

    .line 17
    .line 18
    const/4 p4, 0x1

    .line 19
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, Lo0/n0;->i(Lo0/I;ZZZ)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 24
    .line 25
    const-string p1, "Super calls with default arguments not supported in this target, function: onRequestMeasure"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0
.end method

.method public static synthetic v(Lo0/n0;Lkotlin/jvm/functions/Function2;Lab/a;Ld0/c;ILjava/lang/Object;)Lo0/m0;
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Lo0/n0;->F(Lkotlin/jvm/functions/Function2;Lab/a;Ld0/c;)Lo0/m0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: createLayer"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic y(Lo0/n0;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    and-int/2addr p2, p3

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    move p1, p3

    .line 8
    :cond_0
    invoke-interface {p0, p1}, Lo0/n0;->c(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: measureAndLayout"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method


# virtual methods
.method public abstract C()V
.end method

.method public abstract D()V
.end method

.method public abstract F(Lkotlin/jvm/functions/Function2;Lab/a;Ld0/c;)Lo0/m0;
.end method

.method public abstract G(Lab/a;)V
.end method

.method public abstract c(Z)V
.end method

.method public abstract f(Lo0/I;I)V
.end method

.method public abstract g(J)J
.end method

.method public abstract getAccessibilityManager()Landroidx/compose/ui/platform/i;
.end method

.method public abstract getAutofill()LU/k;
.end method

.method public abstract getAutofillManager()LU/G;
.end method

.method public abstract getAutofillTree()LU/H;
.end method

.method public abstract getClipboard()Landroidx/compose/ui/platform/m0;
.end method

.method public abstract getClipboardManager()Landroidx/compose/ui/platform/n0;
.end method

.method public abstract getCoroutineContext()LQa/i;
.end method

.method public abstract getDensity()LK0/d;
.end method

.method public abstract getDragAndDropManager()LW/c;
.end method

.method public abstract getFocusOwner()LY/j;
.end method

.method public abstract getFontFamilyResolver()LB0/h$b;
.end method

.method public abstract getFontLoader()LB0/g;
.end method

.method public abstract getGraphicsContext()La0/f0;
.end method

.method public abstract getHapticFeedBack()Le0/a;
.end method

.method public abstract getInputModeManager()Lf0/b;
.end method

.method public abstract getLayoutDirection()LK0/t;
.end method

.method public abstract getOutOfFrameExecutor()Lo0/l0;
.end method

.method public abstract getPlacementScope()Landroidx/compose/ui/layout/m$a;
.end method

.method public abstract getPointerIconService()Li0/z;
.end method

.method public abstract getRectManager()Lw0/b;
.end method

.method public abstract getRoot()Lo0/I;
.end method

.method public abstract getSemanticsOwner()Lv0/v;
.end method

.method public abstract getSharedDrawScope()Lo0/K;
.end method

.method public abstract getShowLayoutBounds()Z
.end method

.method public abstract getSnapshotObserver()Lo0/p0;
.end method

.method public abstract getSoftwareKeyboardController()Landroidx/compose/ui/platform/W0;
.end method

.method public abstract getTextInputService()LC0/I;
.end method

.method public abstract getTextToolbar()Landroidx/compose/ui/platform/Y0;
.end method

.method public abstract getViewConfiguration()Landroidx/compose/ui/platform/d1;
.end method

.method public abstract getWindowInfo()Landroidx/compose/ui/platform/h1;
.end method

.method public abstract h(Lo0/I;ZZ)V
.end method

.method public abstract i(Lo0/I;ZZZ)V
.end method

.method public abstract k(Lo0/I;Z)V
.end method

.method public abstract m(Lo0/I;)V
.end method

.method public abstract n(Lo0/I;)V
.end method

.method public abstract o(Lo0/I;)V
.end method

.method public abstract q(Lo0/I;)V
.end method

.method public abstract setShowLayoutBounds(Z)V
.end method

.method public abstract t(Lo0/I;I)V
.end method

.method public abstract u(Lo0/I;)V
.end method

.method public abstract w(F)V
.end method

.method public abstract x(Lo0/I;)V
.end method
