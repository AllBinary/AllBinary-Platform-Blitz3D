; jpackage org.allbinary.graphics.opengles
; jclass OpenGLProcessor extends Object
; jfield OpenGLProcessor logUtil commonStrings
Global OpenGLProcessor__sinit% = 0
Function OpenGLProcessor__clinit%()
    If (OpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLProcessor__initFields%(this%)
    OpenGLProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLProcessor__initFields(this)
    Return 0
End Function
Function OpenGLProcessor__new_0%()
    Local this%
    OpenGLProcessor__clinit()
    this = jnew(jcid_OpenGLProcessor, jsize_OpenGLProcessor)
    OpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLProcessor__m_process_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function

