.class final Lwa/d$l;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lwa/d;->j(Ljava/lang/String;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lwa/d;

.field final synthetic w:Ljava/lang/String;


# direct methods
.method constructor <init>(Lwa/d;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/d$l;->v:Lwa/d;

    .line 2
    .line 3
    iput-object p2, p0, Lwa/d$l;->w:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, Lwa/d$l;

    .line 2
    .line 3
    iget-object v0, p0, Lwa/d$l;->v:Lwa/d;

    .line 4
    .line 5
    iget-object v1, p0, Lwa/d$l;->w:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lwa/d$l;-><init>(Lwa/d;Ljava/lang/String;LQa/e;)V

    .line 8
    .line 9
    .line 10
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
    iget v1, p0, Lwa/d$l;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v2, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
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
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lwa/d$l;->v:Lwa/d;

    .line 36
    .line 37
    invoke-static {p1}, Lwa/d;->q(Lwa/d;)Landroid/content/ContentResolver;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v1, p0, Lwa/d$l;->v:Lwa/d;

    .line 42
    .line 43
    invoke-virtual {v1}, Lwa/d;->a()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput v2, p0, Lwa/d$l;->u:I

    .line 48
    .line 49
    invoke-static {p1, v1, p0}, Lta/b;->i(Landroid/content/ContentResolver;Landroid/net/Uri;LQa/e;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p1, :cond_6

    .line 59
    .line 60
    new-instance v1, Ljava/io/File;

    .line 61
    .line 62
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Ljava/io/File;

    .line 66
    .line 67
    iget-object v5, p0, Lwa/d$l;->w:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v5}, LAa/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-direct {v2, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v1, v2}, Lsa/b;->c(Ljava/io/File;Ljava/io/File;)Ljava/io/File;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iget-object v2, p0, Lwa/d$l;->v:Lwa/d;

    .line 81
    .line 82
    invoke-static {v2}, Lwa/d;->q(Lwa/d;)Landroid/content/ContentResolver;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v2, p1}, Lta/b;->a(Landroid/content/ContentResolver;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lla/p;->a:Lla/p;

    .line 90
    .line 91
    iget-object v2, p0, Lwa/d$l;->v:Lwa/d;

    .line 92
    .line 93
    invoke-static {v2}, Lwa/d;->r(Lwa/d;)Ljava/lang/ref/WeakReference;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v2}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    filled-new-array {v1}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iput v3, p0, Lwa/d$l;->u:I

    .line 110
    .line 111
    invoke-virtual {p1, v2, v1, v4, p0}, Lla/p;->o(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-ne p1, v0, :cond_4

    .line 116
    .line 117
    :goto_1
    return-object v0

    .line 118
    :cond_4
    :goto_2
    check-cast p1, Lkotlin/Pair;

    .line 119
    .line 120
    invoke-virtual {p1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Landroid/net/Uri;

    .line 125
    .line 126
    iget-object v0, p0, Lwa/d$l;->v:Lwa/d;

    .line 127
    .line 128
    if-eqz p1, :cond_5

    .line 129
    .line 130
    invoke-static {v0, p1}, Lwa/d;->s(Lwa/d;Landroid/net/Uri;)V

    .line 131
    .line 132
    .line 133
    sget-object p1, LMa/D;->a:LMa/D;

    .line 134
    .line 135
    return-object p1

    .line 136
    :cond_5
    new-instance p1, Lra/d;

    .line 137
    .line 138
    const-string v0, "Could not create a new asset while moving the old one"

    .line 139
    .line 140
    invoke-direct {p1, v0, v4, v3, v4}, Lra/d;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 141
    .line 142
    .line 143
    throw p1

    .line 144
    :cond_6
    new-instance p1, Lra/e;

    .line 145
    .line 146
    const-string v0, "Asset path"

    .line 147
    .line 148
    invoke-direct {p1, v0, v4, v3, v4}, Lra/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 149
    .line 150
    .line 151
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
    invoke-virtual {p0, p1, p2}, Lwa/d$l;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lwa/d$l;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lwa/d$l;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lwa/d$l;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
