; jpackage org.allbinary.device
; jclass OpenGLESNullGraphicsFactory extends Object
Global OpenGLESNullGraphicsFactory__sinit% = 0
Global OpenGLESNullGraphicsFactory__sv_instance% = 0
Function OpenGLESNullGraphicsFactory__sget_instance%()
    OpenGLESNullGraphicsFactory__clinit()
    Return OpenGLESNullGraphicsFactory__sv_instance
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__sset_instance%(v%)
    OpenGLESNullGraphicsFactory__clinit()
    OpenGLESNullGraphicsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__clinit%()
    If (OpenGLESNullGraphicsFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESNullGraphicsFactory__sinit = 1
    Object__clinit()
    OpenGLESNullGraphicsFactory__sv_instance = OpenGLESGraphics__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESNullGraphicsFactory__initFields(this)
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__new_0%()
    Local this%
    OpenGLESNullGraphicsFactory__clinit()
    this = jnew(jcid_OpenGLESNullGraphicsFactory, jsize_OpenGLESNullGraphicsFactory)
    OpenGLESNullGraphicsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESNullGraphicsFactory__s_getInstance_0%()
    OpenGLESNullGraphicsFactory__clinit()
    Return OpenGLESNullGraphicsFactory__sget_instance()
    Return 0
    Return 0
End Function

