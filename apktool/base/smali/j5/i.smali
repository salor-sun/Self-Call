.class public final synthetic Lj5/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lj5/k;

.field public final synthetic r:Lj5/k$a;


# direct methods
.method public synthetic constructor <init>(Lj5/k;Lj5/k$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/i;->q:Lj5/k;

    iput-object p2, p0, Lj5/i;->r:Lj5/k$a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lj5/i;->q:Lj5/k;

    iget-object v1, p0, Lj5/i;->r:Lj5/k$a;

    invoke-static {v0, v1}, Lj5/k$a;->i(Lj5/k;Lj5/k$a;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
