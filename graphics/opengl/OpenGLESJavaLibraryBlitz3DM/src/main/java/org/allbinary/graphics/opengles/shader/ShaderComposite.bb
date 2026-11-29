; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderComposite extends Object
; jfield ShaderComposite disableProgramShaderOpenGLProcessor requiresOpenGLVersion shaderArray shaderInitializer compositeShaderUpdater modelViewProjection colorOpenGLProcessor vertexOpenGLProcessor useProgramShaderOpenGLProcessor shaderMatrixOpenGLProcessor colorEnableVertexAttribArrayOpenGLProcessor normalEnableVertexAttribArrayOpenGLProcessor vertexEnableVertexAttribArrayOpenGLProcessor textureEnableVertexAttribArrayOpenGLProcessor colorDisableVertexAttribArrayOpenGLProcessor normalDisableVertexAttribArrayOpenGLProcessor vertexDisableVertexAttribArrayOpenGLProcessor textureDisableVertexAttribArrayOpenGLProcessor uniformLightPositionOpenGLProcessor uniformLightColorOpenGLProcessor uniformCameraPositionOpenGLProcessor uniformTextureUnitOpenGLProcessor programHandle
Global ShaderComposite__sinit% = 0
Function ShaderComposite__clinit%()
    If (ShaderComposite__sinit <> 0) Then
        Return 0
    EndIf
    ShaderComposite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShaderComposite__initFields%(this%)
    ShaderComposite__uset_useProgramShaderOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_shaderMatrixOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_colorEnableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_normalEnableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_vertexEnableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_textureEnableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_colorDisableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_normalDisableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_vertexDisableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_textureDisableVertexAttribArrayOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_uniformLightPositionOpenGLProcessor(this, NullOpenGLTextureProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_uniformLightColorOpenGLProcessor(this, NullOpenGLTextureProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_uniformCameraPositionOpenGLProcessor(this, NullOpenGLTextureProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__uset_uniformTextureUnitOpenGLProcessor(this, NullOpenGLTextureProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShaderComposite__init_8%(this%, p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%, p_disableProgramShaderOpenGLProcessor%)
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
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderComposite__initFields(this)
    ShaderComposite__uset_requiresOpenGLVersion(this, l_requiresOpenGLVersion)
    ShaderComposite__uset_shaderArray(this, l_shaderArray)
    ShaderComposite__uset_shaderInitializer(this, l_shaderInitializer)
    ShaderComposite__uset_compositeShaderUpdater(this, l_compositeShaderUpdater)
    ShaderComposite__uset_modelViewProjection(this, l_modelViewProjection)
    ShaderComposite__uset_colorOpenGLProcessor(this, l_colorOpenGLProcessor)
    ShaderComposite__uset_vertexOpenGLProcessor(this, l_vertexOpenGLProcessor)
    ShaderComposite__uset_disableProgramShaderOpenGLProcessor(this, l_disableProgramShaderOpenGLProcessor)
    Return 0
    Return 0
End Function
Function ShaderComposite__new_8%(p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%, p_disableProgramShaderOpenGLProcessor%)
    Local this%
    ShaderComposite__clinit()
    this = jnew(jcid_ShaderComposite, jsize_ShaderComposite)
    ShaderComposite__init_8(this, p_requiresOpenGLVersion, p_shaderArray, p_compositeShaderUpdater, p_shaderInitializer, p_modelViewProjection, p_colorOpenGLProcessor, p_vertexOpenGLProcessor, p_disableProgramShaderOpenGLProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderComposite__m_init_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    ShaderComposite__uset_programHandle(this, jm_init_3__hOAU(ShaderComposite__uget_shaderInitializer(this), l_gl, ShaderComposite__uget_shaderArray(this), jgetf_attributeArray(ShaderComposite__uget_compositeShaderUpdater(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

