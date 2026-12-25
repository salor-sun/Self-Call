.class public final Lexpo/modules/quickactions/a$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/quickactions/a;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lexpo/modules/quickactions/a;


# direct methods
.method public constructor <init>(Lexpo/modules/quickactions/a;)V
    .locals 0

    iput-object p1, p0, Lexpo/modules/quickactions/a$g;->q:Lexpo/modules/quickactions/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/quickactions/a;->d:Lexpo/modules/quickactions/a$a;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/quickactions/a$g;->q:Lexpo/modules/quickactions/a;

    .line 4
    .line 5
    invoke-static {v0}, Lexpo/modules/quickactions/a;->q(Lexpo/modules/quickactions/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/quickactions/a$g;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
