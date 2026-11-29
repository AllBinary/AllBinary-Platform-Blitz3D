; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderOpenGLProcessor extends OpenGLProcessor
Global ShaderOpenGLProcessor__sinit% = 0
Function ShaderOpenGLProcessor__clinit%()
    If (ShaderOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ShaderOpenGLProcessor__sinit = 1
    OpenGLProcessor__clinit()
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__init_0%(this%)
    OpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__new_0%()
    Local this%
    ShaderOpenGLProcessor__clinit()
    this = jnew(jcid_ShaderOpenGLProcessor, jsize_ShaderOpenGLProcessor)
    ShaderOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderOpenGLProcessor__m_process0_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__m_process1_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__m_process_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__m_process2_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function ShaderOpenGLProcessor__m_process3_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function

