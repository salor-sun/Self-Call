.class public Lv9/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LL9/c;

.field private final b:Lexpo/modules/image/records/SourceMap;

.field private final c:Lexpo/modules/image/records/ImageLoadOptions;


# direct methods
.method public constructor <init>(LL9/c;Lexpo/modules/image/records/SourceMap;Lexpo/modules/image/records/ImageLoadOptions;)V
    .locals 1

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "options"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lv9/p;->a:LL9/c;

    .line 20
    .line 21
    iput-object p2, p0, Lv9/p;->b:Lexpo/modules/image/records/SourceMap;

    .line 22
    .line 23
    iput-object p3, p0, Lv9/p;->c:Lexpo/modules/image/records/ImageLoadOptions;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic a(Lv9/p;)Lexpo/modules/image/records/ImageLoadOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lv9/p;->c:Lexpo/modules/image/records/ImageLoadOptions;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lv9/p$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lv9/p$a;

    .line 7
    .line 8
    iget v1, v0, Lv9/p$a;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv9/p$a;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv9/p$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lv9/p$a;-><init>(Lv9/p;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lv9/p$a;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv9/p$a;->v:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_3

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lv9/p;->a:LL9/c;

    .line 56
    .line 57
    invoke-virtual {p1}, LL9/c;->y()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    iget-object v2, p0, Lv9/p;->b:Lexpo/modules/image/records/SourceMap;

    .line 64
    .line 65
    invoke-virtual {v2, p1}, Lexpo/modules/image/records/SourceMap;->createGlideModelProvider(Landroid/content/Context;)Lv9/k;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const/4 v4, 0x0

    .line 70
    if-eqz v2, :cond_3

    .line 71
    .line 72
    invoke-interface {v2}, Lv9/k;->a()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move-object v2, v4

    .line 78
    :goto_1
    :try_start_1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    new-instance v6, Lv9/p$b;

    .line 83
    .line 84
    invoke-direct {v6, p1, v2, p0, v4}, Lv9/p$b;-><init>(Landroid/content/Context;Ljava/lang/Object;Lv9/p;LQa/e;)V

    .line 85
    .line 86
    .line 87
    iput v3, v0, Lv9/p$a;->v:I

    .line 88
    .line 89
    invoke-static {v5, v6, v0}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    return-object v1

    .line 96
    :cond_4
    :goto_2
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 97
    .line 98
    new-instance v0, Lexpo/modules/image/Image;

    .line 99
    .line 100
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {v0, p1}, Lexpo/modules/image/Image;-><init>(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 104
    .line 105
    .line 106
    return-object v0

    .line 107
    :goto_3
    new-instance v0, Lv9/o;

    .line 108
    .line 109
    invoke-direct {v0, p1}, Lv9/o;-><init>(Ljava/lang/Exception;)V

    .line 110
    .line 111
    .line 112
    throw v0

    .line 113
    :cond_5
    new-instance p1, LT9/k;

    .line 114
    .line 115
    invoke-direct {p1}, LT9/k;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p1
.end method
