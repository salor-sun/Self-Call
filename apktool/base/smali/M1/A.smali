.class public final synthetic LM1/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LM1/x0;


# direct methods
.method public synthetic constructor <init>(LM1/x0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/A;->q:LM1/x0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LM1/A;->q:LM1/x0;

    invoke-static {v0}, LM1/x0;->p1(LM1/x0;)V

    return-void
.end method
