.class public final synthetic Lu8/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lu8/m;


# direct methods
.method public synthetic constructor <init>(Lu8/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu8/l;->q:Lu8/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lu8/l;->q:Lu8/m;

    invoke-static {v0}, Lu8/m;->a(Lu8/m;)V

    return-void
.end method
