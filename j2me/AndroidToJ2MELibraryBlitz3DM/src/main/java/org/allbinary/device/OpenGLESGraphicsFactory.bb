; jpackage org.allbinary.device
; jclass OpenGLESGraphicsFactory extends Object
Global OpenGLESGraphicsFactory__sinit% = 0
Function OpenGLESGraphicsFactory__clinit%()
    If (OpenGLESGraphicsFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGraphicsFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESGraphicsFactory__initFields(this)
    Return 0
End Function
Function OpenGLESGraphicsFactory__new_0%()
    Local this%
    OpenGLESGraphicsFactory__clinit()
    this = jnew(jcid_OpenGLESGraphicsFactory, jsize_OpenGLESGraphicsFactory)
    OpenGLESGraphicsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGraphicsFactory__m_getOpenGLESGraphicsInstance_0%(this%)
    Return OpenGLESNullGraphicsFactory__s_getInstance_0()
    Return 0
    Return 0
End Function

