.class public abstract Lcom/android/billingclient/api/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/android/billingclient/api/a$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static g(Landroid/content/Context;)Lcom/android/billingclient/api/a$a;
    .locals 2

    .line 1
    new-instance v0, Lcom/android/billingclient/api/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/android/billingclient/api/a$a;-><init>(Landroid/content/Context;Lx3/F;)V

    return-object v0
.end method


# virtual methods
.method public abstract a(Lx3/b;Lx3/c;)V
.end method

.method public abstract b(Lx3/p;Lx3/q;)V
.end method

.method public abstract c()V
.end method

.method public abstract d(Lx3/u;Lx3/j;)V
.end method

.method public abstract e()Z
.end method

.method public abstract f(Landroid/app/Activity;Lcom/android/billingclient/api/d;)Lcom/android/billingclient/api/e;
.end method

.method public abstract h(Lcom/android/billingclient/api/j;Lx3/z;)V
.end method

.method public abstract i(Lx3/D;Lx3/B;)V
.end method

.method public abstract j(Lx3/i;)V
.end method
