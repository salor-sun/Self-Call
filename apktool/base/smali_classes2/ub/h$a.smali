.class Lub/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lub/h;-><init>(Lhc/n;Lrb/m;Lsb/h;LQb/f;Lic/N0;ZILrb/h0;Lrb/k0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Lhc/n;

.field final synthetic r:Lrb/k0;

.field final synthetic s:Lub/h;


# direct methods
.method constructor <init>(Lub/h;Lhc/n;Lrb/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lub/h$a;->s:Lub/h;

    .line 2
    .line 3
    iput-object p2, p0, Lub/h$a;->q:Lhc/n;

    .line 4
    .line 5
    iput-object p3, p0, Lub/h$a;->r:Lrb/k0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Lic/v0;
    .locals 4

    .line 1
    new-instance v0, Lub/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lub/h$a;->s:Lub/h;

    .line 4
    .line 5
    iget-object v2, p0, Lub/h$a;->q:Lhc/n;

    .line 6
    .line 7
    iget-object v3, p0, Lub/h$a;->r:Lrb/k0;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lub/h$c;-><init>(Lub/h;Lhc/n;Lrb/k0;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lub/h$a;->a()Lic/v0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
