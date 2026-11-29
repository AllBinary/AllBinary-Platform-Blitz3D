; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderUpdater extends Object
; jfield ShaderUpdater commonStrings rendererStrings
Global ShaderUpdater__sinit% = 0
Global ShaderUpdater__sv_instance% = 0
Function ShaderUpdater__sget_instance%()
    ShaderUpdater__clinit()
    Return ShaderUpdater__sv_instance
    Return 0
End Function
Function ShaderUpdater__sset_instance%(v%)
    ShaderUpdater__clinit()
    ShaderUpdater__sv_instance = v
    Return v
    Return 0
End Function
Function ShaderUpdater__clinit%()
    If (ShaderUpdater__sinit <> 0) Then
        Return 0
    EndIf
    ShaderUpdater__sinit = 1
    Object__clinit()
    ShaderUpdater__sv_instance = ShaderUpdater__new_0()
    Return 0
    Return 0
End Function
Function ShaderUpdater__initFields%(this%)
    ShaderUpdater__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderUpdater__uset_rendererStrings(this, RendererStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShaderUpdater__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShaderUpdater__initFields(this)
    Return 0
End Function
Function ShaderUpdater__new_0%()
    Local this%
    ShaderUpdater__clinit()
    this = jnew(jcid_ShaderUpdater, jsize_ShaderUpdater)
    ShaderUpdater__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderUpdater__s_getInstance_0%()
    ShaderUpdater__clinit()
    Return ShaderUpdater__sget_instance()
    Return 0
    Return 0
End Function
Function ShaderUpdater__m_onSurfaceCreated_2__pOO%(this%, p_gl%, p_eglConfig%)
    Local l_gl%, l_eglConfig%
    l_gl = p_gl
    l_eglConfig = p_eglConfig
    Return 0
    Return 0
End Function

