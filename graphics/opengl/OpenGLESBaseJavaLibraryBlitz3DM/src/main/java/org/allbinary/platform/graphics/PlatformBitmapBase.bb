; jpackage org.allbinary.platform.graphics
; jclass PlatformBitmapBase extends Object
; jfield PlatformBitmapBase alpha basicColor
Global PlatformBitmapBase__sinit% = 0
Global PlatformBitmapBase__sv_NULL_PLATFORM_BITMAP_BASE% = 0
Function PlatformBitmapBase__sget_NULL_PLATFORM_BITMAP_BASE%()
    PlatformBitmapBase__clinit()
    Return PlatformBitmapBase__sv_NULL_PLATFORM_BITMAP_BASE
    Return 0
End Function
Function PlatformBitmapBase__sset_NULL_PLATFORM_BITMAP_BASE%(v%)
    PlatformBitmapBase__clinit()
    PlatformBitmapBase__sv_NULL_PLATFORM_BITMAP_BASE = v
    Return v
    Return 0
End Function
Function PlatformBitmapBase__clinit%()
    If (PlatformBitmapBase__sinit <> 0) Then
        Return 0
    EndIf
    PlatformBitmapBase__sinit = 1
    Object__clinit()
    PlatformBitmapBase__sv_NULL_PLATFORM_BITMAP_BASE = PlatformBitmapBase__new_0()
    Return 0
    Return 0
End Function
Function PlatformBitmapBase__initFields%(this%)
    PlatformBitmapBase__uset_alpha(this, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlatformBitmapBase__uset_basicColor(this, jgetf_NULL_COLOR(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformBitmapBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformBitmapBase__initFields(this)
    Return 0
End Function
Function PlatformBitmapBase__new_0%()
    Local this%
    PlatformBitmapBase__clinit()
    this = jnew(jcid_PlatformBitmapBase, jsize_PlatformBitmapBase)
    PlatformBitmapBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformBitmapBase__m_getWidth_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function PlatformBitmapBase__m_getHeight_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function PlatformBitmapBase__m_getImage_0%(this%)
    Return NullImage__sget_NULL_IMAGE()
    Return 0
    Return 0
End Function

