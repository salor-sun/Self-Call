.class public final synthetic Lg2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lg2/l;


# direct methods
.method public synthetic constructor <init>(Lg2/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg2/j;->q:Lg2/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/j;->q:Lg2/l;

    invoke-static {v0}, Lg2/l;->a(Lg2/l;)V

    return-void
.end method
