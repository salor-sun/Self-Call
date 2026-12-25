.class public final synthetic Lj5/d;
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

    iput-object p1, p0, Lj5/d;->q:Lj5/k;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/d;->q:Lj5/k;

    invoke-static {v0}, Lj5/k;->a(Lj5/k;)Lj5/k$a;

    move-result-object v0

    return-object v0
.end method
