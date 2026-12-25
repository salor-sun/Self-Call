.class public LM3/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/A$a;
    }
.end annotation


# instance fields
.field private final a:LM3/p;

.field private final b:LG3/b;


# direct methods
.method public constructor <init>(LM3/p;LG3/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/A;->a:LM3/p;

    .line 5
    .line 6
    iput-object p2, p0, LM3/A;->b:LG3/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;LD3/h;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LM3/A;->d(Ljava/io/InputStream;LD3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;IILD3/h;)LF3/v;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LM3/A;->c(Ljava/io/InputStream;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Ljava/io/InputStream;IILD3/h;)LF3/v;
    .locals 9

    .line 1
    instance-of v0, p1, LM3/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LM3/y;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LM3/y;

    .line 11
    .line 12
    iget-object v1, p0, LM3/A;->b:LG3/b;

    .line 13
    .line 14
    invoke-direct {v0, p1, v1}, LM3/y;-><init>(Ljava/io/InputStream;LG3/b;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    move v1, p1

    .line 19
    move-object p1, v0

    .line 20
    :goto_0
    invoke-static {p1}, LZ3/d;->b(Ljava/io/InputStream;)LZ3/d;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v4, LZ3/i;

    .line 25
    .line 26
    invoke-direct {v4, v2}, LZ3/i;-><init>(Ljava/io/InputStream;)V

    .line 27
    .line 28
    .line 29
    new-instance v8, LM3/A$a;

    .line 30
    .line 31
    invoke-direct {v8, p1, v2}, LM3/A$a;-><init>(LM3/y;LZ3/d;)V

    .line 32
    .line 33
    .line 34
    :try_start_0
    iget-object v3, p0, LM3/A;->a:LM3/p;

    .line 35
    .line 36
    move v5, p2

    .line 37
    move v6, p3

    .line 38
    move-object v7, p4

    .line 39
    invoke-virtual/range {v3 .. v8}, LM3/p;->f(Ljava/io/InputStream;IILD3/h;LM3/p$b;)LF3/v;

    .line 40
    .line 41
    .line 42
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-virtual {v2}, LZ3/d;->e()V

    .line 44
    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, LM3/y;->e()V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-object p2

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object p2, v0

    .line 54
    invoke-virtual {v2}, LZ3/d;->e()V

    .line 55
    .line 56
    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, LM3/y;->e()V

    .line 60
    .line 61
    .line 62
    :cond_2
    throw p2
.end method

.method public d(Ljava/io/InputStream;LD3/h;)Z
    .locals 0

    .line 1
    iget-object p2, p0, LM3/A;->a:LM3/p;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, LM3/p;->p(Ljava/io/InputStream;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
