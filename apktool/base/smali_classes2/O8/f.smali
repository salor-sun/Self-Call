.class public final synthetic LO8/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;


# instance fields
.field public final synthetic a:LO8/g;


# direct methods
.method public synthetic constructor <init>(LO8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO8/f;->a:LO8/g;

    return-void
.end method


# virtual methods
.method public final onPurchaseError(LM8/T;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO8/f;->a:LO8/g;

    invoke-static {v0, p1}, LO8/g;->a(LO8/g;LM8/T;)V

    return-void
.end method
