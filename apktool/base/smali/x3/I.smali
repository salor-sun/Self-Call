.class public final synthetic Lx3/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf1/a;


# instance fields
.field public final synthetic a:Lx3/q;

.field public final synthetic b:Lx3/p;


# direct methods
.method public synthetic constructor <init>(Lx3/q;Lx3/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx3/I;->a:Lx3/q;

    .line 5
    .line 6
    iput-object p2, p0, Lx3/I;->b:Lx3/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx3/I;->a:Lx3/q;

    .line 2
    .line 3
    iget-object v1, p0, Lx3/I;->b:Lx3/p;

    .line 4
    .line 5
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 6
    .line 7
    invoke-virtual {v1}, Lx3/p;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, p1, v1}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
