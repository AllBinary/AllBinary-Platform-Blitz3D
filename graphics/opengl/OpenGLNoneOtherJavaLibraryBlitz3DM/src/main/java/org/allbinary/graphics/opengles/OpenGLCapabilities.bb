; jpackage org.allbinary.graphics.opengles
; jclass OpenGLCapabilities extends Object
; jfield OpenGLCapabilities CUSTOM_GL_SURFACE_VIEW VERSION_1_0 VERSION_1_1 VERSION_2_0 VERSION_3_0 VERSION_3_1 VERSION_3_2 VERSION_HIGHER_THAN_EXISTS glVersion shaderVersion glInstanceVersion maxTextureSize
Global OpenGLCapabilities__sinit% = 0
Global OpenGLCapabilities__sv_instance% = 0
Function OpenGLCapabilities__sget_instance%()
    OpenGLCapabilities__clinit()
    Return OpenGLCapabilities__sv_instance
    Return 0
End Function
Function OpenGLCapabilities__sset_instance%(v%)
    OpenGLCapabilities__clinit()
    OpenGLCapabilities__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLCapabilities__clinit%()
    If (OpenGLCapabilities__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__sinit = 1
    Object__clinit()
    OpenGLCapabilities__sv_instance = OpenGLCapabilities__new_0()
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__initFields%(this%)
    OpenGLCapabilities__uset_CUSTOM_GL_SURFACE_VIEW(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_1_0(this, jr_str(jls_e4c2e8edac362aca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_1_1(this, jr_str(jls_777d45bbbcdf50d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_2_0(this, jr_str(jls_d1bd83a33f1a841a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_3_0(this, jr_str(jls_55c82b601deae028))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_3_1(this, jr_str(jls_5b068a95442c7d55))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_3_2(this, jr_str(jls_acff46b161a3b7d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_VERSION_HIGHER_THAN_EXISTS(this, jr_str(jls_8af4fe0ed904f6a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glVersion(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_shaderVersion(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glInstanceVersion(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_maxTextureSize(this, 64)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__s_getInstance_0%()
    OpenGLCapabilities__clinit()
    Return OpenGLCapabilities__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__new_0%()
    Local this%
    OpenGLCapabilities__clinit()
    this = jnew(jcid_OpenGLCapabilities, jsize_OpenGLCapabilities)
    OpenGLCapabilities__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLCapabilities__m_isInitialized_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_initCapabilities_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isGlExtensionDrawTexture_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_getGlVersion_0%(this%)
    Return OpenGLCapabilities__uget_glVersion(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isVertexBufferObjectSupport_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isTextureSizeValid_1__pI%(this%, p_widthAndHeight%)
    Local l_widthAndHeight%
    l_widthAndHeight = p_widthAndHeight
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_55c82b601deae028 "3.0"
; jstr jls_5b068a95442c7d55 "3.1"
; jstr jls_777d45bbbcdf50d4 "1.1"
; jstr jls_8af4fe0ed904f6a9 "999.999"
; jstr jls_acff46b161a3b7d6 "3.2"
; jstr jls_d1bd83a33f1a841a "2.0"
; jstr jls_e4c2e8edac362aca "1.0"

