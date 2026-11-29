; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderInitializer extends Object
; jfield ShaderInitializer commonStrings
Global ShaderInitializer__sinit% = 0
Global ShaderInitializer__sv_instance% = 0
Function ShaderInitializer__sget_instance%()
    ShaderInitializer__clinit()
    Return ShaderInitializer__sv_instance
    Return 0
End Function
Function ShaderInitializer__sset_instance%(v%)
    ShaderInitializer__clinit()
    ShaderInitializer__sv_instance = v
    Return v
    Return 0
End Function
Function ShaderInitializer__clinit%()
    If (ShaderInitializer__sinit <> 0) Then
        Return 0
    EndIf
    ShaderInitializer__sinit = 1
    Object__clinit()
    ShaderInitializer__sv_instance = ShaderInitializer__new_0()
    Return 0
    Return 0
End Function
Function ShaderInitializer__initFields%(this%)
    ShaderInitializer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShaderInitializer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShaderInitializer__initFields(this)
    Return 0
End Function
Function ShaderInitializer__new_0%()
    Local this%
    ShaderInitializer__clinit()
    this = jnew(jcid_ShaderInitializer, jsize_ShaderInitializer)
    ShaderInitializer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderInitializer__s_getInstance_0%()
    ShaderInitializer__clinit()
    Return ShaderInitializer__sget_instance()
    Return 0
    Return 0
End Function
Function ShaderInitializer__m_init_3__pOAA%(this%, p_gl%, p_shader%, p_attributeArray%)
    Local l_gl%, l_shader%, l_attributeArray%
    l_gl = p_gl
    l_shader = p_shader
    l_attributeArray = p_attributeArray
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

