.class public final synthetic Lj5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lj5/k;


# direct methods
.method public synthetic constructor <init>(Lj5/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/e;->q:Lj5/k;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/e;->q:Lj5/k;

    invoke-static {v0}, Lj5/k$a;->g(Lj5/k;)Le4/k;

    move-result-object v0

    return-object v0
.end method
