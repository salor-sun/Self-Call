.class final LAc/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/G;
.implements LAc/c;
.implements LBc/m;


# instance fields
.field private final synthetic q:LAc/G;

.field private final r:Lxc/w0;


# direct methods
.method public constructor <init>(LAc/G;Lxc/w0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAc/u;->q:LAc/G;

    .line 5
    .line 6
    iput-object p2, p0, LAc/u;->r:Lxc/w0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LAc/u;->q:LAc/G;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LAc/w;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(LQa/i;ILzc/a;)LAc/c;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LAc/I;->d(LAc/G;LQa/i;ILzc/a;)LAc/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LAc/u;->q:LAc/G;

    .line 2
    .line 3
    invoke-interface {v0}, LAc/G;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
