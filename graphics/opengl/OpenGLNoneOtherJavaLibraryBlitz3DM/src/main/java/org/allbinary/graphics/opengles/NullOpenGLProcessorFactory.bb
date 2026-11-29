; jpackage org.allbinary.graphics.opengles
; jclass NullOpenGLProcessorFactory extends Object
Global NullOpenGLProcessorFactory__sinit% = 0
Global NullOpenGLProcessorFactory__sv_instance% = 0
Function NullOpenGLProcessorFactory__sget_instance%()
    NullOpenGLProcessorFactory__clinit()
    Return NullOpenGLProcessorFactory__sv_instance
    Return 0
End Function
Function NullOpenGLProcessorFactory__sset_instance%(v%)
    NullOpenGLProcessorFactory__clinit()
    NullOpenGLProcessorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NullOpenGLProcessorFactory__clinit%()
    If (NullOpenGLProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullOpenGLProcessorFactory__sinit = 1
    Object__clinit()
    NullOpenGLProcessorFactory__sv_instance = OpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function NullOpenGLProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullOpenGLProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullOpenGLProcessorFactory__initFields(this)
    Return 0
End Function
Function NullOpenGLProcessorFactory__new_0%()
    Local this%
    NullOpenGLProcessorFactory__clinit()
    this = jnew(jcid_NullOpenGLProcessorFactory, jsize_NullOpenGLProcessorFactory)
    NullOpenGLProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullOpenGLProcessorFactory__s_getInstance_0%()
    NullOpenGLProcessorFactory__clinit()
    Return NullOpenGLProcessorFactory__sget_instance()
    Return 0
    Return 0
End Function

