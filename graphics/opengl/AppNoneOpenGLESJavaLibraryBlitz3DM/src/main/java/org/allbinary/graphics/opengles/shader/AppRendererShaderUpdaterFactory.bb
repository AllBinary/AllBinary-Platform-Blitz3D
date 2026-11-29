; jpackage org.allbinary.graphics.opengles.shader
; jclass AppRendererShaderUpdaterFactory extends ShaderUpdater
; jfield AppRendererShaderUpdaterFactory NULL_SHADER_COMPOSITE_ARRAY shaderCompositeArray shaderOpenGLProcessorArray
Global AppRendererShaderUpdaterFactory__sinit% = 0
Global AppRendererShaderUpdaterFactory__sv_instanceC% = 0
Function AppRendererShaderUpdaterFactory__sget_instanceC%()
    AppRendererShaderUpdaterFactory__clinit()
    Return AppRendererShaderUpdaterFactory__sv_instanceC
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__sset_instanceC%(v%)
    AppRendererShaderUpdaterFactory__clinit()
    AppRendererShaderUpdaterFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__clinit%()
    If (AppRendererShaderUpdaterFactory__sinit <> 0) Then
        Return 0
    EndIf
    AppRendererShaderUpdaterFactory__sinit = 1
    ShaderUpdater__clinit()
    AppRendererShaderUpdaterFactory__sv_instanceC = AppRendererShaderUpdaterFactory__new_0()
    Return 0
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__initFields%(this%)
    AppRendererShaderUpdaterFactory__uset_NULL_SHADER_COMPOSITE_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AppRendererShaderUpdaterFactory__uset_shaderCompositeArray(this, AppRendererShaderUpdaterFactory__uget_NULL_SHADER_COMPOSITE_ARRAY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AppRendererShaderUpdaterFactory__uset_shaderOpenGLProcessorArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__init_0%(this%)
    ShaderUpdater__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AppRendererShaderUpdaterFactory__initFields(this)
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__new_0%()
    Local this%
    AppRendererShaderUpdaterFactory__clinit()
    this = jnew(jcid_AppRendererShaderUpdaterFactory, jsize_AppRendererShaderUpdaterFactory)
    AppRendererShaderUpdaterFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__s_getInstance_0%()
    AppRendererShaderUpdaterFactory__clinit()
    Return AppRendererShaderUpdaterFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__m_getTestShaders_0%(this%)
    Return AppRendererShaderUpdaterFactory__uget_shaderOpenGLProcessorArray(this)
    Return 0
    Return 0
End Function
Function AppRendererShaderUpdaterFactory__m_setShaderComposite_1__pO%(this%, p_object3d%)
    Local l_object3d%
    l_object3d = p_object3d
    Return 0
    Return 0
End Function

