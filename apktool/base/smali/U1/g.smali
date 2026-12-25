.class public final synthetic LU1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LU1/h;


# direct methods
.method public synthetic constructor <init>(LU1/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/g;->q:LU1/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LU1/g;->q:LU1/h;

    invoke-static {v0}, LU1/h;->a(LU1/h;)V

    return-void
.end method
