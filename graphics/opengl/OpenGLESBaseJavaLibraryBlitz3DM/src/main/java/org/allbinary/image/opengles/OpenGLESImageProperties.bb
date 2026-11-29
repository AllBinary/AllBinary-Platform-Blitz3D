; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageProperties extends Object
; jfield OpenGLESImageProperties textureID scaleX scaleY scaleX2 scaleY2 angle redf greenf bluef alphaf
Global OpenGLESImageProperties__sinit% = 0
Function OpenGLESImageProperties__clinit%()
    If (OpenGLESImageProperties__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESImageProperties__initFields%(this%)
    OpenGLESImageProperties__uset_textureID(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_scaleX(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_scaleY(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_scaleX2(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_scaleY2(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_redf(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_greenf(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_bluef(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProperties__uset_alphaf(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESImageProperties__initFields(this)
    Return 0
End Function
Function OpenGLESImageProperties__new_0%()
    Local this%
    OpenGLESImageProperties__clinit()
    this = jnew(jcid_OpenGLESImageProperties, jsize_OpenGLESImageProperties)
    OpenGLESImageProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

