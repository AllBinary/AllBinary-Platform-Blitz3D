; jpackage org.allbinary.graphics.opengles.vbo
; jclass ColorAttributePointerVBOOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global ColorAttributePointerVBOOpenGLProcessor__sinit% = 0
Global ColorAttributePointerVBOOpenGLProcessor__sv_instance% = 0
Function ColorAttributePointerVBOOpenGLProcessor__sget_instance%()
    ColorAttributePointerVBOOpenGLProcessor__clinit()
    Return ColorAttributePointerVBOOpenGLProcessor__sv_instance
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__sset_instance%(v%)
    ColorAttributePointerVBOOpenGLProcessor__clinit()
    ColorAttributePointerVBOOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__clinit%()
    If (ColorAttributePointerVBOOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ColorAttributePointerVBOOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    ColorAttributePointerVBOOpenGLProcessor__sv_instance = ColorAttributePointerVBOOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__s_getInstance_0%()
    ColorAttributePointerVBOOpenGLProcessor__clinit()
    Return ColorAttributePointerVBOOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAttributePointerVBOOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__new_0%()
    Local this%
    ColorAttributePointerVBOOpenGLProcessor__clinit()
    this = jnew(jcid_ColorAttributePointerVBOOpenGLProcessor, jsize_ColorAttributePointerVBOOpenGLProcessor)
    ColorAttributePointerVBOOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAttributePointerVBOOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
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

