.class public final synthetic Lp6/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lp6/g$c;


# direct methods
.method public synthetic constructor <init>(Lp6/g$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp6/h;->q:Lp6/g$c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/h;->q:Lp6/g$c;

    invoke-static {v0}, Lp6/g$c;->a(Lp6/g$c;)V

    return-void
.end method
