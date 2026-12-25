.class public final synthetic Lj5/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lj5/k$a;

.field public final synthetic r:Lj5/k;


# direct methods
.method public synthetic constructor <init>(Lj5/k$a;Lj5/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/j;->q:Lj5/k$a;

    iput-object p2, p0, Lj5/j;->r:Lj5/k;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lj5/j;->q:Lj5/k$a;

    iget-object v1, p0, Lj5/j;->r:Lj5/k;

    invoke-static {v0, v1}, Lj5/k$a;->h(Lj5/k$a;Lj5/k;)Lj4/g;

    move-result-object v0

    return-object v0
.end method
