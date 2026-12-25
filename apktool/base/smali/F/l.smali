.class public abstract LF/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu/n;


# instance fields
.field private final q:LF/p;


# direct methods
.method public constructor <init>(ZLG/c2;)V
    .locals 1

    .line 1
    const-string v0, "rippleAlpha"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LF/p;

    .line 10
    .line 11
    invoke-direct {v0, p1, p2}, LF/p;-><init>(ZLG/c2;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LF/l;->q:LF/p;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public abstract e(Lw/n;Lxc/N;)V
.end method

.method public final f(Lc0/f;FJ)V
    .locals 1

    .line 1
    const-string v0, "$receiver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF/l;->q:LF/p;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3, p4}, LF/p;->b(Lc0/f;FJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract g(Lw/n;)V
.end method

.method public final h(Lw/h;Lxc/N;)V
    .locals 1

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
    iget-object v0, p0, LF/l;->q:LF/p;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, LF/p;->c(Lw/h;Lxc/N;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
