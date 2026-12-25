.class public final LNc/h;
.super LHc/E;
.source "SourceFile"


# instance fields
.field private final r:Ljava/lang/String;

.field private final s:J

.field private final t:LWc/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLWc/j;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LHc/E;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LNc/h;->r:Ljava/lang/String;

    .line 10
    .line 11
    iput-wide p2, p0, LNc/h;->s:J

    .line 12
    .line 13
    iput-object p4, p0, LNc/h;->t:LWc/j;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public P0()LWc/j;
    .locals 1

    .line 1
    iget-object v0, p0, LNc/h;->t:LWc/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()J
    .locals 2

    .line 1
    iget-wide v0, p0, LNc/h;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public m()LHc/x;
    .locals 2

    .line 1
    iget-object v0, p0, LNc/h;->r:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LHc/x;->e:LHc/x$a;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LHc/x$a;->c(Ljava/lang/String;)LHc/x;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method
