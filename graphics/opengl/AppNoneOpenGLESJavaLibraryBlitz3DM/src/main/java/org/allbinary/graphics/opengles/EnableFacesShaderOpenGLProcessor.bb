; jpackage org.allbinary.graphics.opengles
; jclass EnableFacesShaderOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global EnableFacesShaderOpenGLProcessor__sinit% = 0
Global EnableFacesShaderOpenGLProcessor__sv_instance% = 0
Function EnableFacesShaderOpenGLProcessor__sget_instance%()
    EnableFacesShaderOpenGLProcessor__clinit()
    Return EnableFacesShaderOpenGLProcessor__sv_instance
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__sset_instance%(v%)
    EnableFacesShaderOpenGLProcessor__clinit()
    EnableFacesShaderOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__clinit%()
    If (EnableFacesShaderOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    EnableFacesShaderOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    EnableFacesShaderOpenGLProcessor__sv_instance = EnableFacesShaderOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__s_getInstance_0%()
    EnableFacesShaderOpenGLProcessor__clinit()
    Return EnableFacesShaderOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EnableFacesShaderOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__new_0%()
    Local this%
    EnableFacesShaderOpenGLProcessor__clinit()
    this = jnew(jcid_EnableFacesShaderOpenGLProcessor, jsize_EnableFacesShaderOpenGLProcessor)
    EnableFacesShaderOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EnableFacesShaderOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
    Local l_gl%, l_anyType%
    l_gl = p_gl
    l_anyType = p_anyType
    Return 0
    Return 0
End Function

