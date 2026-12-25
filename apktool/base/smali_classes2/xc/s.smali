.class final Lxc/s;
.super Lxc/B0;
.source "SourceFile"


# instance fields
.field public final u:Lxc/o;


# direct methods
.method public constructor <init>(Lxc/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxc/B0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxc/s;->u:Lxc/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    iget-object p1, p0, Lxc/s;->u:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {p0}, Lxc/B0;->v()Lxc/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lxc/o;->u(Lxc/w0;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lxc/o;->P(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
