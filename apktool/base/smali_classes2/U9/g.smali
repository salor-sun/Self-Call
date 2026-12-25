.class public abstract LU9/g;
.super LU9/a;
.source "SourceFile"


# instance fields
.field private g:LU9/k;


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lca/b;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "desiredArgsTypes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LU9/a;-><init>(Ljava/lang/String;[Lca/b;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LU9/m;->r:LU9/m;

    .line 15
    .line 16
    iput-object p1, p0, LU9/g;->g:LU9/k;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method protected final m()LU9/k;
    .locals 1

    .line 1
    iget-object v0, p0, LU9/g;->g:LU9/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(LU9/m;)LU9/g;
    .locals 1

    .line 1
    const-string v0, "queue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU9/g;->g:LU9/k;

    .line 7
    .line 8
    return-object p0
.end method
