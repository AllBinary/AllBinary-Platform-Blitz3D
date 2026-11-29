; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderManagerFactory extends Object
Global ShaderManagerFactory__sinit% = 0
Global ShaderManagerFactory__sv_instance% = 0
Function ShaderManagerFactory__sget_instance%()
    ShaderManagerFactory__clinit()
    Return ShaderManagerFactory__sv_instance
    Return 0
End Function
Function ShaderManagerFactory__sset_instance%(v%)
    ShaderManagerFactory__clinit()
    ShaderManagerFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ShaderManagerFactory__clinit%()
    If (ShaderManagerFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShaderManagerFactory__sinit = 1
    Object__clinit()
    ShaderManagerFactory__sv_instance = ShaderManagerFactory__new_0()
    Return 0
    Return 0
End Function
Function ShaderManagerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShaderManagerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShaderManagerFactory__initFields(this)
    Return 0
End Function
Function ShaderManagerFactory__new_0%()
    Local this%
    ShaderManagerFactory__clinit()
    this = jnew(jcid_ShaderManagerFactory, jsize_ShaderManagerFactory)
    ShaderManagerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderManagerFactory__s_getInstance_0%()
    ShaderManagerFactory__clinit()
    Return ShaderManagerFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ShaderManagerFactory__m_create_0%(this%)
    Return ShaderManager__s_getInstance_0()
    Return 0
    Return 0
End Function

