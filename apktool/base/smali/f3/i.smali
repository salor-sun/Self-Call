.class public final Lf3/i;
.super Lf3/w$a;
.source "SourceFile"


# instance fields
.field private final a:Le3/C;

.field private final b:Landroid/content/res/AssetFileDescriptor;


# direct methods
.method public constructor <init>(Le3/C;Landroid/content/res/AssetFileDescriptor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lf3/w$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf3/i;->a:Le3/C;

    .line 5
    .line 6
    iput-object p2, p0, Lf3/i;->b:Landroid/content/res/AssetFileDescriptor;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroid/content/res/AssetFileDescriptor;
    .locals 1

    .line 1
    iget-object v0, p0, Lf3/i;->b:Landroid/content/res/AssetFileDescriptor;

    .line 2
    .line 3
    return-object v0
.end method
