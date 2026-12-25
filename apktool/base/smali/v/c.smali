.class public abstract Lv/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/high16 v0, 0x3fc0000000000000L    # 0.125

    .line 2
    .line 3
    double-to-float v0, v0

    .line 4
    invoke-static {v0}, LK0/h;->j(F)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, Lv/c;->a:F

    .line 9
    .line 10
    const/16 v1, 0x12

    .line 11
    .line 12
    int-to-float v1, v1

    .line 13
    invoke-static {v1}, LK0/h;->j(F)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sput v1, Lv/c;->b:F

    .line 18
    .line 19
    div-float/2addr v0, v1

    .line 20
    sput v0, Lv/c;->c:F

    .line 21
    .line 22
    return-void
.end method

.method public static final synthetic a(Li0/q;J)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lv/c;->c(Li0/q;J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(Li0/J;Lv/s;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 9

    .line 1
    new-instance v2, Lbb/C;

    .line 2
    .line 3
    invoke-direct {v2}, Lbb/C;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv/c$a;

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    move-object v7, p3

    .line 12
    move-object v6, p4

    .line 13
    move-object v1, p5

    .line 14
    move-object v5, p6

    .line 15
    invoke-direct/range {v0 .. v8}, Lv/c$a;-><init>(Lab/a;Lbb/C;Lv/s;Lab/o;Lkotlin/jvm/functions/Function2;Lab/a;Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 16
    .line 17
    .line 18
    move-object/from16 p1, p7

    .line 19
    .line 20
    invoke-static {p0, v0, p1}, Lv/q;->d(Li0/J;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-ne p0, p1, :cond_0

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 32
    .line 33
    return-object p0
.end method

.method private static final c(Li0/q;J)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Li0/q;->c()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v2, v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    move-object v4, v3

    .line 18
    check-cast v4, Li0/C;

    .line 19
    .line 20
    invoke-virtual {v4}, Li0/C;->f()J

    .line 21
    .line 22
    .line 23
    move-result-wide v4

    .line 24
    invoke-static {v4, v5, p1, p2}, Li0/B;->b(JJ)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v3, 0x0

    .line 35
    :goto_1
    check-cast v3, Li0/C;

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    invoke-virtual {v3}, Li0/C;->i()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-ne p1, p0, :cond_2

    .line 45
    .line 46
    move v1, p0

    .line 47
    :cond_2
    xor-int/2addr p0, v1

    .line 48
    return p0
.end method

.method public static final d(Landroidx/compose/ui/platform/d1;I)F
    .locals 1

    .line 1
    sget-object v0, Li0/L;->a:Li0/L$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Li0/L$a;->b()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p1, v0}, Li0/L;->g(II)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Landroidx/compose/ui/platform/d1;->f()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    sget p1, Lv/c;->c:F

    .line 18
    .line 19
    mul-float/2addr p0, p1

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/platform/d1;->f()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method
