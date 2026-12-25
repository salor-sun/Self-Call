.class final Lwa/g$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lwa/g;->c(Ljava/lang/String;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field final synthetic x:Lwa/g;

.field final synthetic y:Ljava/lang/String;


# direct methods
.method constructor <init>(Lwa/g;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/g$a;->x:Lwa/g;

    .line 2
    .line 3
    iput-object p2, p0, Lwa/g$a;->y:Ljava/lang/String;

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
    new-instance p1, Lwa/g$a;

    .line 2
    .line 3
    iget-object v0, p0, Lwa/g$a;->x:Lwa/g;

    .line 4
    .line 5
    iget-object v1, p0, Lwa/g$a;->y:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lwa/g$a;-><init>(Lwa/g;Ljava/lang/String;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    iget v1, p0, Lwa/g$a;->w:I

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
    goto :goto_3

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
    iget-object v1, p0, Lwa/g$a;->v:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p0, Lwa/g$a;->u:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Landroid/content/ContentResolver;

    .line 37
    .line 38
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    check-cast p1, LAa/a;

    .line 42
    .line 43
    invoke-virtual {p1}, LAa/a;->m()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v1, p0, Lwa/g$a;->u:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Landroid/content/ContentResolver;

    .line 51
    .line 52
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lwa/g$a;->x:Lwa/g;

    .line 60
    .line 61
    invoke-static {p1}, Lwa/g;->q(Lwa/g;)Landroid/content/ContentResolver;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v1, p0, Lwa/g$a;->x:Lwa/g;

    .line 66
    .line 67
    iput-object p1, p0, Lwa/g$a;->u:Ljava/lang/Object;

    .line 68
    .line 69
    iput v4, p0, Lwa/g$a;->w:I

    .line 70
    .line 71
    invoke-virtual {v1, p0}, Lwa/g;->h(LQa/e;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-ne v1, v0, :cond_4

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    move-object v6, v1

    .line 79
    move-object v1, p1

    .line 80
    move-object p1, v6

    .line 81
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 82
    .line 83
    iget-object v4, p0, Lwa/g$a;->x:Lwa/g;

    .line 84
    .line 85
    iput-object v1, p0, Lwa/g$a;->u:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object p1, p0, Lwa/g$a;->v:Ljava/lang/Object;

    .line 88
    .line 89
    iput v3, p0, Lwa/g$a;->w:I

    .line 90
    .line 91
    invoke-virtual {v4, p0}, Lwa/g;->g(LQa/e;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-ne v3, v0, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    move-object v6, v1

    .line 99
    move-object v1, p1

    .line 100
    move-object p1, v3

    .line 101
    move-object v3, v6

    .line 102
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 103
    .line 104
    iget-object v4, p0, Lwa/g$a;->y:Ljava/lang/String;

    .line 105
    .line 106
    const/4 v5, 0x0

    .line 107
    iput-object v5, p0, Lwa/g$a;->u:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object v5, p0, Lwa/g$a;->v:Ljava/lang/Object;

    .line 110
    .line 111
    iput v2, p0, Lwa/g$a;->w:I

    .line 112
    .line 113
    invoke-static {v3, v1, p1, v4, p0}, Lta/b;->b(Landroid/content/ContentResolver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_6

    .line 118
    .line 119
    :goto_2
    return-object v0

    .line 120
    :cond_6
    :goto_3
    check-cast p1, Landroid/net/Uri;

    .line 121
    .line 122
    iget-object v0, p0, Lwa/g$a;->x:Lwa/g;

    .line 123
    .line 124
    invoke-static {v0}, Lwa/g;->q(Lwa/g;)Landroid/content/ContentResolver;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v1, p0, Lwa/g$a;->x:Lwa/g;

    .line 129
    .line 130
    invoke-virtual {v1}, Lwa/g;->a()Landroid/net/Uri;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v0, v1, p1}, Lta/e;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/net/Uri;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lwa/g$a;->x:Lwa/g;

    .line 138
    .line 139
    invoke-static {v0}, Lwa/g;->q(Lwa/g;)Landroid/content/ContentResolver;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v0, p1}, Lta/b;->c(Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 144
    .line 145
    .line 146
    new-instance v0, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 147
    .line 148
    iget-object v1, p0, Lwa/g$a;->x:Lwa/g;

    .line 149
    .line 150
    invoke-static {v1}, Lwa/g;->r(Lwa/g;)Ljava/lang/ref/WeakReference;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v1}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-direct {v0, p1, v1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;-><init>(Landroid/net/Uri;Landroid/content/Context;)V

    .line 159
    .line 160
    .line 161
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
    invoke-virtual {p0, p1, p2}, Lwa/g$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lwa/g$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lwa/g$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lwa/g$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
