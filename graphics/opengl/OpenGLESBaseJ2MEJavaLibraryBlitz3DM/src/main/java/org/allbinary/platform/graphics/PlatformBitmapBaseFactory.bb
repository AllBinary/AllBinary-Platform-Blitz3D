; jpackage org.allbinary.platform.graphics
; jclass PlatformBitmapBaseFactory extends Object
Global PlatformBitmapBaseFactory__sinit% = 0
Global PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY% = 0
Function PlatformBitmapBaseFactory__sget_NULL_PLATFORM_BITMAP_BASE_FACTORY%()
    PlatformBitmapBaseFactory__clinit()
    Return PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY
    Return 0
End Function
Function PlatformBitmapBaseFactory__sset_NULL_PLATFORM_BITMAP_BASE_FACTORY%(v%)
    PlatformBitmapBaseFactory__clinit()
    PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY = v
    Return v
    Return 0
End Function
Function PlatformBitmapBaseFactory__clinit%()
    If (PlatformBitmapBaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlatformBitmapBaseFactory__sinit = 1
    Object__clinit()
    PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY = PlatformBitmapBaseFactory__new_0()
    Return 0
    Return 0
End Function
Function PlatformBitmapBaseFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlatformBitmapBaseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformBitmapBaseFactory__initFields(this)
    Return 0
End Function
Function PlatformBitmapBaseFactory__new_0%()
    Local this%
    PlatformBitmapBaseFactory__clinit()
    this = jnew(jcid_PlatformBitmapBaseFactory, jsize_PlatformBitmapBaseFactory)
    PlatformBitmapBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformBitmapBaseFactory__m_createBitmap_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

