; jpackage org.allbinary.logic.system
; jclass PlatformAssetManager extends Object
Global PlatformAssetManager__sinit% = 0
Global PlatformAssetManager__sv_instance% = 0
Function PlatformAssetManager__sget_instance%()
    PlatformAssetManager__clinit()
    Return PlatformAssetManager__sv_instance
    Return 0
End Function
Function PlatformAssetManager__sset_instance%(v%)
    PlatformAssetManager__clinit()
    PlatformAssetManager__sv_instance = v
    Return v
    Return 0
End Function
Function PlatformAssetManager__clinit%()
    If (PlatformAssetManager__sinit <> 0) Then
        Return 0
    EndIf
    PlatformAssetManager__sinit = 1
    Object__clinit()
    PlatformAssetManager__sv_instance = PlatformAssetManager__new_0()
    Return 0
    Return 0
End Function
Function PlatformAssetManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlatformAssetManager__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformAssetManager__initFields(this)
    Return 0
End Function
Function PlatformAssetManager__new_0%()
    Local this%
    PlatformAssetManager__clinit()
    this = jnew(jcid_PlatformAssetManager, jsize_PlatformAssetManager)
    PlatformAssetManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformAssetManager__s_getInstance_0%()
    PlatformAssetManager__clinit()
    Return PlatformAssetManager__sget_instance()
    Return 0
    Return 0
End Function
Function PlatformAssetManager__m_getResourceAsStream_1__pS%(this%, p_resource%)
    Local l_resource%, l_resourceUtil%, l_inputStream%
    l_resource = p_resource
    l_resourceUtil = ResourceUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStream = jm_getResourceAsStream_1__hS(l_resourceUtil, l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function

