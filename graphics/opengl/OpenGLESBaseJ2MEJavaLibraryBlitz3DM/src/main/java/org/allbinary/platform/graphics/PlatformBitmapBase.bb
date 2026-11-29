; jpackage org.allbinary.platform.graphics
; jclass PlatformBitmapBase extends Object
Global PlatformBitmapBase__sinit% = 0
Function PlatformBitmapBase__clinit%()
    If (PlatformBitmapBase__sinit <> 0) Then
        Return 0
    EndIf
    PlatformBitmapBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlatformBitmapBase__initFields%(this%)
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
Function PlatformBitmapBase__m_getImage_0%(this%)
    Return NullImage__sget_NULL_IMAGE()
    Return 0
    Return 0
End Function

