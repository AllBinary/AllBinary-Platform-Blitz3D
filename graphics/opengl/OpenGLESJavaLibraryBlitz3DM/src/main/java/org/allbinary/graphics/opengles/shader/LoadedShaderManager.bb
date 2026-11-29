; jpackage org.allbinary.graphics.opengles.shader
; jclass LoadedShaderManager extends Object
Global LoadedShaderManager__sinit% = 0
Global LoadedShaderManager__sv_instance% = 0
Function LoadedShaderManager__sget_instance%()
    LoadedShaderManager__clinit()
    Return LoadedShaderManager__sv_instance
    Return 0
End Function
Function LoadedShaderManager__sset_instance%(v%)
    LoadedShaderManager__clinit()
    LoadedShaderManager__sv_instance = v
    Return v
    Return 0
End Function
Function LoadedShaderManager__clinit%()
    If (LoadedShaderManager__sinit <> 0) Then
        Return 0
    EndIf
    LoadedShaderManager__sinit = 1
    Object__clinit()
    LoadedShaderManager__sv_instance = ShaderManager__new_2(($FFFFFFFF), ($FFFFFFFF))
    Return 0
    Return 0
End Function
Function LoadedShaderManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function LoadedShaderManager__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LoadedShaderManager__initFields(this)
    Return 0
End Function
Function LoadedShaderManager__new_0%()
    Local this%
    LoadedShaderManager__clinit()
    this = jnew(jcid_LoadedShaderManager, jsize_LoadedShaderManager)
    LoadedShaderManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LoadedShaderManager__s_getInstance_0%()
    LoadedShaderManager__clinit()
    Return LoadedShaderManager__sget_instance()
    Return 0
    Return 0
End Function

