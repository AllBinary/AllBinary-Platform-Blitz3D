; jpackage org.allbinary.graphics.opengles.shader
; jclass Shader extends Object
; jfield Shader shaderName shaderStringList shaderAsString shaderHandle
Global Shader__sinit% = 0
Function Shader__clinit%()
    If (Shader__sinit <> 0) Then
        Return 0
    EndIf
    Shader__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Shader__initFields%(this%)
    Shader__uset_shaderName(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Shader__uset_shaderStringList(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Shader__uset_shaderAsString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Shader__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Shader__initFields(this)
    Return 0
End Function
Function Shader__new_0%()
    Local this%
    Shader__clinit()
    this = jnew(jcid_Shader, jsize_Shader)
    Shader__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

