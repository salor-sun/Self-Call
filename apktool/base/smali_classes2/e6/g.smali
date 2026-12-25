.class public final Le6/g;
.super LHc/C;
.source "SourceFile"


# instance fields
.field private final b:LHc/C;

.field private final c:Le6/f;

.field private d:J


# direct methods
.method public constructor <init>(LHc/C;Le6/f;)V
    .locals 1

    .line 1
    const-string v0, "requestBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "progressListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LHc/C;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Le6/g;->b:LHc/C;

    .line 15
    .line 16
    iput-object p2, p0, Le6/g;->c:Le6/f;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic g(Le6/g;)Le6/f;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/g;->c:Le6/f;

    .line 2
    .line 3
    return-object p0
.end method

.method private final h(LWc/i;)LWc/Y;
    .locals 2

    .line 1
    invoke-static {}, LWc/c;->a()LWc/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, LWc/i;->p()Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Le6/g$a;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Le6/g$a;-><init>(Le6/g;Ljava/io/OutputStream;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, LWc/b;->d(Ljava/io/OutputStream;)LWc/Y;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method


# virtual methods
.method public a()J
    .locals 4

    .line 1
    iget-wide v0, p0, Le6/g;->d:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Le6/g;->b:LHc/C;

    .line 10
    .line 11
    invoke-virtual {v0}, LHc/C;->a()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Le6/g;->d:J

    .line 16
    .line 17
    :cond_0
    iget-wide v0, p0, Le6/g;->d:J

    .line 18
    .line 19
    return-wide v0
.end method

.method public b()LHc/x;
    .locals 1

    .line 1
    iget-object v0, p0, Le6/g;->b:LHc/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LHc/C;->b()LHc/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(LWc/i;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LWc/c;->a()LWc/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, Le6/g;->h(LWc/i;)LWc/Y;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LWc/b;->a(LWc/Y;)LWc/i;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Le6/g;->a()J

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Le6/g;->b:LHc/C;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, LHc/C;->f(LWc/i;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, LWc/i;->flush()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
