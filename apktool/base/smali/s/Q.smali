.class public final synthetic Ls/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ls/k;


# direct methods
.method public synthetic constructor <init>(Ls/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls/Q;->q:Ls/k;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/Q;->q:Ls/k;

    invoke-static {v0}, Ls/S;->e(Ls/k;)LMa/D;

    move-result-object v0

    return-object v0
.end method
