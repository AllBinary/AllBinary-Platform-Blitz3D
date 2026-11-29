; jpackage org.allbinary.graphics
; jclass OpenGLBitmapConfig extends Object
; jfield OpenGLBitmapConfig bitmapConfig
Global OpenGLBitmapConfig__sinit% = 0
Function OpenGLBitmapConfig__clinit%()
    If (OpenGLBitmapConfig__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLBitmapConfig__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLBitmapConfig__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLBitmapConfig__init_1%(this%, p_bitmapConfig%)
    Local l_bitmapConfig%
    l_bitmapConfig = p_bitmapConfig
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLBitmapConfig__initFields(this)
    OpenGLBitmapConfig__uset_bitmapConfig(this, l_bitmapConfig)
    Return 0
    Return 0
End Function
Function OpenGLBitmapConfig__new_1%(p_bitmapConfig%)
    Local this%
    OpenGLBitmapConfig__clinit()
    this = jnew(jcid_OpenGLBitmapConfig, jsize_OpenGLBitmapConfig)
    OpenGLBitmapConfig__init_1(this, p_bitmapConfig)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

