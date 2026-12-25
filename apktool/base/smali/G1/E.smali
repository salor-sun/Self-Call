.class public final synthetic LG1/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LG1/A$d;


# direct methods
.method public synthetic constructor <init>(LG1/A$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/E;->q:LG1/A$d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LG1/E;->q:LG1/A$d;

    invoke-static {v0}, LG1/A$d;->a(LG1/A$d;)V

    return-void
.end method
