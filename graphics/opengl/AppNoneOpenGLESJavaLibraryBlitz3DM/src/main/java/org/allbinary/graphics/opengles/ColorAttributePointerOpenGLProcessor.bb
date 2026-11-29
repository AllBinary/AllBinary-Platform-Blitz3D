; jpackage org.allbinary.graphics.opengles
; jclass ColorAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global ColorAttributePointerOpenGLProcessor__sinit% = 0
Global ColorAttributePointerOpenGLProcessor__sv_instance% = 0
Function ColorAttributePointerOpenGLProcessor__sget_instance%()
    ColorAttributePointerOpenGLProcessor__clinit()
    Return ColorAttributePointerOpenGLProcessor__sv_instance
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__sset_instance%(v%)
    ColorAttributePointerOpenGLProcessor__clinit()
    ColorAttributePointerOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__clinit%()
    If (ColorAttributePointerOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ColorAttributePointerOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    ColorAttributePointerOpenGLProcessor__sv_instance = ColorAttributePointerOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__s_getInstance_0%()
    ColorAttributePointerOpenGLProcessor__clinit()
    Return ColorAttributePointerOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAttributePointerOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__new_0%()
    Local this%
    ColorAttributePointerOpenGLProcessor__clinit()
    this = jnew(jcid_ColorAttributePointerOpenGLProcessor, jsize_ColorAttributePointerOpenGLProcessor)
    ColorAttributePointerOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAttributePointerOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
    Local l_gl%, l_anyType%
    l_gl = p_gl
    l_anyType = p_anyType
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

