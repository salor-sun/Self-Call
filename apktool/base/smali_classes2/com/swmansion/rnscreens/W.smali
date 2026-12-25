.class public final Lcom/swmansion/rnscreens/W;
.super Lcom/swmansion/rnscreens/e;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/U;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/W$a;,
        Lcom/swmansion/rnscreens/W$b;
    }
.end annotation


# static fields
.field public static final T:Lcom/swmansion/rnscreens/W$a;


# instance fields
.field private A:Z

.field private B:Ljava/lang/String;

.field private C:I

.field private D:Ljava/lang/String;

.field private E:Ljava/lang/String;

.field private F:F

.field private G:I

.field private H:Ljava/lang/Integer;

.field private I:Z

.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:I

.field private O:Z

.field private final P:I

.field private final Q:I

.field private final R:Landroid/view/View$OnClickListener;

.field private S:Z

.field private final w:Lcom/facebook/react/uimanager/U;

.field private final x:Ljava/util/ArrayList;

.field private final y:Lcom/swmansion/rnscreens/d;

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/rnscreens/W$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/rnscreens/W$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/swmansion/rnscreens/W;->T:Lcom/swmansion/rnscreens/W$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v0, Lcom/swmansion/rnscreens/o;

    invoke-direct {v0}, Lcom/swmansion/rnscreens/o;-><init>()V

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/W;-><init>(Landroid/content/Context;Lcom/facebook/react/uimanager/U;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/react/uimanager/U;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pointerEventsImpl"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/e;-><init>(Landroid/content/Context;)V

    .line 2
    iput-object p2, p0, Lcom/swmansion/rnscreens/W;->w:Lcom/facebook/react/uimanager/U;

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    const/4 v0, 0x3

    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    const/4 p2, 0x1

    .line 4
    iput-boolean p2, p0, Lcom/swmansion/rnscreens/W;->M:Z

    .line 5
    new-instance v0, Lcom/swmansion/rnscreens/V;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/V;-><init>(Lcom/swmansion/rnscreens/W;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/W;->R:Landroid/view/View$OnClickListener;

    const/16 v0, 0x8

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    new-instance v0, Lcom/swmansion/rnscreens/d;

    invoke-direct {v0, p1, p0}, Lcom/swmansion/rnscreens/d;-><init>(Landroid/content/Context;Lcom/swmansion/rnscreens/W;)V

    .line 8
    iput-object v0, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 9
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStart()I

    move-result v1

    iput v1, p0, Lcom/swmansion/rnscreens/W;->P:I

    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStartWithNavigation()I

    move-result v1

    iput v1, p0, Lcom/swmansion/rnscreens/W;->Q:I

    .line 11
    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const v2, 0x1010433

    invoke-virtual {p1, v2, v1, p2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 13
    iget p1, v1, Landroid/util/TypedValue;->data:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_0
    const/4 p1, 0x0

    .line 14
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    return-void
.end method

.method public static synthetic c(Lcom/swmansion/rnscreens/W;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/rnscreens/W;->e(Lcom/swmansion/rnscreens/W;Landroid/view/View;)V

    return-void
.end method

.method private static final e(Lcom/swmansion/rnscreens/W;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_3

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->getScreenStack()Lcom/swmansion/rnscreens/L;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/L;->getRootScreen()Lcom/swmansion/rnscreens/s;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/z;->f()Lcom/swmansion/rnscreens/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/fragment/app/i;->U()Landroidx/fragment/app/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of p1, p0, Lcom/swmansion/rnscreens/T;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    check-cast p0, Lcom/swmansion/rnscreens/T;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/z;->f()Lcom/swmansion/rnscreens/s;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getNativeBackButtonDismissalEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/T;->u2()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/z;->Y1()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/z;->f()Lcom/swmansion/rnscreens/s;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/s;->getNativeBackButtonDismissalEnabled()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/T;->u2()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/z;->Y1()V

    .line 70
    .line 71
    .line 72
    :cond_3
    return-void
.end method

.method private final getScreen()Lcom/swmansion/rnscreens/s;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/swmansion/rnscreens/s;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/swmansion/rnscreens/s;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method private final getScreenStack()Lcom/swmansion/rnscreens/L;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->getScreen()Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getContainer()Lcom/swmansion/rnscreens/u;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    instance-of v2, v0, Lcom/swmansion/rnscreens/L;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    check-cast v0, Lcom/swmansion/rnscreens/L;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    return-object v1
.end method

.method private final j()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/W;->K:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->getScreen()Lcom/swmansion/rnscreens/s;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->l()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method


# virtual methods
.method public final d(Lcom/swmansion/rnscreens/Y;I)V
    .locals 1

    .line 1
    const-string v0, "child"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->j()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/W;->K:Z

    .line 3
    .line 4
    return-void
.end method

.method public final g(I)Lcom/swmansion/rnscreens/Y;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "get(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Lcom/swmansion/rnscreens/Y;

    .line 13
    .line 14
    return-object p1
.end method

.method public final getConfigSubviewsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getPointerEvents()Lcom/facebook/react/uimanager/K;
    .locals 1

    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->w:Lcom/facebook/react/uimanager/U;

    invoke-interface {v0}, Lcom/facebook/react/uimanager/U;->getPointerEvents()Lcom/facebook/react/uimanager/K;

    move-result-object v0

    return-object v0
.end method

.method public final getPreferredContentInsetEnd()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/rnscreens/W;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public final getPreferredContentInsetStart()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/rnscreens/W;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public final getPreferredContentInsetStartWithNavigation()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/W;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/swmansion/rnscreens/W;->Q:I

    .line 8
    .line 9
    return v0
.end method

.method public final getScreenFragment()Lcom/swmansion/rnscreens/T;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/swmansion/rnscreens/s;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/swmansion/rnscreens/s;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getFragment()Landroidx/fragment/app/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Lcom/swmansion/rnscreens/T;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lcom/swmansion/rnscreens/T;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public final getToolbar()Lcom/swmansion/rnscreens/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/W;->z:Z

    .line 2
    .line 3
    return v0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/W;->M:Z

    .line 2
    .line 3
    return v0
.end method

.method public final k(Landroidx/appcompat/widget/Toolbar;Z)V
    .locals 4

    .line 1
    const-string v0, "toolbar"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetStart()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/2addr p2, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetStart()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    :goto_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    move-object v2, v1

    .line 54
    check-cast v2, Lcom/swmansion/rnscreens/Y;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/Y;->getType()Lcom/swmansion/rnscreens/Y$a;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    sget-object v3, Lcom/swmansion/rnscreens/Y$a;->q:Lcom/swmansion/rnscreens/Y$a;

    .line 61
    .line 62
    if-ne v2, v3, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 v1, 0x0

    .line 66
    :goto_1
    check-cast v1, Lcom/swmansion/rnscreens/Y;

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    :cond_4
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetEnd()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    add-int/2addr v0, v1

    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-virtual {p0, v1, p1, p2, v0}, Lcom/swmansion/rnscreens/e;->a(IIII)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final l()V
    .locals 11

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->getScreenStack()Lcom/swmansion/rnscreens/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/L;->getTopScreen()Lcom/swmansion/rnscreens/s;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    move v0, v2

    .line 27
    :goto_1
    iget-boolean v3, p0, Lcom/swmansion/rnscreens/W;->O:Z

    .line 28
    .line 29
    if-eqz v3, :cond_20

    .line 30
    .line 31
    if-eqz v0, :cond_20

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/W;->K:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    goto/16 :goto_b

    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0}, Landroidx/fragment/app/i;->B()Landroidx/fragment/app/j;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    move-object v0, v3

    .line 52
    :goto_2
    check-cast v0, Landroidx/appcompat/app/c;

    .line 53
    .line 54
    if-nez v0, :cond_4

    .line 55
    .line 56
    goto/16 :goto_b

    .line 57
    .line 58
    :cond_4
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->E:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v4, :cond_6

    .line 61
    .line 62
    const-string v5, "rtl"

    .line 63
    .line 64
    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 71
    .line 72
    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutDirection(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->E:Ljava/lang/String;

    .line 77
    .line 78
    const-string v5, "ltr"

    .line 79
    .line 80
    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_6

    .line 85
    .line 86
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 87
    .line 88
    invoke-virtual {v4, v1}, Landroid/view/View;->setLayoutDirection(I)V

    .line 89
    .line 90
    .line 91
    :cond_6
    :goto_3
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->getScreen()Lcom/swmansion/rnscreens/s;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    if-eqz v4, :cond_9

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    instance-of v5, v5, Lcom/facebook/react/bridge/ReactContext;

    .line 102
    .line 103
    if-eqz v5, :cond_7

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const-string v6, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    .line 110
    .line 111
    invoke-static {v5, v6}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    check-cast v5, Lcom/facebook/react/bridge/ReactContext;

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_7
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/s;->getFragmentWrapper()Lcom/swmansion/rnscreens/A;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    if-eqz v5, :cond_8

    .line 122
    .line 123
    invoke-interface {v5}, Lcom/swmansion/rnscreens/A;->q()Lcom/facebook/react/bridge/ReactContext;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    goto :goto_4

    .line 128
    :cond_8
    move-object v5, v3

    .line 129
    :goto_4
    sget-object v6, Lcom/swmansion/rnscreens/d0;->a:Lcom/swmansion/rnscreens/d0;

    .line 130
    .line 131
    invoke-virtual {v6, v4, v0, v5}, Lcom/swmansion/rnscreens/d0;->x(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 132
    .line 133
    .line 134
    :cond_9
    iget-boolean v4, p0, Lcom/swmansion/rnscreens/W;->z:Z

    .line 135
    .line 136
    if-eqz v4, :cond_a

    .line 137
    .line 138
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_20

    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_20

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/T;->H2()V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_a
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 157
    .line 158
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    if-nez v4, :cond_b

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    if-eqz v4, :cond_b

    .line 169
    .line 170
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 171
    .line 172
    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/T;->N2(Landroidx/appcompat/widget/Toolbar;)V

    .line 173
    .line 174
    .line 175
    :cond_b
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 176
    .line 177
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/c;->x0(Landroidx/appcompat/widget/Toolbar;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Landroidx/appcompat/app/c;->o0()Landroidx/appcompat/app/a;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    if-eqz v0, :cond_1f

    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    if-eqz v4, :cond_c

    .line 191
    .line 192
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/T;->s2()Z

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    if-ne v4, v2, :cond_c

    .line 197
    .line 198
    iget-boolean v4, p0, Lcom/swmansion/rnscreens/W;->I:Z

    .line 199
    .line 200
    if-nez v4, :cond_c

    .line 201
    .line 202
    move v4, v2

    .line 203
    goto :goto_5

    .line 204
    :cond_c
    move v4, v1

    .line 205
    :goto_5
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/a;->r(Z)V

    .line 206
    .line 207
    .line 208
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->B:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/a;->u(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->B:Ljava/lang/String;

    .line 214
    .line 215
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-eqz v4, :cond_d

    .line 220
    .line 221
    iput-boolean v2, p0, Lcom/swmansion/rnscreens/W;->S:Z

    .line 222
    .line 223
    :cond_d
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 224
    .line 225
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/d;->X()V

    .line 226
    .line 227
    .line 228
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 229
    .line 230
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->R:Landroid/view/View$OnClickListener;

    .line 231
    .line 232
    invoke-virtual {v4, v5}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    if-eqz v4, :cond_e

    .line 240
    .line 241
    iget-boolean v5, p0, Lcom/swmansion/rnscreens/W;->J:Z

    .line 242
    .line 243
    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/T;->O2(Z)V

    .line 244
    .line 245
    .line 246
    :cond_e
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->getScreenFragment()Lcom/swmansion/rnscreens/T;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    if-eqz v4, :cond_f

    .line 251
    .line 252
    iget-boolean v5, p0, Lcom/swmansion/rnscreens/W;->A:Z

    .line 253
    .line 254
    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/T;->P2(Z)V

    .line 255
    .line 256
    .line 257
    :cond_f
    sget-object v4, Lcom/swmansion/rnscreens/W;->T:Lcom/swmansion/rnscreens/W$a;

    .line 258
    .line 259
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 260
    .line 261
    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/W$a;->a(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    iget v5, p0, Lcom/swmansion/rnscreens/W;->C:I

    .line 266
    .line 267
    if-eqz v5, :cond_10

    .line 268
    .line 269
    iget-object v6, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 270
    .line 271
    invoke-virtual {v6, v5}, Landroidx/appcompat/widget/Toolbar;->setTitleTextColor(I)V

    .line 272
    .line 273
    .line 274
    :cond_10
    if-eqz v4, :cond_13

    .line 275
    .line 276
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->D:Ljava/lang/String;

    .line 277
    .line 278
    if-nez v5, :cond_11

    .line 279
    .line 280
    iget v6, p0, Lcom/swmansion/rnscreens/W;->G:I

    .line 281
    .line 282
    if-lez v6, :cond_12

    .line 283
    .line 284
    :cond_11
    iget v6, p0, Lcom/swmansion/rnscreens/W;->G:I

    .line 285
    .line 286
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    invoke-virtual {v7}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    const-string v8, "getAssets(...)"

    .line 295
    .line 296
    invoke-static {v7, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    invoke-static {v3, v1, v6, v5, v7}, Lcom/facebook/react/views/text/p;->a(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 304
    .line 305
    .line 306
    :cond_12
    iget v5, p0, Lcom/swmansion/rnscreens/W;->F:F

    .line 307
    .line 308
    const/4 v6, 0x0

    .line 309
    cmpl-float v6, v5, v6

    .line 310
    .line 311
    if-lez v6, :cond_13

    .line 312
    .line 313
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 314
    .line 315
    .line 316
    :cond_13
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->H:Ljava/lang/Integer;

    .line 317
    .line 318
    if-eqz v4, :cond_14

    .line 319
    .line 320
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 325
    .line 326
    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 327
    .line 328
    .line 329
    :cond_14
    iget v4, p0, Lcom/swmansion/rnscreens/W;->N:I

    .line 330
    .line 331
    if-eqz v4, :cond_15

    .line 332
    .line 333
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 334
    .line 335
    invoke-virtual {v4}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    if-eqz v4, :cond_15

    .line 340
    .line 341
    new-instance v5, Landroid/graphics/PorterDuffColorFilter;

    .line 342
    .line 343
    iget v6, p0, Lcom/swmansion/rnscreens/W;->N:I

    .line 344
    .line 345
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 346
    .line 347
    invoke-direct {v5, v6, v7}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v4, v5}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 351
    .line 352
    .line 353
    :cond_15
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 354
    .line 355
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    sub-int/2addr v4, v2

    .line 360
    :goto_6
    const/4 v5, -0x1

    .line 361
    if-ge v5, v4, :cond_17

    .line 362
    .line 363
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 364
    .line 365
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    instance-of v5, v5, Lcom/swmansion/rnscreens/Y;

    .line 370
    .line 371
    if-eqz v5, :cond_16

    .line 372
    .line 373
    iget-object v5, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 374
    .line 375
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 376
    .line 377
    .line 378
    :cond_16
    add-int/lit8 v4, v4, -0x1

    .line 379
    .line 380
    goto :goto_6

    .line 381
    :cond_17
    iget-object v4, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    move v6, v1

    .line 388
    :goto_7
    if-ge v6, v4, :cond_20

    .line 389
    .line 390
    iget-object v7, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 391
    .line 392
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v7

    .line 396
    const-string v8, "get(...)"

    .line 397
    .line 398
    invoke-static {v7, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    check-cast v7, Lcom/swmansion/rnscreens/Y;

    .line 402
    .line 403
    invoke-virtual {v7}, Lcom/swmansion/rnscreens/Y;->getType()Lcom/swmansion/rnscreens/Y$a;

    .line 404
    .line 405
    .line 406
    move-result-object v8

    .line 407
    sget-object v9, Lcom/swmansion/rnscreens/Y$a;->t:Lcom/swmansion/rnscreens/Y$a;

    .line 408
    .line 409
    if-ne v8, v9, :cond_1a

    .line 410
    .line 411
    invoke-virtual {v7, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    instance-of v8, v7, Landroid/widget/ImageView;

    .line 416
    .line 417
    if-eqz v8, :cond_18

    .line 418
    .line 419
    check-cast v7, Landroid/widget/ImageView;

    .line 420
    .line 421
    goto :goto_8

    .line 422
    :cond_18
    move-object v7, v3

    .line 423
    :goto_8
    if-eqz v7, :cond_19

    .line 424
    .line 425
    invoke-virtual {v7}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    invoke-virtual {v0, v7}, Landroidx/appcompat/app/a;->s(Landroid/graphics/drawable/Drawable;)V

    .line 430
    .line 431
    .line 432
    :goto_9
    add-int/lit8 v6, v6, 0x1

    .line 433
    .line 434
    goto :goto_7

    .line 435
    :cond_19
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    .line 436
    .line 437
    const-string v1, "Back button header config view should have Image as first child"

    .line 438
    .line 439
    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    throw v0

    .line 443
    :cond_1a
    new-instance v9, Landroidx/appcompat/widget/Toolbar$g;

    .line 444
    .line 445
    const/4 v10, -0x2

    .line 446
    invoke-direct {v9, v10, v5}, Landroidx/appcompat/widget/Toolbar$g;-><init>(II)V

    .line 447
    .line 448
    .line 449
    sget-object v10, Lcom/swmansion/rnscreens/W$b;->a:[I

    .line 450
    .line 451
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 452
    .line 453
    .line 454
    move-result v8

    .line 455
    aget v8, v10, v8

    .line 456
    .line 457
    if-eq v8, v2, :cond_1d

    .line 458
    .line 459
    const/4 v10, 0x2

    .line 460
    if-eq v8, v10, :cond_1c

    .line 461
    .line 462
    const/4 v10, 0x3

    .line 463
    if-eq v8, v10, :cond_1b

    .line 464
    .line 465
    goto :goto_a

    .line 466
    :cond_1b
    iput v5, v9, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 467
    .line 468
    iput v2, v9, Landroidx/appcompat/app/a$a;->a:I

    .line 469
    .line 470
    iget-object v8, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 471
    .line 472
    invoke-virtual {v8, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    .line 473
    .line 474
    .line 475
    goto :goto_a

    .line 476
    :cond_1c
    const v8, 0x800005

    .line 477
    .line 478
    .line 479
    iput v8, v9, Landroidx/appcompat/app/a$a;->a:I

    .line 480
    .line 481
    goto :goto_a

    .line 482
    :cond_1d
    iget-boolean v8, p0, Lcom/swmansion/rnscreens/W;->L:Z

    .line 483
    .line 484
    if-nez v8, :cond_1e

    .line 485
    .line 486
    iget-object v8, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 487
    .line 488
    invoke-virtual {v8, v3}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    .line 489
    .line 490
    .line 491
    :cond_1e
    iget-object v8, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 492
    .line 493
    invoke-virtual {v8, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    .line 494
    .line 495
    .line 496
    const v8, 0x800003

    .line 497
    .line 498
    .line 499
    iput v8, v9, Landroidx/appcompat/app/a$a;->a:I

    .line 500
    .line 501
    :goto_a
    invoke-virtual {v7, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 502
    .line 503
    .line 504
    iget-object v8, p0, Lcom/swmansion/rnscreens/W;->y:Lcom/swmansion/rnscreens/d;

    .line 505
    .line 506
    invoke-virtual {v8, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 507
    .line 508
    .line 509
    goto :goto_9

    .line 510
    :cond_1f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 511
    .line 512
    const-string v1, "Required value was null."

    .line 513
    .line 514
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    throw v0

    .line 518
    :cond_20
    :goto_b
    return-void
.end method

.method public final m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->j()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final n(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/W;->x:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/swmansion/rnscreens/W;->j()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/W;->O:Z

    .line 6
    .line 7
    invoke-static {p0}, Lcom/facebook/react/uimanager/q0;->f(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {v1, v2}, Lcom/facebook/react/uimanager/q0;->c(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    new-instance v2, LD8/a;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-direct {v2, v0, v3}, LD8/a;-><init>(II)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->d(Lp6/d;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/W;->l()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/W;->O:Z

    .line 6
    .line 7
    invoke-static {p0}, Lcom/facebook/react/uimanager/q0;->f(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {v1, v2}, Lcom/facebook/react/uimanager/q0;->c(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    new-instance v2, LD8/c;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-direct {v2, v0, v3}, LD8/c;-><init>(II)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->d(Lp6/d;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setBackButtonInCustomView(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->L:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setBackgroundColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/W;->H:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setDirection(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/W;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaderHidden(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->z:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaderTranslucent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHidden(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->z:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHideBackButton(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->I:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHideShadow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->J:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTintColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/W;->N:I

    .line 2
    .line 3
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/W;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/W;->C:I

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->S:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleFontFamily(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/W;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleFontSize(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/W;->F:F

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleFontWeight(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/react/views/text/p;->d(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/swmansion/rnscreens/W;->G:I

    .line 6
    .line 7
    return-void
.end method

.method public final setTopInsetEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->M:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTranslucent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/W;->A:Z

    .line 2
    .line 3
    return-void
.end method
