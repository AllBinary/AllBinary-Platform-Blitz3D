; jpackage org.platform.graphics
; jclass OpenGLImageUtil extends OpenGLImageUtilBase
Global OpenGLImageUtil__sinit% = 0
Global OpenGLImageUtil__sv_instance% = 0
Function OpenGLImageUtil__sget_instance%()
    OpenGLImageUtil__clinit()
    Return OpenGLImageUtil__sv_instance
    Return 0
End Function
Function OpenGLImageUtil__sset_instance%(v%)
    OpenGLImageUtil__clinit()
    OpenGLImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLImageUtil__clinit%()
    If (OpenGLImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageUtil__sinit = 1
    OpenGLImageUtilBase__clinit()
    OpenGLImageUtil__sv_instance = OpenGLImageUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLImageUtil__init_0%(this%)
    OpenGLImageUtilBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLImageUtil__initFields(this)
    Return 0
End Function
Function OpenGLImageUtil__new_0%()
    Local this%
    OpenGLImageUtil__clinit()
    this = jnew(jcid_OpenGLImageUtil, jsize_OpenGLImageUtil)
    OpenGLImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageUtil__s_getInstance_0%()
    OpenGLImageUtil__clinit()
    Return OpenGLImageUtil__sget_instance()
    Return 0
    Return 0
End Function

