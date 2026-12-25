.class final Lxa/c$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxa/c;->a(Landroid/net/Uri;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lxa/c;

.field final synthetic x:Landroid/net/Uri;

.field final synthetic y:Ljava/lang/String;


# direct methods
.method constructor <init>(Lxa/c;Landroid/net/Uri;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxa/c$a;->w:Lxa/c;

    .line 2
    .line 3
    iput-object p2, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 4
    .line 5
    iput-object p3, p0, Lxa/c$a;->y:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, Lxa/c$a;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/c$a;->w:Lxa/c;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v3, p0, Lxa/c$a;->y:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lxa/c$a;-><init>(Lxa/c;Landroid/net/Uri;Ljava/lang/String;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lxa/c$a;->v:Ljava/lang/Object;

    .line 13
    .line 14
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
    iget v1, p0, Lxa/c$a;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lxa/c$a;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lxc/N;

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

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
    iget-object p1, p0, Lxa/c$a;->v:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, Lxc/N;

    .line 34
    .line 35
    iget-object v1, p0, Lxa/c$a;->w:Lxa/c;

    .line 36
    .line 37
    invoke-static {v1}, Lxa/c;->b(Lxa/c;)Landroid/content/ContentResolver;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v3, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    invoke-static {v1}, LAa/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    sget-object v1, LAa/a;->b:LAa/a$a;

    .line 55
    .line 56
    iget-object v3, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 57
    .line 58
    invoke-virtual {v1, v3}, LAa/a$a;->a(Landroid/net/Uri;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_0
    iget-object v3, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 63
    .line 64
    invoke-virtual {v3}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    const-string v3, ""

    .line 71
    .line 72
    :cond_3
    iget-object v4, p0, Lxa/c$a;->y:Ljava/lang/String;

    .line 73
    .line 74
    if-nez v4, :cond_4

    .line 75
    .line 76
    sget-object v4, LAa/b;->b:LAa/b$a;

    .line 77
    .line 78
    const/4 v5, 0x2

    .line 79
    const/4 v6, 0x0

    .line 80
    invoke-static {v4, v1, v6, v5, v6}, LAa/b$a;->b(LAa/b$a;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    :cond_4
    iget-object v5, p0, Lxa/c$a;->w:Lxa/c;

    .line 85
    .line 86
    invoke-static {v5}, Lxa/c;->b(Lxa/c;)Landroid/content/ContentResolver;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    iput-object p1, p0, Lxa/c$a;->v:Ljava/lang/Object;

    .line 91
    .line 92
    iput v2, p0, Lxa/c$a;->u:I

    .line 93
    .line 94
    invoke-static {v5, v3, v1, v4, p0}, Lta/b;->b(Landroid/content/ContentResolver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-ne v1, v0, :cond_5

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_5
    move-object v0, p1

    .line 102
    move-object p1, v1

    .line 103
    :goto_1
    check-cast p1, Landroid/net/Uri;

    .line 104
    .line 105
    invoke-static {v0}, Lxc/O;->f(Lxc/N;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lxa/c$a;->w:Lxa/c;

    .line 109
    .line 110
    invoke-static {v1}, Lxa/c;->b(Lxa/c;)Landroid/content/ContentResolver;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    iget-object v2, p0, Lxa/c$a;->x:Landroid/net/Uri;

    .line 115
    .line 116
    invoke-static {v1, v2, p1}, Lta/e;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/net/Uri;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v0}, Lxc/O;->f(Lxc/N;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lxa/c$a;->w:Lxa/c;

    .line 123
    .line 124
    invoke-static {v0}, Lxa/c;->b(Lxa/c;)Landroid/content/ContentResolver;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0, p1}, Lta/b;->c(Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 129
    .line 130
    .line 131
    new-instance v0, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 132
    .line 133
    iget-object v1, p0, Lxa/c$a;->w:Lxa/c;

    .line 134
    .line 135
    invoke-static {v1}, Lxa/c;->c(Lxa/c;)Ljava/lang/ref/WeakReference;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v1}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-direct {v0, p1, v1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;-><init>(Landroid/net/Uri;Landroid/content/Context;)V

    .line 144
    .line 145
    .line 146
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lxa/c$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lxa/c$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lxa/c$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lxa/c$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
