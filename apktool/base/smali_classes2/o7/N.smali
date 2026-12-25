.class public final Lo7/N;
.super Lz7/d;
.source "SourceFile"

# interfaces
.implements Ln7/f$a;
.implements Ln7/f$b;


# static fields
.field private static final i:Ln7/a$a;


# instance fields
.field private final b:Landroid/content/Context;

.field private final c:Landroid/os/Handler;

.field private final d:Ln7/a$a;

.field private final e:Ljava/util/Set;

.field private final f:Lp7/d;

.field private g:Ly7/e;

.field private h:Lo7/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ly7/d;->c:Ln7/a$a;

    .line 2
    .line 3
    sput-object v0, Lo7/N;->i:Ln7/a$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lp7/d;)V
    .locals 1

    .line 1
    sget-object v0, Lo7/N;->i:Ln7/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lz7/d;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo7/N;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p2, p0, Lo7/N;->c:Landroid/os/Handler;

    .line 9
    .line 10
    const-string p1, "ClientSettings must not be null"

    .line 11
    .line 12
    invoke-static {p3, p1}, Lp7/n;->g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lp7/d;

    .line 17
    .line 18
    iput-object p1, p0, Lo7/N;->f:Lp7/d;

    .line 19
    .line 20
    invoke-virtual {p3}, Lp7/d;->e()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lo7/N;->e:Ljava/util/Set;

    .line 25
    .line 26
    iput-object v0, p0, Lo7/N;->d:Ln7/a$a;

    .line 27
    .line 28
    return-void
.end method

.method static bridge synthetic p2(Lo7/N;)Lo7/M;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/N;->h:Lo7/M;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic q2(Lo7/N;Lz7/l;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lz7/l;->a()Lm7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm7/a;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lz7/l;->b()Lp7/H;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lp7/n;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lp7/H;

    .line 20
    .line 21
    invoke-virtual {p1}, Lp7/H;->a()Lm7/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lm7/a;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Ljava/lang/Exception;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "SignInCoordinator"

    .line 41
    .line 42
    const-string v3, "Sign-in succeeded with resolve account failure: "

    .line 43
    .line 44
    invoke-virtual {v3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {v2, p1, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lo7/N;->h:Lo7/M;

    .line 52
    .line 53
    invoke-interface {p1, v0}, Lo7/M;->b(Lm7/a;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lo7/N;->g:Ly7/e;

    .line 57
    .line 58
    invoke-interface {p0}, Ln7/a$f;->f()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    iget-object v0, p0, Lo7/N;->h:Lo7/M;

    .line 63
    .line 64
    invoke-virtual {p1}, Lp7/H;->b()Lp7/i;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object v1, p0, Lo7/N;->e:Ljava/util/Set;

    .line 69
    .line 70
    invoke-interface {v0, p1, v1}, Lo7/M;->a(Lp7/i;Ljava/util/Set;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object p1, p0, Lo7/N;->h:Lo7/M;

    .line 75
    .line 76
    invoke-interface {p1, v0}, Lo7/M;->b(Lm7/a;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    iget-object p0, p0, Lo7/N;->g:Ly7/e;

    .line 80
    .line 81
    invoke-interface {p0}, Ln7/a$f;->f()V

    .line 82
    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final W1(Lz7/l;)V
    .locals 1

    .line 1
    new-instance v0, Lo7/L;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lo7/L;-><init>(Lo7/N;Lz7/l;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lo7/N;->c:Landroid/os/Handler;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r2(Lo7/M;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lo7/N;->g:Ly7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ln7/a$f;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lo7/N;->f:Lp7/d;

    .line 9
    .line 10
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lp7/d;->i(Ljava/lang/Integer;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lo7/N;->d:Ln7/a$a;

    .line 22
    .line 23
    iget-object v3, p0, Lo7/N;->b:Landroid/content/Context;

    .line 24
    .line 25
    iget-object v0, p0, Lo7/N;->c:Landroid/os/Handler;

    .line 26
    .line 27
    iget-object v5, p0, Lo7/N;->f:Lp7/d;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v5}, Lp7/d;->f()Ly7/a;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    move-object v8, p0

    .line 38
    move-object v7, p0

    .line 39
    invoke-virtual/range {v2 .. v8}, Ln7/a$a;->a(Landroid/content/Context;Landroid/os/Looper;Lp7/d;Ljava/lang/Object;Ln7/f$a;Ln7/f$b;)Ln7/a$f;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, v7, Lo7/N;->g:Ly7/e;

    .line 44
    .line 45
    iput-object p1, v7, Lo7/N;->h:Lo7/M;

    .line 46
    .line 47
    iget-object p1, v7, Lo7/N;->e:Ljava/util/Set;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p1, v7, Lo7/N;->g:Ly7/e;

    .line 59
    .line 60
    invoke-interface {p1}, Ly7/e;->j()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    :goto_0
    iget-object p1, v7, Lo7/N;->c:Landroid/os/Handler;

    .line 65
    .line 66
    new-instance v0, Lo7/K;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Lo7/K;-><init>(Lo7/N;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final s2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/N;->g:Ly7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ln7/a$f;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final t(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lo7/N;->g:Ly7/e;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Ly7/e;->b(Lz7/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/N;->h:Lo7/M;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lo7/M;->d(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final z(Lm7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/N;->h:Lo7/M;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lo7/M;->b(Lm7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
