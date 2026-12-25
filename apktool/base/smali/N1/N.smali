.class public final synthetic LN1/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/P;


# direct methods
.method public synthetic constructor <init>(LN1/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/N;->q:LN1/P;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LN1/N;->q:LN1/P;

    invoke-static {v0}, LN1/P;->D(LN1/P;)V

    return-void
.end method
