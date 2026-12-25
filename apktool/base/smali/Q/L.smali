.class public final synthetic LQ/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LQ/M;


# direct methods
.method public synthetic constructor <init>(LQ/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ/L;->q:LQ/M;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LQ/L;->q:LQ/M;

    invoke-static {v0}, LQ/M;->b(LQ/M;)LMa/D;

    move-result-object v0

    return-object v0
.end method
