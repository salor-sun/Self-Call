.class public final synthetic LN8/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/B;


# instance fields
.field public final synthetic a:LN8/f;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LN8/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/p;->a:LN8/f;

    iput-object p2, p0, LN8/p;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN8/p;->a:LN8/f;

    iget-object v1, p0, LN8/p;->b:Ljava/lang/String;

    invoke-static {v0, v1, p1, p2}, LN8/r;->c(LN8/f;Ljava/lang/String;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method
