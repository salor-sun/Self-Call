.class public abstract Landroidx/compose/ui/platform/y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/y$a;
    }
.end annotation


# direct methods
.method public static final synthetic a(Lv0/a;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->l(Lv0/a;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Lv0/s;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->n(Lv0/s;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Lv0/s;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->o(Lv0/s;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->p(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lv0/s;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->q(Lv0/s;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->r(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Lv0/s;)Ly0/d;
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->s(Lv0/s;)Ly0/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Lv0/s;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->t(Lv0/s;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i(Lv0/s;Landroid/content/res/Resources;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->u(Lv0/s;Landroid/content/res/Resources;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(Lv0/s;Lv0/l;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->v(Lv0/s;Lv0/l;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(Lq/n;Lq/D;Lq/D;Landroid/content/res/Resources;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/platform/y;->w(Lq/n;Lq/D;Lq/D;Landroid/content/res/Resources;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final l(Lv0/a;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lv0/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lv0/a;->b()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Lv0/a;

    .line 16
    .line 17
    invoke-virtual {p1}, Lv0/a;->b()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    invoke-virtual {p0}, Lv0/a;->a()LMa/e;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, Lv0/a;->a()LMa/e;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    return v2

    .line 41
    :cond_3
    invoke-virtual {p0}, Lv0/a;->a()LMa/e;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_4

    .line 46
    .line 47
    invoke-virtual {p1}, Lv0/a;->a()LMa/e;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-nez p0, :cond_4

    .line 52
    .line 53
    return v2

    .line 54
    :cond_4
    return v0
.end method

.method private static final m(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv0/s;->b()Lv0/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lv0/s;->p()Lv0/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lv0/x;->a:Lv0/x;

    .line 10
    .line 11
    invoke-virtual {v0}, Lv0/x;->d()Lv0/B;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {p0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Collection;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v0}, Lv0/x;->G()Lv0/B;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {p0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/util/Collection;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    :cond_1
    invoke-virtual {v0}, Lv0/x;->g()Lv0/B;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p0, v0}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Ljava/lang/CharSequence;

    .line 56
    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 p0, 0x0

    .line 67
    return-object p0

    .line 68
    :cond_3
    :goto_0
    sget p0, LT/k;->i:I

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method private static final n(Lv0/s;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv0/s;->p()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v0}, Lv0/x;->f()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    xor-int/lit8 p0, p0, 0x1

    .line 16
    .line 17
    return p0
.end method

.method private static final o(Lv0/s;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->g()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v1}, Lv0/x;->i()Lv0/B;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v0, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v0, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    return v2

    .line 39
    :cond_0
    invoke-virtual {p0}, Lv0/s;->s()Lo0/I;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object v0, Landroidx/compose/ui/platform/y$b;->r:Landroidx/compose/ui/platform/y$b;

    .line 44
    .line 45
    invoke-static {p0, v0}, Landroidx/compose/ui/platform/y;->p(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 v0, 0x0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lo0/I;->d()Lv0/l;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    invoke-virtual {v1}, Lv0/x;->i()Lv0/B;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {p0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-static {p0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move p0, v0

    .line 74
    :goto_0
    if-nez p0, :cond_2

    .line 75
    .line 76
    return v2

    .line 77
    :cond_2
    return v0
.end method

.method private static final p(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method private static final q(Lv0/s;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->J()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lx0/a;

    .line 16
    .line 17
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1}, Lv0/x;->A()Lv0/B;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lv0/g;

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move v0, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v4

    .line 38
    :goto_0
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v1}, Lv0/x;->C()Lv0/B;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {p0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Ljava/lang/Boolean;

    .line 51
    .line 52
    if-eqz p0, :cond_2

    .line 53
    .line 54
    sget-object p0, Lv0/g;->b:Lv0/g$a;

    .line 55
    .line 56
    invoke-virtual {p0}, Lv0/g$a;->h()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {v2}, Lv0/g;->p()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-static {v1, p0}, Lv0/g;->m(II)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    :goto_1
    if-nez v4, :cond_2

    .line 72
    .line 73
    return v3

    .line 74
    :cond_2
    return v0
.end method

.method private static final r(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->E()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1}, Lv0/x;->J()Lv0/B;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lx0/a;

    .line 28
    .line 29
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v1}, Lv0/x;->A()Lv0/B;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v3, v4}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lv0/g;

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    const/4 v5, 0x0

    .line 45
    if-eqz v2, :cond_5

    .line 46
    .line 47
    sget-object v6, Landroidx/compose/ui/platform/y$a;->a:[I

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    aget v2, v6, v2

    .line 54
    .line 55
    if-eq v2, v4, :cond_3

    .line 56
    .line 57
    const/4 v6, 0x2

    .line 58
    if-eq v2, v6, :cond_1

    .line 59
    .line 60
    const/4 v6, 0x3

    .line 61
    if-ne v2, v6, :cond_0

    .line 62
    .line 63
    if-nez v0, :cond_5

    .line 64
    .line 65
    sget v0, LT/k;->e:I

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    goto :goto_2

    .line 72
    :cond_0
    new-instance p0, LMa/n;

    .line 73
    .line 74
    invoke-direct {p0}, LMa/n;-><init>()V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_1
    sget-object v2, Lv0/g;->b:Lv0/g$a;

    .line 79
    .line 80
    invoke-virtual {v2}, Lv0/g$a;->g()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-nez v3, :cond_2

    .line 85
    .line 86
    move v2, v5

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    invoke-virtual {v3}, Lv0/g;->p()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    invoke-static {v6, v2}, Lv0/g;->m(II)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    :goto_0
    if-eqz v2, :cond_5

    .line 97
    .line 98
    if-nez v0, :cond_5

    .line 99
    .line 100
    sget v0, LT/k;->j:I

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_2

    .line 107
    :cond_3
    sget-object v2, Lv0/g;->b:Lv0/g$a;

    .line 108
    .line 109
    invoke-virtual {v2}, Lv0/g$a;->g()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-nez v3, :cond_4

    .line 114
    .line 115
    move v2, v5

    .line 116
    goto :goto_1

    .line 117
    :cond_4
    invoke-virtual {v3}, Lv0/g;->p()I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    invoke-static {v6, v2}, Lv0/g;->m(II)Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    :goto_1
    if-eqz v2, :cond_5

    .line 126
    .line 127
    if-nez v0, :cond_5

    .line 128
    .line 129
    sget v0, LT/k;->k:I

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v1}, Lv0/x;->C()Lv0/B;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-static {v2, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v2, Ljava/lang/Boolean;

    .line 148
    .line 149
    if-eqz v2, :cond_8

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    sget-object v6, Lv0/g;->b:Lv0/g$a;

    .line 156
    .line 157
    invoke-virtual {v6}, Lv0/g$a;->h()I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    if-nez v3, :cond_6

    .line 162
    .line 163
    move v3, v5

    .line 164
    goto :goto_3

    .line 165
    :cond_6
    invoke-virtual {v3}, Lv0/g;->p()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    invoke-static {v3, v6}, Lv0/g;->m(II)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    :goto_3
    if-nez v3, :cond_8

    .line 174
    .line 175
    if-nez v0, :cond_8

    .line 176
    .line 177
    if-eqz v2, :cond_7

    .line 178
    .line 179
    sget v0, LT/k;->h:I

    .line 180
    .line 181
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    goto :goto_4

    .line 186
    :cond_7
    sget v0, LT/k;->g:I

    .line 187
    .line 188
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    :cond_8
    :goto_4
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v1}, Lv0/x;->z()Lv0/B;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Lv0/f;

    .line 205
    .line 206
    if-eqz v2, :cond_12

    .line 207
    .line 208
    sget-object v3, Lv0/f;->d:Lv0/f$a;

    .line 209
    .line 210
    invoke-virtual {v3}, Lv0/f$a;->a()Lv0/f;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    if-eq v2, v3, :cond_11

    .line 215
    .line 216
    if-nez v0, :cond_12

    .line 217
    .line 218
    invoke-virtual {v2}, Lv0/f;->c()Lhb/b;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-interface {v0}, Lhb/c;->a()Ljava/lang/Comparable;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    check-cast v3, Ljava/lang/Number;

    .line 227
    .line 228
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    invoke-interface {v0}, Lhb/c;->b()Ljava/lang/Comparable;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    check-cast v6, Ljava/lang/Number;

    .line 237
    .line 238
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 239
    .line 240
    .line 241
    move-result v6

    .line 242
    sub-float/2addr v3, v6

    .line 243
    const/4 v6, 0x0

    .line 244
    cmpg-float v3, v3, v6

    .line 245
    .line 246
    if-nez v3, :cond_9

    .line 247
    .line 248
    move v3, v4

    .line 249
    goto :goto_5

    .line 250
    :cond_9
    move v3, v5

    .line 251
    :goto_5
    if-eqz v3, :cond_a

    .line 252
    .line 253
    move v2, v6

    .line 254
    goto :goto_6

    .line 255
    :cond_a
    invoke-virtual {v2}, Lv0/f;->b()F

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    invoke-interface {v0}, Lhb/c;->b()Ljava/lang/Comparable;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    check-cast v3, Ljava/lang/Number;

    .line 264
    .line 265
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    sub-float/2addr v2, v3

    .line 270
    invoke-interface {v0}, Lhb/c;->a()Ljava/lang/Comparable;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    check-cast v3, Ljava/lang/Number;

    .line 275
    .line 276
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    invoke-interface {v0}, Lhb/c;->b()Ljava/lang/Comparable;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Ljava/lang/Number;

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    sub-float/2addr v3, v0

    .line 291
    div-float/2addr v2, v3

    .line 292
    :goto_6
    cmpg-float v0, v2, v6

    .line 293
    .line 294
    if-gez v0, :cond_b

    .line 295
    .line 296
    move v2, v6

    .line 297
    :cond_b
    const/high16 v0, 0x3f800000    # 1.0f

    .line 298
    .line 299
    cmpl-float v3, v2, v0

    .line 300
    .line 301
    if-lez v3, :cond_c

    .line 302
    .line 303
    move v2, v0

    .line 304
    :cond_c
    cmpg-float v3, v2, v6

    .line 305
    .line 306
    if-nez v3, :cond_d

    .line 307
    .line 308
    move v3, v4

    .line 309
    goto :goto_7

    .line 310
    :cond_d
    move v3, v5

    .line 311
    :goto_7
    if-eqz v3, :cond_e

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_e
    cmpg-float v0, v2, v0

    .line 315
    .line 316
    if-nez v0, :cond_f

    .line 317
    .line 318
    move v5, v4

    .line 319
    :cond_f
    const/16 v0, 0x64

    .line 320
    .line 321
    if-eqz v5, :cond_10

    .line 322
    .line 323
    move v5, v0

    .line 324
    goto :goto_8

    .line 325
    :cond_10
    int-to-float v0, v0

    .line 326
    mul-float/2addr v2, v0

    .line 327
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    const/16 v2, 0x63

    .line 332
    .line 333
    invoke-static {v0, v4, v2}, Lhb/g;->m(III)I

    .line 334
    .line 335
    .line 336
    move-result v5

    .line 337
    :goto_8
    sget v0, LT/k;->n:I

    .line 338
    .line 339
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    goto :goto_9

    .line 352
    :cond_11
    if-nez v0, :cond_12

    .line 353
    .line 354
    sget v0, LT/k;->d:I

    .line 355
    .line 356
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    :cond_12
    :goto_9
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    invoke-virtual {v1}, Lv0/x;->g()Lv0/B;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v2, v1}, Lv0/l;->n(Lv0/B;)Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_13

    .line 373
    .line 374
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->m(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    :cond_13
    check-cast v0, Ljava/lang/String;

    .line 379
    .line 380
    return-object v0
.end method

.method private static final s(Lv0/s;)Ly0/d;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->g()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ly0/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v1}, Lv0/x;->G()Lv0/B;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/util/List;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-static {p0}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ly0/d;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    if-nez v0, :cond_1

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_1
    return-object v0
.end method

.method private static final t(Lv0/s;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv0/s;->r()Lm0/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lm0/m;->getLayoutDirection()LK0/t;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, LK0/t;->r:LK0/t;

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final u(Lv0/s;Landroid/content/res/Resources;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->d()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->s(Lv0/s;)Ly0/d;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/y;->r(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    invoke-static {p0}, Landroidx/compose/ui/platform/y;->q(Lv0/s;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move p1, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    :goto_1
    move p1, v1

    .line 53
    :goto_2
    invoke-static {p0}, Lv0/w;->c(Lv0/s;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0}, Lv0/s;->y()Lv0/l;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lv0/l;->B()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p0}, Lv0/s;->C()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_4

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    :cond_3
    return v1

    .line 78
    :cond_4
    return v2
.end method

.method private static final v(Lv0/s;Lv0/l;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lv0/l;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/Map$Entry;

    .line 16
    .line 17
    invoke-virtual {p0}, Lv0/s;->p()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lv0/B;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lv0/l;->n(Lv0/B;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method private static final w(Lq/n;Lq/D;Lq/D;Landroid/content/res/Resources;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lq/D;->i()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lq/D;->i()V

    .line 5
    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    invoke-virtual {p0, v0}, Lq/n;->b(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lv0/u;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lv0/u;->b()Lv0/s;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Landroidx/compose/ui/platform/y$c;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/y$c;-><init>(Lq/n;)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Landroidx/compose/ui/platform/y$d;

    .line 31
    .line 32
    invoke-direct {p0, p3}, Landroidx/compose/ui/platform/y$d;-><init>(Landroid/content/res/Resources;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {v0, v1, p0, p3}, Lv0/G;->f(Lv0/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, LNa/u;->n(Ljava/util/List;)I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    const/4 v0, 0x1

    .line 48
    if-gt v0, p3, :cond_1

    .line 49
    .line 50
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 51
    .line 52
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lv0/s;

    .line 57
    .line 58
    invoke-virtual {v1}, Lv0/s;->q()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lv0/s;

    .line 67
    .line 68
    invoke-virtual {v2}, Lv0/s;->q()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual {p1, v1, v2}, Lq/D;->r(II)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v2, v1}, Lq/D;->r(II)V

    .line 76
    .line 77
    .line 78
    if-eq v0, p3, :cond_1

    .line 79
    .line 80
    add-int/lit8 v0, v0, 0x1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    return-void
.end method
