; jpackage org.allbinary.graphics.opengles
; jclass OpenGLFeature extends Feature
Global OpenGLFeature__sinit% = 0
Function OpenGLFeature__clinit%()
    If (OpenGLFeature__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function OpenGLFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeature__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLFeature__new_1%(p_name%)
    Local this%
    OpenGLFeature__clinit()
    this = jnew(jcid_OpenGLFeature, jsize_OpenGLFeature)
    OpenGLFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

