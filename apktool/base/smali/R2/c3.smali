.class public LR2/c3;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR2/c3$d;,
        LR2/c3$g;,
        LR2/c3$h;,
        LR2/c3$c;,
        LR2/c3$f;,
        LR2/c3$e;,
        LR2/c3$i;,
        LR2/c3$b;
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/Object;

.field private static final c:Ljava/util/HashMap;


# instance fields
.field private final a:LR2/D3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR2/c3;->b:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LR2/c3;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Ljava/lang/String;LD1/N;Landroid/app/PendingIntent;Lb8/u;Lb8/u;Lb8/u;LR2/c3$d;Landroid/os/Bundle;Landroid/os/Bundle;LG1/g;ZZI)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v1, LR2/c3;->b:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v1

    .line 7
    :try_start_0
    sget-object v0, LR2/c3;->c:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual/range {p0 .. p14}, LR2/c3;->b(Landroid/content/Context;Ljava/lang/String;LD1/N;Landroid/app/PendingIntent;Lb8/u;Lb8/u;Lb8/u;LR2/c3$d;Landroid/os/Bundle;Landroid/os/Bundle;LG1/g;ZZI)LR2/D3;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LR2/c3;->a:LR2/D3;

    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    new-instance p3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string p4, "Session ID must be unique. ID="

    .line 37
    .line 38
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :goto_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw p1
.end method

.method static k(Landroid/net/Uri;)LR2/c3;
    .locals 4

    .line 1
    sget-object v0, LR2/c3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LR2/c3;->c:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LR2/c3;

    .line 25
    .line 26
    invoke-virtual {v2}, LR2/c3;->m()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v3, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-object v2

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    monitor-exit v0

    .line 41
    const/4 p0, 0x0

    .line 42
    return-object p0

    .line 43
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    throw p0
.end method


# virtual methods
.method final a()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->M()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method b(Landroid/content/Context;Ljava/lang/String;LD1/N;Landroid/app/PendingIntent;Lb8/u;Lb8/u;Lb8/u;LR2/c3$d;Landroid/os/Bundle;Landroid/os/Bundle;LG1/g;ZZI)LR2/D3;
    .locals 15

    .line 1
    new-instance v0, LR2/D3;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    move-object/from16 v3, p2

    .line 7
    .line 8
    move-object/from16 v4, p3

    .line 9
    .line 10
    move-object/from16 v5, p4

    .line 11
    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    move-object/from16 v7, p6

    .line 15
    .line 16
    move-object/from16 v8, p7

    .line 17
    .line 18
    move-object/from16 v9, p8

    .line 19
    .line 20
    move-object/from16 v10, p9

    .line 21
    .line 22
    move-object/from16 v11, p10

    .line 23
    .line 24
    move-object/from16 v12, p11

    .line 25
    .line 26
    move/from16 v13, p12

    .line 27
    .line 28
    move/from16 v14, p13

    .line 29
    .line 30
    invoke-direct/range {v0 .. v14}, LR2/D3;-><init>(LR2/c3;Landroid/content/Context;Ljava/lang/String;LD1/N;Landroid/app/PendingIntent;Lb8/u;Lb8/u;Lb8/u;LR2/c3$d;Landroid/os/Bundle;Landroid/os/Bundle;LG1/g;ZZ)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public c()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->b0()Lb8/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->c0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method e()LR2/D3;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    return-object v0
.end method

.method final f()Landroid/os/IBinder;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->d0()Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->e0()Lb8/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()LR2/c3$g;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->f0()LR2/c3$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i()Landroid/media/session/MediaSession$Token;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->g0()Landroid/media/session/MediaSession$Token;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j()LD1/N;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->j0()LR2/I6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LD1/w;->R0()LD1/N;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final l()LR2/T6;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->m0()LR2/T6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method final m()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->n0()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method final n(LR2/q;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LR2/D3;->N(LR2/q;LR2/c3$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D3;->t0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final p()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, LR2/c3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    sget-object v1, LR2/c3;->c:Ljava/util/HashMap;

    .line 5
    .line 6
    iget-object v2, p0, LR2/c3;->a:LR2/D3;

    .line 7
    .line 8
    invoke-virtual {v2}, LR2/D3;->c0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    :try_start_2
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 17
    .line 18
    invoke-virtual {v0}, LR2/D3;->L0()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 24
    :try_start_4
    throw v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 25
    :catch_0
    return-void
.end method

.method public final q(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "layout must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 7
    .line 8
    invoke-static {p1}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LR2/D3;->P0(Lb8/u;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method final r(LR2/c3$h;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/c3;->a:LR2/D3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LR2/D3;->Q0(LR2/c3$h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
