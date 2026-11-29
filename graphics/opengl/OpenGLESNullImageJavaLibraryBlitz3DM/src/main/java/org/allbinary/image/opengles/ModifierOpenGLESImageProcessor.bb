; jpackage org.allbinary.image.opengles
; jclass ModifierOpenGLESImageProcessor extends OpenGLESImageProcessor
Global ModifierOpenGLESImageProcessor__sinit% = 0
Global ModifierOpenGLESImageProcessor__sv_instanceC% = 0
Function ModifierOpenGLESImageProcessor__sget_instanceC%()
    ModifierOpenGLESImageProcessor__clinit()
    Return ModifierOpenGLESImageProcessor__sv_instanceC
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__sset_instanceC%(v%)
    ModifierOpenGLESImageProcessor__clinit()
    ModifierOpenGLESImageProcessor__sv_instanceC = v
    Return v
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__clinit%()
    If (ModifierOpenGLESImageProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ModifierOpenGLESImageProcessor__sinit = 1
    OpenGLESImageProcessor__clinit()
    ModifierOpenGLESImageProcessor__sv_instanceC = ModifierOpenGLESImageProcessor__new_0()
    Return 0
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__init_0%(this%)
    OpenGLESImageProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModifierOpenGLESImageProcessor__initFields(this)
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__new_0%()
    Local this%
    ModifierOpenGLESImageProcessor__clinit()
    this = jnew(jcid_ModifierOpenGLESImageProcessor, jsize_ModifierOpenGLESImageProcessor)
    ModifierOpenGLESImageProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModifierOpenGLESImageProcessor__s_getInstance_0%()
    ModifierOpenGLESImageProcessor__clinit()
    Return ModifierOpenGLESImageProcessor__sget_instanceC()
    Return 0
    Return 0
End Function

