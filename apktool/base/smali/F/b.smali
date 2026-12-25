.class public final LF/b;
.super LF/l;
.source "SourceFile"

# interfaces
.implements LG/q1;


# instance fields
.field private final r:Z

.field private final s:F

.field private final t:LG/c2;

.field private final u:LG/c2;

.field private final v:LQ/H;


# direct methods
.method private constructor <init>(ZFLG/c2;LG/c2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p4}, LF/l;-><init>(ZLG/c2;)V

    .line 3
    iput-boolean p1, p0, LF/b;->r:Z

    .line 4
    iput p2, p0, LF/b;->s:F

    .line 5
    iput-object p3, p0, LF/b;->t:LG/c2;

    .line 6
    iput-object p4, p0, LF/b;->u:LG/c2;

    .line 7
    invoke-static {}, LG/Q1;->d()LQ/H;

    move-result-object p1

    iput-object p1, p0, LF/b;->v:LQ/H;

    return-void
.end method

.method public synthetic constructor <init>(ZFLG/c2;LG/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LF/b;-><init>(ZFLG/c2;LG/c2;)V

    return-void
.end method

.method public static final synthetic i(LF/b;)LQ/H;
    .locals 0

    .line 1
    iget-object p0, p0, LF/b;->v:LQ/H;

    .line 2
    .line 3
    return-object p0
.end method

.method private final j(Lc0/f;J)V
    .locals 11

    .line 1
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LF/g;

    .line 28
    .line 29
    iget-object v2, p0, LF/b;->u:LG/c2;

    .line 30
    .line 31
    invoke-interface {v2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, LF/f;

    .line 36
    .line 37
    invoke-virtual {v2}, LF/f;->b()F

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const/4 v2, 0x0

    .line 42
    cmpg-float v2, v5, v2

    .line 43
    .line 44
    if-nez v2, :cond_0

    .line 45
    .line 46
    move-wide v3, p2

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const/16 v9, 0xe

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    move-wide v3, p2

    .line 55
    invoke-static/range {v3 .. v10}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 56
    .line 57
    .line 58
    move-result-wide p2

    .line 59
    invoke-virtual {v1, p1, p2, p3}, LF/g;->e(Lc0/f;J)V

    .line 60
    .line 61
    .line 62
    :goto_1
    move-wide p2, v3

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Lc0/c;)V
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF/b;->t:LG/c2;

    .line 7
    .line 8
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, La0/Z;

    .line 13
    .line 14
    invoke-virtual {v0}, La0/Z;->u()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-interface {p1}, Lc0/c;->g1()V

    .line 19
    .line 20
    .line 21
    iget v2, p0, LF/b;->s:F

    .line 22
    .line 23
    invoke-virtual {p0, p1, v2, v0, v1}, LF/l;->f(Lc0/f;FJ)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1, v0, v1}, LF/b;->j(Lc0/f;J)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ/H;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ/H;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Lw/n;Lxc/N;)V
    .locals 9

    .line 1
    const-string v0, "interaction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, LF/g;

    .line 38
    .line 39
    invoke-virtual {v1}, LF/g;->h()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-boolean v0, p0, LF/b;->r:Z

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Lw/n;->a()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    invoke-static {v2, v3}, LZ/e;->d(J)LZ/e;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object v0, v1

    .line 58
    :goto_1
    new-instance v2, LF/g;

    .line 59
    .line 60
    iget v3, p0, LF/b;->s:F

    .line 61
    .line 62
    iget-boolean v4, p0, LF/b;->r:Z

    .line 63
    .line 64
    invoke-direct {v2, v0, v3, v4, v1}, LF/g;-><init>(LZ/e;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 68
    .line 69
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    new-instance v6, LF/b$a;

    .line 73
    .line 74
    invoke-direct {v6, v2, p0, p1, v1}, LF/b$a;-><init>(LF/g;LF/b;Lw/n;LQa/e;)V

    .line 75
    .line 76
    .line 77
    const/4 v7, 0x3

    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v5, 0x0

    .line 81
    move-object v3, p2

    .line 82
    invoke-static/range {v3 .. v8}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public g(Lw/n;)V
    .locals 1

    .line 1
    const-string v0, "interaction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF/b;->v:LQ/H;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LQ/H;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LF/g;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, LF/g;->h()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
