.class public final Lcom/facebook/react/views/textinput/F;
.super Lcom/facebook/react/views/text/d;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/yoga/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/textinput/F$a;
    }
.end annotation


# static fields
.field public static final h0:Lcom/facebook/react/views/textinput/F$a;


# instance fields
.field private c0:I

.field private d0:Landroid/widget/EditText;

.field private e0:Lcom/facebook/react/views/textinput/p;

.field private f0:Ljava/lang/String;

.field private g0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/views/textinput/F$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/views/textinput/F$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/views/textinput/F;->h0:Lcom/facebook/react/views/textinput/F$a;

    .line 8
    .line 9
    const-string v0, "ReactTextInputShadowNode"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/views/text/o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/facebook/react/views/text/d;-><init>(Lcom/facebook/react/views/text/o;)V

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Lcom/facebook/react/views/textinput/F;->c0:I

    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 5
    invoke-virtual {p0, p0}, Lcom/facebook/react/uimanager/Y;->Y0(Lcom/facebook/yoga/o;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/views/text/o;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/react/views/textinput/F;-><init>(Lcom/facebook/react/views/text/o;)V

    return-void
.end method

.method private final y1()Landroid/widget/EditText;
    .locals 3

    .line 1
    new-instance v0, Landroidx/appcompat/view/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->T()Lcom/facebook/react/uimanager/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget v2, Lcom/facebook/react/p;->g:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroidx/appcompat/view/d;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroid/widget/EditText;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method


# virtual methods
.method public A0(Lcom/facebook/react/uimanager/v0;)V
    .locals 13

    .line 1
    const-string v0, "uiViewOperationQueue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/Y;->A0(Lcom/facebook/react/uimanager/v0;)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lcom/facebook/react/views/textinput/F;->c0:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    new-instance v2, Lcom/facebook/react/views/text/i;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/facebook/react/views/textinput/F;->f0:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {p0, p0, v0, v3, v1}, Lcom/facebook/react/views/text/d;->x1(Lcom/facebook/react/views/text/d;Ljava/lang/String;ZLcom/facebook/react/uimanager/G;)Landroid/text/Spannable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "spannedFromShadowNode(...)"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget v4, p0, Lcom/facebook/react/views/textinput/F;->c0:I

    .line 30
    .line 31
    iget-boolean v5, p0, Lcom/facebook/react/views/text/d;->a0:Z

    .line 32
    .line 33
    invoke-virtual {p0, v3}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    const/4 v1, 0x2

    .line 43
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    const/4 v1, 0x3

    .line 48
    invoke-virtual {p0, v1}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    iget v10, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 53
    .line 54
    iget v11, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 55
    .line 56
    iget v12, p0, Lcom/facebook/react/views/text/d;->M:I

    .line 57
    .line 58
    move-object v3, v0

    .line 59
    invoke-direct/range {v2 .. v12}, Lcom/facebook/react/views/text/i;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->N()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p1, v0, v2}, Lcom/facebook/react/uimanager/v0;->O(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method

.method public D(Lcom/facebook/yoga/r;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)J
    .locals 2

    .line 1
    const-string v0, "node"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "widthMode"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "heightMode"

    .line 12
    .line 13
    invoke-static {p5, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/facebook/react/views/textinput/F;->d0:Landroid/widget/EditText;

    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/facebook/react/views/textinput/F;->e0:Lcom/facebook/react/views/textinput/p;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/textinput/p;->a(Landroid/widget/EditText;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/facebook/react/views/text/s;->c()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    int-to-float v0, v0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {p1, v1, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Lcom/facebook/react/views/text/d;->I:I

    .line 42
    .line 43
    const/4 v1, -0x1

    .line 44
    if-eq v0, v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setLines(I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {p1}, Landroid/widget/TextView;->getBreakStrategy()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget v1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 54
    .line 55
    if-eq v0, v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setBreakStrategy(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/facebook/react/views/textinput/F;->g0:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p2, p3}, Lcom/facebook/react/views/view/c;->a(FLcom/facebook/yoga/p;)I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    invoke-static {p4, p5}, Lcom/facebook/react/views/view/c;->a(FLcom/facebook/yoga/p;)I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-static {p2, p1}, Lcom/facebook/yoga/q;->b(II)J

    .line 85
    .line 86
    .line 87
    move-result-wide p1

    .line 88
    return-wide p1

    .line 89
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string p2, "Required value was null."

    .line 92
    .line 93
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p1
.end method

.method public l(IF)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/Y;->l(IF)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public r(Lcom/facebook/react/uimanager/m0;)V
    .locals 2

    .line 1
    const-string v0, "themedContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/Y;->r(Lcom/facebook/react/uimanager/m0;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/facebook/react/views/textinput/F;->y1()Landroid/widget/EditText;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Landroidx/core/view/a0;->E(Landroid/view/View;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-float v0, v0

    .line 18
    const/4 v1, 0x4

    .line 19
    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/uimanager/Y;->K0(IF)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-float v0, v0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/uimanager/Y;->K0(IF)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Landroidx/core/view/a0;->D(Landroid/view/View;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    int-to-float v0, v0

    .line 36
    const/4 v1, 0x5

    .line 37
    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/uimanager/Y;->K0(IF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    int-to-float v0, v0

    .line 45
    const/4 v1, 0x3

    .line 46
    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/uimanager/Y;->K0(IF)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcom/facebook/react/views/textinput/F;->d0:Landroid/widget/EditText;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/facebook/react/views/textinput/F;->d0:Landroid/widget/EditText;

    .line 56
    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    .line 60
    .line 61
    const/4 v1, -0x2

    .line 62
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    return-void
.end method

.method public final setMostRecentEventCount(I)V
    .locals 0
    .annotation runtime Ll6/a;
        name = "mostRecentEventCount"
    .end annotation

    .line 1
    iput p1, p0, Lcom/facebook/react/views/textinput/F;->c0:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaceholder(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ll6/a;
        name = "placeholder"
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/textinput/F;->g0:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setText(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ll6/a;
        name = "text"
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/textinput/F;->f0:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTextBreakStrategy(Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const v2, -0x72ba92f8

    .line 9
    .line 10
    .line 11
    if-eq v1, v2, :cond_3

    .line 12
    .line 13
    const v2, -0x35c7ce4e    # -3017836.5f

    .line 14
    .line 15
    .line 16
    if-eq v1, v2, :cond_2

    .line 17
    .line 18
    const v2, 0x141440fd

    .line 19
    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v1, "highQuality"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x1

    .line 34
    iput p1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    const-string v1, "simple"

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    const-string v1, "balanced"

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_4

    .line 53
    .line 54
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v2, "Invalid textBreakStrategy: "

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v1, "ReactNative"

    .line 72
    .line 73
    invoke-static {v1, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput v0, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    const/4 p1, 0x2

    .line 80
    iput p1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    iput v0, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 84
    .line 85
    return-void
.end method

.method public u(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/facebook/react/views/textinput/p;

    .line 7
    .line 8
    invoke-static {v0}, LA5/a;->a(Z)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lcom/facebook/react/views/textinput/p;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/facebook/react/views/textinput/F;->e0:Lcom/facebook/react/views/textinput/p;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->J()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public v0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public w0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method
