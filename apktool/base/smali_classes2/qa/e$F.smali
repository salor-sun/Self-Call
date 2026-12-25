.class public final Lqa/e$F;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lqa/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lqa/e;


# direct methods
.method public constructor <init>(LQa/e;Lqa/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqa/e$F;->w:Lqa/e;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lqa/e$F;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lqa/e$F;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    iget-object v1, p0, Lqa/e$F;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 30
    .line 31
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lqa/e$F;->v:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, [Ljava/lang/Object;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    aget-object p1, p1, v1

    .line 44
    .line 45
    move-object v1, p1

    .line 46
    check-cast v1, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 47
    .line 48
    iget-object p1, p0, Lqa/e$F;->w:Lqa/e;

    .line 49
    .line 50
    invoke-static {p1}, Lqa/e;->v(Lqa/e;)LBa/e;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1, v3}, LBa/e;->t(Z)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lqa/e$F;->w:Lqa/e;

    .line 58
    .line 59
    invoke-static {p1}, Lqa/e;->u(Lqa/e;)LBa/b;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->b0()Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-static {v4}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    iput-object v1, p0, Lqa/e$F;->v:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, p0, Lqa/e$F;->u:I

    .line 74
    .line 75
    invoke-virtual {p1, v4, v3, p0}, LBa/b;->d(Ljava/lang/Iterable;ZLQa/e;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_3

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 83
    iput-object p1, p0, Lqa/e$F;->v:Ljava/lang/Object;

    .line 84
    .line 85
    iput v2, p0, Lqa/e$F;->u:I

    .line 86
    .line 87
    invoke-virtual {v1, p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->Y(LQa/e;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v0, :cond_4

    .line 92
    .line 93
    :goto_1
    return-object v0

    .line 94
    :cond_4
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 95
    .line 96
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lqa/e$F;

    .line 2
    .line 3
    iget-object v0, p0, Lqa/e$F;->w:Lqa/e;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lqa/e$F;-><init>(LQa/e;Lqa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lqa/e$F;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lqa/e$F;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
