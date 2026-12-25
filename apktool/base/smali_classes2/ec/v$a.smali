.class public final Lec/v$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lec/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lec/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lec/v$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lec/v$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lec/v$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lec/v$a;->a:Lec/v$a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
