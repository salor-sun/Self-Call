.class public abstract Lr6/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/a$a;
    }
.end annotation


# static fields
.field public static final e:Lr6/a$a;

.field private static final f:Ljava/util/Map;


# instance fields
.field private a:Landroid/view/animation/Interpolator;

.field private b:I

.field private c:Lr6/b;

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lr6/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr6/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr6/a;->e:Lr6/a$a;

    .line 8
    .line 9
    const-string v0, "AbstractLayoutAnimation"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lr6/d;->r:Lr6/d;

    .line 17
    .line 18
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 19
    .line 20
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lr6/d;->s:Lr6/d;

    .line 28
    .line 29
    new-instance v2, Landroid/view/animation/AccelerateInterpolator;

    .line 30
    .line 31
    invoke-direct {v2}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget-object v2, Lr6/d;->t:Lr6/d;

    .line 39
    .line 40
    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    .line 41
    .line 42
    invoke-direct {v3}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sget-object v3, Lr6/d;->u:Lr6/d;

    .line 50
    .line 51
    new-instance v4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 52
    .line 53
    invoke-direct {v4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {v3, v4}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    filled-new-array {v0, v1, v2, v3}, [Lkotlin/Pair;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lr6/a;->f:Ljava/util/Map;

    .line 69
    .line 70
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lr6/a;->f:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final b(Landroid/view/View;IIII)Landroid/view/animation/Animation;
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lr6/a;->g()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual/range {p0 .. p5}, Lr6/a;->c(Landroid/view/View;IIII)Landroid/view/animation/Animation;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object p2, p0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget p3, p2, Lr6/a;->d:I

    .line 22
    .line 23
    int-to-long p3, p3

    .line 24
    invoke-virtual {p1, p3, p4}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 25
    .line 26
    .line 27
    iget p3, p2, Lr6/a;->b:I

    .line 28
    .line 29
    int-to-long p3, p3

    .line 30
    invoke-virtual {p1, p3, p4}, Landroid/view/animation/Animation;->setStartOffset(J)V

    .line 31
    .line 32
    .line 33
    iget-object p3, p2, Lr6/a;->a:Landroid/view/animation/Interpolator;

    .line 34
    .line 35
    invoke-virtual {p1, p3}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    return-object v1
.end method

.method public abstract c(Landroid/view/View;IIII)Landroid/view/animation/Animation;
.end method

.method public final d()Lr6/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr6/a;->c:Lr6/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .line 1
    iget v0, p0, Lr6/a;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final f(Lcom/facebook/react/bridge/ReadableMap;I)V
    .locals 3

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "property"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const-string v2, ""

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    sget-object v1, Lr6/b;->q:Lr6/b$a;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    move-object v0, v2

    .line 25
    :cond_0
    invoke-virtual {v1, v0}, Lr6/b$a;->a(Ljava/lang/String;)Lr6/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_0
    iput-object v0, p0, Lr6/a;->c:Lr6/b;

    .line 32
    .line 33
    const-string v0, "duration"

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    :cond_2
    iput p2, p0, Lr6/a;->d:I

    .line 46
    .line 47
    const-string p2, "delay"

    .line 48
    .line 49
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/4 p2, 0x0

    .line 61
    :goto_1
    iput p2, p0, Lr6/a;->b:I

    .line 62
    .line 63
    const-string p2, "type"

    .line 64
    .line 65
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    sget-object v0, Lr6/a;->e:Lr6/a$a;

    .line 72
    .line 73
    sget-object v1, Lr6/d;->q:Lr6/d$a;

    .line 74
    .line 75
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-nez p2, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    move-object v2, p2

    .line 83
    :goto_2
    invoke-virtual {v1, v2}, Lr6/d$a;->a(Ljava/lang/String;)Lr6/d;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {v0, p2, p1}, Lr6/a$a;->a(Lr6/d;Lcom/facebook/react/bridge/ReadableMap;)Landroid/view/animation/Interpolator;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    iput-object p2, p0, Lr6/a;->a:Landroid/view/animation/Interpolator;

    .line 92
    .line 93
    invoke-virtual {p0}, Lr6/a;->g()Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_5

    .line 98
    .line 99
    return-void

    .line 100
    :cond_5
    new-instance p2, Lcom/facebook/react/uimanager/u;

    .line 101
    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    const-string v1, "Invalid layout animation : "

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-direct {p2, p1}, Lcom/facebook/react/uimanager/u;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p2

    .line 123
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    const-string p2, "Missing interpolation type."

    .line 126
    .line 127
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p1
.end method

.method public abstract g()Z
.end method

.method public final h()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lr6/a;->c:Lr6/b;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lr6/a;->d:I

    .line 6
    .line 7
    iput v1, p0, Lr6/a;->b:I

    .line 8
    .line 9
    iput-object v0, p0, Lr6/a;->a:Landroid/view/animation/Interpolator;

    .line 10
    .line 11
    return-void
.end method
