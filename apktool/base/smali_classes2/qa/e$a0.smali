.class public final Lqa/e$a0;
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
    iput-object p2, p0, Lqa/e$a0;->w:Lqa/e;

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
    invoke-virtual {p0, p1, p2, p3}, Lqa/e$a0;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lqa/e$a0;->u:I

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v4, :cond_2

    .line 13
    .line 14
    if-eq v1, v3, :cond_1

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    iget-object v1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 33
    .line 34
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    iget-object v1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 41
    .line 42
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, [Ljava/lang/Object;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    aget-object p1, p1, v1

    .line 55
    .line 56
    check-cast p1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 57
    .line 58
    iget-object v1, p0, Lqa/e$a0;->w:Lqa/e;

    .line 59
    .line 60
    invoke-static {v1}, Lqa/e;->v(Lqa/e;)LBa/e;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1, v4}, LBa/e;->t(Z)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 68
    .line 69
    iput v4, p0, Lqa/e$a0;->u:I

    .line 70
    .line 71
    invoke-virtual {p1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->Y(LQa/e;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-ne v1, v0, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    move-object v7, v1

    .line 79
    move-object v1, p1

    .line 80
    move-object p1, v7

    .line 81
    :goto_0
    check-cast p1, Ljava/lang/Iterable;

    .line 82
    .line 83
    new-instance v5, Ljava/util/ArrayList;

    .line 84
    .line 85
    const/16 v6, 0xa

    .line 86
    .line 87
    invoke-static {p1, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_5

    .line 103
    .line 104
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    check-cast v6, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 109
    .line 110
    invoke-virtual {v6}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->b0()Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    iget-object p1, p0, Lqa/e$a0;->w:Lqa/e;

    .line 119
    .line 120
    invoke-static {p1}, Lqa/e;->u(Lqa/e;)LBa/b;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iput-object v1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 125
    .line 126
    iput v3, p0, Lqa/e$a0;->u:I

    .line 127
    .line 128
    invoke-virtual {p1, v5, v4, p0}, LBa/b;->d(Ljava/lang/Iterable;ZLQa/e;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v0, :cond_6

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_6
    :goto_2
    const/4 p1, 0x0

    .line 136
    iput-object p1, p0, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 137
    .line 138
    iput v2, p0, Lqa/e$a0;->u:I

    .line 139
    .line 140
    invoke-virtual {v1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->W(LQa/e;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v0, :cond_7

    .line 145
    .line 146
    :goto_3
    return-object v0

    .line 147
    :cond_7
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lqa/e$a0;

    .line 2
    .line 3
    iget-object v0, p0, Lqa/e$a0;->w:Lqa/e;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lqa/e$a0;-><init>(LQa/e;Lqa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lqa/e$a0;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lqa/e$a0;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
