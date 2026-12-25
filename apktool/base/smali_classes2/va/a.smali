.class public final synthetic Lva/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Landroid/net/Uri;

.field public final synthetic r:Lexpo/modules/medialibrary/next/objects/asset/Asset;


# direct methods
.method public synthetic constructor <init>(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lva/a;->q:Landroid/net/Uri;

    iput-object p2, p0, Lva/a;->r:Lexpo/modules/medialibrary/next/objects/asset/Asset;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lva/a;->q:Landroid/net/Uri;

    iget-object v1, p0, Lva/a;->r:Lexpo/modules/medialibrary/next/objects/asset/Asset;

    invoke-static {v0, v1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->T(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)Lwa/a;

    move-result-object v0

    return-object v0
.end method
