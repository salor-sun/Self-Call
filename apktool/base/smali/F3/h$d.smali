.class LF3/h$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field private a:LD3/f;

.field private b:LD3/k;

.field private c:LF3/u;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LF3/h$d;->a:LD3/f;

    .line 3
    .line 4
    iput-object v0, p0, LF3/h$d;->b:LD3/k;

    .line 5
    .line 6
    iput-object v0, p0, LF3/h$d;->c:LF3/u;

    .line 7
    .line 8
    return-void
.end method

.method b(LF3/h$e;LD3/h;)V
    .locals 4

    .line 1
    const-string v0, "DecodeJob.encode"

    .line 2
    .line 3
    invoke-static {v0}, La4/b;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-interface {p1}, LF3/h$e;->a()LH3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, LF3/h$d;->a:LD3/f;

    .line 11
    .line 12
    new-instance v1, LF3/e;

    .line 13
    .line 14
    iget-object v2, p0, LF3/h$d;->b:LD3/k;

    .line 15
    .line 16
    iget-object v3, p0, LF3/h$d;->c:LF3/u;

    .line 17
    .line 18
    invoke-direct {v1, v2, v3, p2}, LF3/e;-><init>(LD3/d;Ljava/lang/Object;LD3/h;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, LH3/a;->b(LD3/f;LH3/a$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LF3/h$d;->c:LF3/u;

    .line 25
    .line 26
    invoke-virtual {p1}, LF3/u;->g()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, La4/b;->e()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    iget-object p2, p0, LF3/h$d;->c:LF3/u;

    .line 35
    .line 36
    invoke-virtual {p2}, LF3/u;->g()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, La4/b;->e()V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method c()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h$d;->c:LF3/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method d(LD3/f;LD3/k;LF3/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/h$d;->a:LD3/f;

    .line 2
    .line 3
    iput-object p2, p0, LF3/h$d;->b:LD3/k;

    .line 4
    .line 5
    iput-object p3, p0, LF3/h$d;->c:LF3/u;

    .line 6
    .line 7
    return-void
.end method
