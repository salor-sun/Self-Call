.class public final synthetic Lx3/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf1/a;


# instance fields
.field public final synthetic a:Lx3/c;


# direct methods
.method public synthetic constructor <init>(Lx3/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx3/J;->a:Lx3/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lx3/J;->a:Lx3/c;

    .line 2
    .line 3
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
