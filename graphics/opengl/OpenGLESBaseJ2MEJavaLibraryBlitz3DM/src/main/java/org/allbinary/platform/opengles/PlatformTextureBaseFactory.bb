; jpackage org.allbinary.platform.opengles
; jclass PlatformTextureBaseFactory extends Object
; jfield PlatformTextureBaseFactory commonStrings
Global PlatformTextureBaseFactory__sinit% = 0
Global PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY% = 0
Function PlatformTextureBaseFactory__sget_NULL_PLATFORM_TEXTURE_BASE_FACTORY%()
    PlatformTextureBaseFactory__clinit()
    Return PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY
    Return 0
End Function
Function PlatformTextureBaseFactory__sset_NULL_PLATFORM_TEXTURE_BASE_FACTORY%(v%)
    PlatformTextureBaseFactory__clinit()
    PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY = v
    Return v
    Return 0
End Function
Function PlatformTextureBaseFactory__clinit%()
    If (PlatformTextureBaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlatformTextureBaseFactory__sinit = 1
    Object__clinit()
    PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY = PlatformTextureBaseFactory__new_0()
    Return 0
    Return 0
End Function
Function PlatformTextureBaseFactory__initFields%(this%)
    PlatformTextureBaseFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformTextureBaseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformTextureBaseFactory__initFields(this)
    Return 0
End Function
Function PlatformTextureBaseFactory__new_0%()
    Local this%
    PlatformTextureBaseFactory__clinit()
    this = jnew(jcid_PlatformTextureBaseFactory, jsize_PlatformTextureBaseFactory)
    PlatformTextureBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformTextureBaseFactory__m_load_6__pOIIOIZ%(this%, p_gl%, p_target%, p_level%, p_image%, p_border%, p_flip%)
    Local l_gl%, l_target%, l_level%, l_image%, l_border%, l_flip%
    l_gl = p_gl
    l_target = p_target
    l_level = p_level
    l_image = p_image
    l_border = p_border
    l_flip = p_flip
    Return 0
    Return 0
End Function

