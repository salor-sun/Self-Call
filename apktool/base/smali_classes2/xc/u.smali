.class final Lxc/u;
.super Lxc/B0;
.source "SourceFile"

# interfaces
.implements Lxc/t;


# instance fields
.field public final u:Lxc/v;


# direct methods
.method public constructor <init>(Lxc/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxc/B0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxc/u;->u:Lxc/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lxc/B0;->v()Lxc/C0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lxc/C0;->C(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getParent()Lxc/w0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lxc/B0;->v()Lxc/C0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public x(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lxc/u;->u:Lxc/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Lxc/B0;->v()Lxc/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lxc/v;->x0(Lxc/L0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
