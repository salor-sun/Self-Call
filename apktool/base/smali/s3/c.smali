.class public final synthetic Ls3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ls3/d;


# direct methods
.method public synthetic constructor <init>(Ls3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls3/c;->q:Ls3/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ls3/c;->q:Ls3/d;

    invoke-static {v0}, Ls3/d;->b(Ls3/d;)Lf3/k;

    move-result-object v0

    return-object v0
.end method
