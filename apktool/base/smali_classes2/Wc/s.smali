.class public LWc/s;
.super LWc/b0;
.source "SourceFile"


# instance fields
.field private f:LWc/b0;


# direct methods
.method public constructor <init>(LWc/b0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LWc/b0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LWc/s;->f:LWc/b0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()LWc/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->a()LWc/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()LWc/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->b()LWc/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()J
    .locals 2

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->c()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d(J)LWc/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LWc/b0;->d(J)LWc/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g(JLjava/util/concurrent/TimeUnit;)LWc/b0;
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, LWc/b0;->g(JLjava/util/concurrent/TimeUnit;)LWc/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public h()J
    .locals 2

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/b0;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final i()LWc/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LWc/s;->f:LWc/b0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(LWc/b0;)LWc/s;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LWc/s;->f:LWc/b0;

    .line 7
    .line 8
    return-object p0
.end method
