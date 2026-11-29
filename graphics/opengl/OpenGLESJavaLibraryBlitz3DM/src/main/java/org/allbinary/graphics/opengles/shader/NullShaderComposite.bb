; jpackage org.allbinary.graphics.opengles.shader
; jclass NullShaderComposite extends ShaderComposite
Global NullShaderComposite__sinit% = 0
Global NullShaderComposite__sv_instance% = 0
Function NullShaderComposite__sget_instance%()
    NullShaderComposite__clinit()
    Return NullShaderComposite__sv_instance
    Return 0
End Function
Function NullShaderComposite__sset_instance%(v%)
    NullShaderComposite__clinit()
    NullShaderComposite__sv_instance = v
    Return v
    Return 0
End Function
Function NullShaderComposite__clinit%()
    Local jt_0%, jt_1%
    If (NullShaderComposite__sinit <> 0) Then
        Return 0
    EndIf
    NullShaderComposite__sinit = 1
    ShaderComposite__clinit()
    jt_1 = jgetf_VERSION_2_0(OpenGLCapabilities__s_getInstance_0())
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, Shader__new_0())
    jr_aput(jt_0, 1, Shader__new_0())
    NullShaderComposite__sv_instance = NullShaderComposite_1__new_9(0, jt_1, jt_0, CompositeShaderUpdater__s_getInstance_0(), ShaderInitializer__s_getInstance_0(), ModelViewProjection__s_getInstance_0(), NullOpenGLProcessorFactory__s_getInstance_0(), NullOpenGLProcessorFactory__s_getInstance_0(), NullOpenGLProcessorFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullShaderComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullShaderComposite__s_getInstance_0%()
    NullShaderComposite__clinit()
    Return NullShaderComposite__sget_instance()
    Return 0
    Return 0
End Function
Function NullShaderComposite__init_8%(this%, p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%, p_disableProgramShaderOpenGLProcessor%)
    Local l_requiresOpenGLVersion%, l_shaderArray%, l_compositeShaderUpdater%, l_shaderInitializer%
    Local l_modelViewProjection%, l_colorOpenGLProcessor%, l_vertexOpenGLProcessor%, l_disableProgramShaderOpenGLProcessor%
    l_requiresOpenGLVersion = p_requiresOpenGLVersion
    l_shaderArray = p_shaderArray
    l_compositeShaderUpdater = p_compositeShaderUpdater
    l_shaderInitializer = p_shaderInitializer
    l_modelViewProjection = p_modelViewProjection
    l_colorOpenGLProcessor = p_colorOpenGLProcessor
    l_vertexOpenGLProcessor = p_vertexOpenGLProcessor
    l_disableProgramShaderOpenGLProcessor = p_disableProgramShaderOpenGLProcessor
    ShaderComposite__init_8(this, l_requiresOpenGLVersion, l_shaderArray, l_compositeShaderUpdater, l_shaderInitializer, l_modelViewProjection, l_colorOpenGLProcessor, l_vertexOpenGLProcessor, l_disableProgramShaderOpenGLProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullShaderComposite__initFields(this)
    NullShaderComposite__uset_useProgramShaderOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullShaderComposite__new_8%(p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%, p_disableProgramShaderOpenGLProcessor%)
    Local this%
    NullShaderComposite__clinit()
    this = jnew(jcid_NullShaderComposite, jsize_NullShaderComposite)
    NullShaderComposite__init_8(this, p_requiresOpenGLVersion, p_shaderArray, p_compositeShaderUpdater, p_shaderInitializer, p_modelViewProjection, p_colorOpenGLProcessor, p_vertexOpenGLProcessor, p_disableProgramShaderOpenGLProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass NullShaderComposite_1 extends NullShaderComposite
; jfield NullShaderComposite_1 jouter
; jouter NullShaderComposite_1 NullShaderComposite
Function NullShaderComposite_1__clinit%()
    Return 0
    Return 0
End Function
Function NullShaderComposite_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullShaderComposite_1__new_9%(p_jouter%, a1%, a2%, a3%, a4%, a5%, a6%, a7%, a8%)
    Local this%
    this = jnew(jcid_NullShaderComposite_1, jsize_NullShaderComposite_1)
    NullShaderComposite_1__uset_jouter(this, p_jouter)
    NullShaderComposite__init_8(this, a1, a2, a3, a4, a5, a6, a7, a8)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullShaderComposite_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullShaderComposite_1__m_init_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function

