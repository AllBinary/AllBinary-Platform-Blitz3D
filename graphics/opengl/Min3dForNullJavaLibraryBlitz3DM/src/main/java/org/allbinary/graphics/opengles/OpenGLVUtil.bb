; jpackage org.allbinary.graphics.opengles
; jclass OpenGLVUtil extends OpenGLVUtilBase
Global OpenGLVUtil__sinit% = 0
Global OpenGLVUtil__sv_instance% = 0
Function OpenGLVUtil__sget_instance%()
    OpenGLVUtil__clinit()
    Return OpenGLVUtil__sv_instance
    Return 0
End Function
Function OpenGLVUtil__sset_instance%(v%)
    OpenGLVUtil__clinit()
    OpenGLVUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLVUtil__clinit%()
    If (OpenGLVUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLVUtil__sinit = 1
    OpenGLVUtilBase__clinit()
    OpenGLVUtil__sv_instance = OpenGLVUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLVUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLVUtil__init_0%(this%)
    OpenGLVUtilBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLVUtil__initFields(this)
    Return 0
End Function
Function OpenGLVUtil__new_0%()
    Local this%
    OpenGLVUtil__clinit()
    this = jnew(jcid_OpenGLVUtil, jsize_OpenGLVUtil)
    OpenGLVUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLVUtil__s_getInstance_0%()
    OpenGLVUtil__clinit()
    Return OpenGLVUtil__sget_instance()
    Return 0
    Return 0
End Function

