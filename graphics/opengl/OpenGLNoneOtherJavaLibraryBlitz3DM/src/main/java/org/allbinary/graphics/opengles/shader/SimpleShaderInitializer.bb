; jpackage org.allbinary.graphics.opengles.shader
; jclass SimpleShaderInitializer extends ShaderInitializer
Global SimpleShaderInitializer__sinit% = 0
Global SimpleShaderInitializer__sv_instanceC% = 0
Function SimpleShaderInitializer__sget_instanceC%()
    SimpleShaderInitializer__clinit()
    Return SimpleShaderInitializer__sv_instanceC
    Return 0
End Function
Function SimpleShaderInitializer__sset_instanceC%(v%)
    SimpleShaderInitializer__clinit()
    SimpleShaderInitializer__sv_instanceC = v
    Return v
    Return 0
End Function
Function SimpleShaderInitializer__clinit%()
    If (SimpleShaderInitializer__sinit <> 0) Then
        Return 0
    EndIf
    SimpleShaderInitializer__sinit = 1
    ShaderInitializer__clinit()
    SimpleShaderInitializer__sv_instanceC = SimpleShaderInitializer__new_0()
    Return 0
    Return 0
End Function
Function SimpleShaderInitializer__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleShaderInitializer__init_0%(this%)
    ShaderInitializer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleShaderInitializer__initFields(this)
    Return 0
End Function
Function SimpleShaderInitializer__new_0%()
    Local this%
    SimpleShaderInitializer__clinit()
    this = jnew(jcid_SimpleShaderInitializer, jsize_SimpleShaderInitializer)
    SimpleShaderInitializer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleShaderInitializer__s_getInstance_0%()
    SimpleShaderInitializer__clinit()
    Return SimpleShaderInitializer__sget_instanceC()
    Return 0
    Return 0
End Function

