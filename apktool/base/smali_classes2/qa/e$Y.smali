.class public final Lqa/e$Y;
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

.field x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQa/e;Lqa/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqa/e$Y;->w:Lqa/e;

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
    invoke-virtual {p0, p1, p2, p3}, Lqa/e$Y;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lqa/e$Y;->u:I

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
    move-object v8, p0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object v1, p0, Lqa/e$Y;->x:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 31
    .line 32
    iget-object v3, p0, Lqa/e$Y;->v:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 35
    .line 36
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v8, p0

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lqa/e$Y;->v:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, [Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    aget-object v1, p1, v1

    .line 50
    .line 51
    aget-object p1, p1, v3

    .line 52
    .line 53
    check-cast p1, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 54
    .line 55
    check-cast v1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 56
    .line 57
    iget-object v4, p0, Lqa/e$Y;->w:Lqa/e;

    .line 58
    .line 59
    invoke-static {v4}, Lqa/e;->v(Lqa/e;)LBa/e;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4, v3}, LBa/e;->t(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v4, p0, Lqa/e$Y;->w:Lqa/e;

    .line 67
    .line 68
    invoke-static {v4}, Lqa/e;->u(Lqa/e;)LBa/b;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {p1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->b0()Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-static {v4}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    iput-object p1, p0, Lqa/e$Y;->v:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v1, p0, Lqa/e$Y;->x:Ljava/lang/Object;

    .line 83
    .line 84
    iput v3, p0, Lqa/e$Y;->u:I

    .line 85
    .line 86
    const/4 v7, 0x0

    .line 87
    const/4 v9, 0x2

    .line 88
    const/4 v10, 0x0

    .line 89
    move-object v8, p0

    .line 90
    invoke-static/range {v5 .. v10}, LBa/b;->e(LBa/b;Ljava/lang/Iterable;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-ne v3, v0, :cond_3

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    move-object v3, p1

    .line 98
    :goto_0
    const/4 p1, 0x0

    .line 99
    iput-object p1, v8, Lqa/e$Y;->v:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object p1, v8, Lqa/e$Y;->x:Ljava/lang/Object;

    .line 102
    .line 103
    iput v2, v8, Lqa/e$Y;->u:I

    .line 104
    .line 105
    invoke-virtual {v1, v3, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->T(Lexpo/modules/medialibrary/next/objects/asset/Asset;LQa/e;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_4

    .line 110
    .line 111
    :goto_1
    return-object v0

    .line 112
    :cond_4
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 113
    .line 114
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lqa/e$Y;

    .line 2
    .line 3
    iget-object v0, p0, Lqa/e$Y;->w:Lqa/e;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lqa/e$Y;-><init>(LQa/e;Lqa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lqa/e$Y;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lqa/e$Y;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
