.class public final Lexpo/modules/crypto/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/crypto/a;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final q:Lexpo/modules/crypto/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lexpo/modules/crypto/a$b;

    invoke-direct {v0}, Lexpo/modules/crypto/a$b;-><init>()V

    sput-object v0, Lexpo/modules/crypto/a$b;->q:Lexpo/modules/crypto/a$b;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lib/n;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/crypto/DigestAlgorithm;

    .line 2
    .line 3
    invoke-static {v0}, Lbb/E;->m(Ljava/lang/Class;)Lib/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/crypto/a$b;->a()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
