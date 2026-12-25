.class final Loa/c$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Loa/c;->g(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field private synthetic w:Ljava/lang/Object;

.field final synthetic x:Loa/c;


# direct methods
.method constructor <init>(Loa/c;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Loa/c$a;->x:Loa/c;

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
    new-instance v0, Loa/c$a;

    .line 2
    .line 3
    iget-object v1, p0, Loa/c$a;->x:Loa/c;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Loa/c$a;-><init>(Loa/c;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Loa/c$a;->w:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Loa/c$a;->v:I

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
    iget-object v1, p0, Loa/c$a;->u:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Landroid/net/Uri;

    .line 30
    .line 31
    iget-object v3, p0, Loa/c$a;->w:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, Lxc/N;

    .line 34
    .line 35
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Loa/c$a;->w:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lxc/N;

    .line 45
    .line 46
    iget-object v1, p0, Loa/c$a;->x:Loa/c;

    .line 47
    .line 48
    invoke-static {v1}, Loa/c;->a(Loa/c;)Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_6

    .line 53
    .line 54
    iget-object v4, p0, Loa/c$a;->x:Loa/c;

    .line 55
    .line 56
    new-instance v5, Ljava/io/File;

    .line 57
    .line 58
    iget-object v6, p0, Loa/c$a;->x:Loa/c;

    .line 59
    .line 60
    invoke-static {v6}, Loa/c;->c(Loa/c;)Landroid/net/Uri;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v6}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Loa/c$a;->w:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object v1, p0, Loa/c$a;->u:Ljava/lang/Object;

    .line 77
    .line 78
    iput v3, p0, Loa/c$a;->v:I

    .line 79
    .line 80
    invoke-static {v4, v5, v1, p0}, Loa/c;->e(Loa/c;Ljava/io/File;Landroid/net/Uri;LQa/e;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-ne v3, v0, :cond_3

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move-object v3, p1

    .line 88
    :goto_0
    invoke-interface {v3}, Lxc/N;->getCoroutineContext()LQa/i;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1}, Lxc/z0;->i(LQa/i;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Loa/c$a;->x:Loa/c;

    .line 96
    .line 97
    invoke-static {p1}, Loa/c;->d(Loa/c;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    const/4 v3, 0x0

    .line 102
    if-eqz p1, :cond_5

    .line 103
    .line 104
    invoke-static {v1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v4

    .line 108
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    filled-new-array {p1}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iget-object v1, p0, Loa/c$a;->x:Loa/c;

    .line 117
    .line 118
    invoke-static {v1}, Loa/c;->b(Loa/c;)Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    iput-object v3, p0, Loa/c$a;->w:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object v3, p0, Loa/c$a;->u:Ljava/lang/Object;

    .line 125
    .line 126
    iput v2, p0, Loa/c$a;->v:I

    .line 127
    .line 128
    const-string v2, "_id=?"

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    invoke-static {v1, v2, p1, v3, p0}, Loa/a;->h(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-ne p1, v0, :cond_4

    .line 136
    .line 137
    :goto_1
    return-object v0

    .line 138
    :cond_4
    return-object p1

    .line 139
    :cond_5
    return-object v3

    .line 140
    :cond_6
    new-instance p1, Lla/h;

    .line 141
    .line 142
    invoke-direct {p1}, Lla/h;-><init>()V

    .line 143
    .line 144
    .line 145
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loa/c$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Loa/c$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Loa/c$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Loa/c$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
