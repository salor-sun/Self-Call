.class public final Lqa/e$o;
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
    iput-object p2, p0, Lqa/e$o;->w:Lqa/e;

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
    invoke-virtual {p0, p1, p2, p3}, Lqa/e$o;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lqa/e$o;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p1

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
    iget-object v1, p0, Lqa/e$o;->x:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lxa/a;

    .line 31
    .line 32
    iget-object v4, p0, Lqa/e$o;->v:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v4, Landroid/net/Uri;

    .line 35
    .line 36
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    check-cast p1, LAa/b;

    .line 40
    .line 41
    invoke-virtual {p1}, LAa/b;->g()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lqa/e$o;->v:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, [Ljava/lang/Object;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    aget-object v1, p1, v1

    .line 55
    .line 56
    aget-object p1, p1, v4

    .line 57
    .line 58
    check-cast p1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 59
    .line 60
    check-cast v1, Landroid/net/Uri;

    .line 61
    .line 62
    iget-object v5, p0, Lqa/e$o;->w:Lqa/e;

    .line 63
    .line 64
    invoke-static {v5}, Lqa/e;->v(Lqa/e;)LBa/e;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v5, v4}, LBa/e;->t(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v5, p0, Lqa/e$o;->w:Lqa/e;

    .line 72
    .line 73
    invoke-static {v5}, Lqa/e;->s(Lqa/e;)Lxa/a;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    iput-object v1, p0, Lqa/e$o;->v:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object v5, p0, Lqa/e$o;->x:Ljava/lang/Object;

    .line 82
    .line 83
    iput v4, p0, Lqa/e$o;->u:I

    .line 84
    .line 85
    invoke-virtual {p1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->o0(LQa/e;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_3

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    move-object v4, v1

    .line 93
    move-object v1, v5

    .line 94
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 95
    .line 96
    move-object v5, v1

    .line 97
    move-object v1, v4

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    move-object p1, v3

    .line 100
    :goto_1
    iput-object v3, p0, Lqa/e$o;->v:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object v3, p0, Lqa/e$o;->x:Ljava/lang/Object;

    .line 103
    .line 104
    iput v2, p0, Lqa/e$o;->u:I

    .line 105
    .line 106
    invoke-interface {v5, v1, p1, p0}, Lxa/a;->a(Landroid/net/Uri;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-ne p1, v0, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v0

    .line 113
    :cond_5
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lqa/e$o;

    .line 2
    .line 3
    iget-object v0, p0, Lqa/e$o;->w:Lqa/e;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lqa/e$o;-><init>(LQa/e;Lqa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lqa/e$o;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lqa/e$o;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
