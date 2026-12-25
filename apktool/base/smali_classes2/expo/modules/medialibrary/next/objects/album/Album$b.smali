.class final Lexpo/modules/medialibrary/next/objects/album/Album$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/medialibrary/next/objects/album/Album;->W(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lexpo/modules/medialibrary/next/objects/album/Album;


# direct methods
.method constructor <init>(Lexpo/modules/medialibrary/next/objects/album/Album;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->w:Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, Lexpo/modules/medialibrary/next/objects/album/Album$b;

    .line 2
    .line 3
    iget-object v1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->w:Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lexpo/modules/medialibrary/next/objects/album/Album$b;-><init>(Lexpo/modules/medialibrary/next/objects/album/Album;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_3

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
    return-object p1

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
    iget-object v1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lxc/N;

    .line 30
    .line 31
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    move-object v3, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->v:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lxc/N;

    .line 43
    .line 44
    iget-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->w:Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 45
    .line 46
    iput-object v1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->v:Ljava/lang/Object;

    .line 47
    .line 48
    iput v3, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->u:I

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->Y(LQa/e;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :goto_0
    check-cast p1, Ljava/lang/Iterable;

    .line 58
    .line 59
    new-instance v1, Ljava/util/ArrayList;

    .line 60
    .line 61
    const/16 v4, 0xa

    .line 62
    .line 63
    invoke-static {p1, v4}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    const/4 v5, 0x0

    .line 79
    if-eqz v4, :cond_4

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 86
    .line 87
    new-instance v6, Lexpo/modules/medialibrary/next/objects/album/Album$b$a;

    .line 88
    .line 89
    invoke-direct {v6, v4, v5}, Lexpo/modules/medialibrary/next/objects/album/Album$b$a;-><init>(Lexpo/modules/medialibrary/next/objects/asset/Asset;LQa/e;)V

    .line 90
    .line 91
    .line 92
    const/4 v7, 0x3

    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v4, 0x0

    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-static/range {v3 .. v8}, Lxc/i;->b(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/V;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_4
    iput-object v5, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->v:Ljava/lang/Object;

    .line 105
    .line 106
    iput v2, p0, Lexpo/modules/medialibrary/next/objects/album/Album$b;->u:I

    .line 107
    .line 108
    invoke-static {v1, p0}, Lxc/f;->a(Ljava/util/Collection;LQa/e;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v0, :cond_5

    .line 113
    .line 114
    :goto_2
    return-object v0

    .line 115
    :cond_5
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/medialibrary/next/objects/album/Album$b;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/medialibrary/next/objects/album/Album$b;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/medialibrary/next/objects/album/Album$b;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/medialibrary/next/objects/album/Album$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
