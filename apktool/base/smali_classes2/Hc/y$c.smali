.class public final LHc/y$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LHc/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHc/y$c$a;
    }
.end annotation


# static fields
.field public static final c:LHc/y$c$a;


# instance fields
.field private final a:LHc/t;

.field private final b:LHc/C;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LHc/y$c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LHc/y$c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LHc/y$c;->c:LHc/y$c$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(LHc/t;LHc/C;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LHc/y$c;->a:LHc/t;

    .line 4
    iput-object p2, p0, LHc/y$c;->b:LHc/C;

    return-void
.end method

.method public synthetic constructor <init>(LHc/t;LHc/C;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LHc/y$c;-><init>(LHc/t;LHc/C;)V

    return-void
.end method


# virtual methods
.method public final a()LHc/C;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/y$c;->b:LHc/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LHc/t;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/y$c;->a:LHc/t;

    .line 2
    .line 3
    return-object v0
.end method
