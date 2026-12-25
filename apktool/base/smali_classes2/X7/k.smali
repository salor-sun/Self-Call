.class abstract LX7/k;
.super LY7/g;
.source "SourceFile"


# instance fields
.field final b:LY7/i;

.field final c:LA7/g;

.field final synthetic d:LX7/m;


# direct methods
.method constructor <init>(LX7/m;LY7/i;LA7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX7/k;->d:LX7/m;

    .line 2
    .line 3
    invoke-direct {p0}, LY7/g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LX7/k;->b:LY7/i;

    .line 7
    .line 8
    iput-object p3, p0, LX7/k;->c:LA7/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public V1(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object p1, p0, LX7/k;->d:LX7/m;

    .line 2
    .line 3
    iget-object p1, p1, LX7/m;->a:LY7/t;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LX7/k;->c:LA7/g;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LY7/t;->r(LA7/g;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, LX7/k;->b:LY7/i;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    new-array v0, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const-string v1, "onGetLaunchReviewFlowInfo"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, LY7/i;->d(Ljava/lang/String;[Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    return-void
.end method
