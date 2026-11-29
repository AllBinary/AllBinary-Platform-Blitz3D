; jpackage org.allbinary.graphics.opengles
; jclass TextureAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global TextureAttributePointerOpenGLProcessor__sinit% = 0
Global TextureAttributePointerOpenGLProcessor__sv_instance% = 0
Function TextureAttributePointerOpenGLProcessor__sget_instance%()
    TextureAttributePointerOpenGLProcessor__clinit()
    Return TextureAttributePointerOpenGLProcessor__sv_instance
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__sset_instance%(v%)
    TextureAttributePointerOpenGLProcessor__clinit()
    TextureAttributePointerOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__clinit%()
    If (TextureAttributePointerOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    TextureAttributePointerOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    TextureAttributePointerOpenGLProcessor__sv_instance = TextureAttributePointerOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__s_getInstance_0%()
    TextureAttributePointerOpenGLProcessor__clinit()
    Return TextureAttributePointerOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextureAttributePointerOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__new_0%()
    Local this%
    TextureAttributePointerOpenGLProcessor__clinit()
    this = jnew(jcid_TextureAttributePointerOpenGLProcessor, jsize_TextureAttributePointerOpenGLProcessor)
    TextureAttributePointerOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextureAttributePointerOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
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

