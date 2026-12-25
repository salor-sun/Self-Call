.class public final synthetic LM8/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LM8/i0;


# direct methods
.method public synthetic constructor <init>(LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/d0;->q:LM8/i0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/d0;->q:LM8/i0;

    invoke-static {v0}, LM8/i0;->y(LM8/i0;)LM8/i0$f;

    move-result-object v0

    return-object v0
.end method
