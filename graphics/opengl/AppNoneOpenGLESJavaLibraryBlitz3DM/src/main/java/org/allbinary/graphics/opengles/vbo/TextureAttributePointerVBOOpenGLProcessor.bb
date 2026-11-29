; jpackage org.allbinary.graphics.opengles.vbo
; jclass TextureAttributePointerVBOOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global TextureAttributePointerVBOOpenGLProcessor__sinit% = 0
Global TextureAttributePointerVBOOpenGLProcessor__sv_instance% = 0
Function TextureAttributePointerVBOOpenGLProcessor__sget_instance%()
    TextureAttributePointerVBOOpenGLProcessor__clinit()
    Return TextureAttributePointerVBOOpenGLProcessor__sv_instance
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__sset_instance%(v%)
    TextureAttributePointerVBOOpenGLProcessor__clinit()
    TextureAttributePointerVBOOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__clinit%()
    If (TextureAttributePointerVBOOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    TextureAttributePointerVBOOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    TextureAttributePointerVBOOpenGLProcessor__sv_instance = TextureAttributePointerVBOOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__s_getInstance_0%()
    TextureAttributePointerVBOOpenGLProcessor__clinit()
    Return TextureAttributePointerVBOOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextureAttributePointerVBOOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__new_0%()
    Local this%
    TextureAttributePointerVBOOpenGLProcessor__clinit()
    this = jnew(jcid_TextureAttributePointerVBOOpenGLProcessor, jsize_TextureAttributePointerVBOOpenGLProcessor)
    TextureAttributePointerVBOOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextureAttributePointerVBOOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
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

