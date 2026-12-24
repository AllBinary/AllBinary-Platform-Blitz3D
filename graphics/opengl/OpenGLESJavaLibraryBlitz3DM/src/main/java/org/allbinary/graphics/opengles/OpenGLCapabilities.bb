; jpackage org.allbinary.graphics.opengles
; jclass OpenGLCapabilities extends Object
; jfield OpenGLCapabilities logUtil CUSTOM_GL_SURFACE_VIEW stringUtil initialized glVersionString glShaderVersionString shaderVersion glRenderer glVendor glExtensions possiblyAccelerated acceleratedString maxTextureSize VERSION_1_0 VERSION_1_1 VERSION_2_0 VERSION_3_0 VERSION_3_1 VERSION_3_2 VERSION_HIGHER_THAN_EXISTS VERSION_UNK GL_EXT_GPU_SHADER_100 GL_EXT_GPU_SHADER4 glVersion glInstanceVersion glExtensionDrawTexture glThreedDrawTexture glExtensionGPUShader4 glExtensionGPUShader100 vertexBufferObjectSupport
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
    OpenGLCapabilities__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_CUSTOM_GL_SURFACE_VIEW(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_initialized(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glVersionString(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glShaderVersionString(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_shaderVersion(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glRenderer(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glVendor(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glExtensions(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_acceleratedString(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_maxTextureSize(this, 64)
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
    OpenGLCapabilities__uset_VERSION_UNK(this, jr_str(jls_c444375fdb272400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_GL_EXT_GPU_SHADER_100(this, jr_str(jls_5a3a3b2e0b77fb69))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_GL_EXT_GPU_SHADER4(this, jr_str(jls_4ace502d8f52d8dd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_glVersionString(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLCapabilities__uset_glInstanceVersion(this, OpenGLCapabilities__uget_VERSION_UNK(this))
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
    Return OpenGLCapabilities__uget_initialized(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_requireInitialization_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_initCapabilities_1__pO__xGL10%(this%, p_gl%)
    Local l_gl%, l_METHOD_NAME%, l_features%, l_openGLFeatureFactory%, l_openGLImageSpecificFactory%
    Local l_stringBuffer%, l_GL_SHADING_LANGUAGE_VERSION%, jt_0%, jt_1%, jt_2%, l_fixedES%, jt_3%
    Local jt_4%, jt_5%, l_startIndex%, jt_6%, l_e%, l_commonStrings%, jt_7%, l_stringUtil%, l_maxTextureSizeArray%
    Local jt_8%
    l_gl = p_gl
    l_METHOD_NAME = jr_str(jls_7dfba30ff7a805c1)
    Repeat
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_openGLImageSpecificFactory = OpenGLImageSpecificFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_glVersionString(this, jm_glGetString_1__hI(l_gl, GL10__sget_GL_VERSION()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_GL_SHADING_LANGUAGE_VERSION = 35724
        jt_2 = (OpenGLCapabilities__uget_glVersionString(this) <> 0)
        If jt_2 Then
            jt_0 = (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_e46cdbc6a13ba540)) <> 0)
            If Not jt_0 Then
                jt_0 = (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_fd52ca6cf759c88c)) <> 0)
            EndIf
            jt_1 = jt_0
            If Not jt_1 Then
                jt_1 = (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_513eab06add22c9e)) <> 0)
            EndIf
            jt_2 = (jt_1)
        EndIf
        l_fixedES = jt_2
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_4 = this
        If (l_fixedES <> 0) Then
            jt_3 = 0
        Else
            jt_3 = jm_glGetString_1__hI(l_gl, l_GL_SHADING_LANGUAGE_VERSION)
        EndIf
        OpenGLCapabilities__uset_glShaderVersionString(jt_4, jt_3)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (OpenGLCapabilities__uget_glShaderVersionString(this) = 0) Then
            OpenGLCapabilities__uset_glShaderVersionString(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
        EndIf
        Repeat
            jt_5 = (OpenGLCapabilities__uget_glShaderVersionString(this) <> 0)
            If jt_5 Then
                jt_5 = (String__m_indexOfChar_1(OpenGLCapabilities__uget_glShaderVersionString(this), 46) >= 0)
            EndIf
            If jt_5 Then
                l_startIndex = String__m_lastIndexOfChar_1(OpenGLCapabilities__uget_glShaderVersionString(this), 32)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_startIndex >= 0) Then
                    OpenGLCapabilities__uset_glShaderVersionString(this, jm_substring_1__hI(OpenGLCapabilities__uget_glShaderVersionString(this), (l_startIndex + 1)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                OpenGLCapabilities__uset_shaderVersion(this, Integer__s_parseInt_1__hS(jm_replace_2__hSS(OpenGLCapabilities__uget_glShaderVersionString(this), jgetf_PERIOD(CommonSeps__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Exit
        Forever
        jt_6 = (jexc <> 0)
        If jt_6 Then
            jt_6 = (jr_catch(jcid_Exception))
        EndIf
        If jt_6 Then
            l_e = jexc
            jexc = 0
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_4__hSOSU(OpenGLCapabilities__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, l_METHOD_NAME, l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_glRenderer(this, jm_glGetString_1__hI(l_gl, GL10__sget_GL_RENDERER()))
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_glVendor(this, jm_glGetString_1__hI(l_gl, GL10__sget_GL_VENDOR()))
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_glExtensions(this, jm_glGetString_1__hI(l_gl, GL10__sget_GL_EXTENSIONS()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(OpenGLCapabilities__uget_glExtensions(this), OpenGLCapabilities__uget_GL_EXT_GPU_SHADER_100(this)) >= 0) Then
            OpenGLCapabilities__uset_glExtensionGPUShader100(this, 1)
        Else
            OpenGLCapabilities__uset_glExtensionGPUShader100(this, 0)
        EndIf
        If (jm_indexOf_1__hS(OpenGLCapabilities__uget_glExtensions(this), OpenGLCapabilities__uget_GL_EXT_GPU_SHADER4(this)) >= 0) Then
            OpenGLCapabilities__uset_glExtensionGPUShader4(this, 1)
        Else
            OpenGLCapabilities__uset_glExtensionGPUShader4(this, 0)
        EndIf
        If (OpenGLCapabilities__uget_glRenderer(this) = 0) Then
            OpenGLCapabilities__uset_glRenderer(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
        EndIf
        If (jm_indexOf_1__hS(jm_toLowerCase_0(OpenGLCapabilities__uget_glRenderer(this)), jr_str(jls_488df53765636748)) >= 0) Then
            OpenGLCapabilities__uset_acceleratedString(this, jr_concat(jr_str(jls_5806b2f68e8bfeb4), OpenGLCapabilities__uget_glRenderer(this)))
            OpenGLCapabilities__uset_possiblyAccelerated(this, 0)
        Else
            OpenGLCapabilities__uset_acceleratedString(this, jr_concat(jr_str(jls_4afadba848dd3fda), OpenGLCapabilities__uget_glRenderer(this)))
            OpenGLCapabilities__uset_possiblyAccelerated(this, 1)
        EndIf
        OpenGLCapabilities__uset_glExtensionDrawTexture(this, 0)
        If (OpenGLCapabilities__uget_glVersionString(this) = 0) Then
            OpenGLCapabilities__uset_glVersionString(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_UNK(this))
        ElseIf (jm_indexOf_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_a275e48a7230abd7)) >= 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_1_0(this))
        ElseIf (jm_indexOf_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_40d0fdf6805052b3)) >= 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_1_1(this))
        ElseIf (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_77be9435cb4daf36)) <> 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_2_0(this))
        ElseIf (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_fb30af6ba7e58ded)) <> 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_3_0(this))
        ElseIf (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_5f4251cae7b9a1ac)) <> 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_3_1(this))
        ElseIf (jm_startsWith_1__hS(OpenGLCapabilities__uget_glVersionString(this), jr_str(jls_1db36e4e58e91821)) <> 0) Then
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_3_2(this))
        Else
            OpenGLCapabilities__uset_glVersion(this, OpenGLCapabilities__uget_VERSION_UNK(this))
        EndIf
        If jisa(jclass(l_gl), jcid_GL11) Then
            OpenGLCapabilities__uset_glInstanceVersion(this, OpenGLCapabilities__uget_VERSION_1_1(this))
        ElseIf jisa(jclass(l_gl), jcid_GL10) Then
            OpenGLCapabilities__uset_glInstanceVersion(this, OpenGLCapabilities__uget_VERSION_1_0(this))
        EndIf
        If (OpenGLCapabilities__uget_glVendor(this) = 0) Then
            OpenGLCapabilities__uset_glVendor(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
        EndIf
        If (OpenGLCapabilities__uget_glExtensions(this) = 0) Then
            OpenGLCapabilities__uset_glExtensions(this, jgetf_EMPTY_STRING(OpenGLCapabilities__uget_stringUtil(this)))
        EndIf
        If (OpenGLCapabilities__uget_possiblyAccelerated(this) <> 0) Then
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(jm_appendboolean_1__hZ(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_7478a5f7e9d71dd7)), ((OpenGLCapabilities__uget_glInstanceVersion(this) = OpenGLCapabilities__uget_VERSION_1_1(this)))), jr_str(jls_7d010443693eec25)), jm_isExtension_1__hU(this, jgetf_OPENGL_VERTEX_BUFFER_OBJECT(l_openGLFeatureFactory)))), this, l_METHOD_NAME)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_7 = (OpenGLCapabilities__uget_glInstanceVersion(this) = OpenGLCapabilities__uget_VERSION_1_1(this))
            If Not jt_7 Then
                jt_7 = (jm_isExtension_1__hU(this, jgetf_OPENGL_VERTEX_BUFFER_OBJECT(l_openGLFeatureFactory)) <> 0)
            EndIf
            If (jt_7) Then
                If (AndroidUtil__s_isAndroid_0() <> 0) Then
                    PreLogUtil__s_put_3__hSOS(jr_str(jls_b96bbf2cede611d4), this, l_METHOD_NAME)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    PreLogUtil__s_put_3__hSOS(jr_str(jls_3eac68ac7312d1c4), this, l_METHOD_NAME)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory)) <> 0) Then
            If (OpenGLCapabilities__uget_vertexBufferObjectSupport(this) <> 0) Then
                jm_setImageFactory_1__hO__xOpenGLESGL11VBOImageFactory(l_openGLImageSpecificFactory, OpenGLESGL11VBOImageFactory__new_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_append_1__hS(l_stringBuffer, jr_str(jls_d58a4cfaebf57f80))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(l_stringUtil, jgetf_OPENGL_DRAW_TEXTURE(l_openGLFeatureFactory)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_4117059db66402b2))
                If (jexc <> 0) Then
                    Exit
                EndIf
                PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setImageFactory_1__hO__xOpenGLESGL10ImageFactory(l_openGLImageSpecificFactory, OpenGLESGL10ImageFactory__new_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(l_stringUtil, jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_d6104af2d6a23fc7))
            If (jexc <> 0) Then
                Exit
            EndIf
            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, l_METHOD_NAME)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setImageFactory_1__hO__xOpenGLESGL10ImageFactory(l_openGLImageSpecificFactory, OpenGLESGL10ImageFactory__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_maxTextureSizeArray = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_glGetIntegerv_3__hIAI__xint_intA_int(l_gl, GL10__sget_GL_MAX_TEXTURE_SIZE(), l_maxTextureSizeArray, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_maxTextureSize(this, jr_aget(l_maxTextureSizeArray, 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLCapabilities__uset_initialized(this, 1)
        Exit
    Forever
    jt_8 = (jexc <> 0)
    If jt_8 Then
        jt_8 = (jr_catch(jcid_Exception))
    EndIf
    If jt_8 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(OpenGLCapabilities__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, l_METHOD_NAME, l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isExtension_1__pO__xOpenGLFeature%(this%, p_gameFeature%)
    Local l_gameFeature%, l_index%
    l_gameFeature = p_gameFeature
    l_index = jm_indexOf_1__hS(OpenGLCapabilities__uget_glExtensions(this), jm_getName_0(l_gameFeature))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isGlExtensionDrawTexture_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glExtensionDrawTexture(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isGlExtensionGPUShader100_0%(this%)
    Return OpenGLCapabilities__uget_glExtensionGPUShader100(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isGlExtensionGPUShader4_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glExtensionGPUShader4(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_getGlVersion_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glVersion(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_getGlVersionString_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glVersionString(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_getGlShaderVersion_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glShaderVersionString(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isGlThreedDrawTexture_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glThreedDrawTexture(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_getGlRenderer_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_glRenderer(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isVertexBufferObjectSupport_0%(this%)
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLCapabilities__uget_vertexBufferObjectSupport(this)
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_isTextureSizeValid_1__pI%(this%, p_widthAndHeight%)
    Local l_widthAndHeight%
    l_widthAndHeight = p_widthAndHeight
    jm_requireInitialization_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (OpenGLCapabilities__uget_maxTextureSize(this) >= l_widthAndHeight) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLCapabilities__m_toString_0%(this%)
    Local l_commonSeps%, l_stringBuffer%, l_tokenizer%, l_list%, l_size%, l_index%, jfirst_N77966%
    Local jt_0%, l_e%, l_commonStrings%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_de23ce8e646892d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OpenGLCapabilities__uget_glVersionString(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7239569d64c8522b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OpenGLCapabilities__uget_glShaderVersionString(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8f8df36fb569b098))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OpenGLCapabilities__uget_glRenderer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c872846968d38c6e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OpenGLCapabilities__uget_glVendor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c35e0f75bc02b90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OpenGLCapabilities__uget_acceleratedString(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_82f5ff3fde141d54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isVertexBufferObjectSupport_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fd1f8ca572bba2d9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, OpenGLCapabilities__uget_maxTextureSize(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a4d3a43960518e2f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_tokenizer = Tokenizer__new_1(jgetf_SPACE(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getTokensFromString_2__hSO__xString_BasicArrayListD(l_tokenizer, OpenGLCapabilities__uget_glExtensions(this), BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N77966 = 1
        Repeat
            If (Not jfirst_N77966) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N77966 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(OpenGLCapabilities__uget_stringUtil(this), jr_aget(jgetf_objectArray(l_list), l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jgetf_TOSTRING(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_1db36e4e58e91821 "OpenGL ES 3.2"
; jstr jls_3eac68ac7312d1c4 "VBO implementation was detected, but disabled for now"
; jstr jls_40d0fdf6805052b3 " 1.1"
; jstr jls_4117059db66402b2 " was not available"
; jstr jls_488df53765636748 "pixelflinger"
; jstr jls_4ace502d8f52d8dd "GL_EXT_gpu_shader4"
; jstr jls_4afadba848dd3fda "Probably for "
; jstr jls_513eab06add22c9e "OpenGL ES 1."
; jstr jls_55c82b601deae028 "3.0"
; jstr jls_5806b2f68e8bfeb4 "Probably Not for "
; jstr jls_5a3a3b2e0b77fb69 "GL_ARB_shading_language_100"
; jstr jls_5b068a95442c7d55 "3.1"
; jstr jls_5f4251cae7b9a1ac "OpenGL ES 3.1"
; jstr jls_6c35e0f75bc02b90 " Is Accelerated: "
; jstr jls_7239569d64c8522b " GL_SHADING_LANGUAGE_VERSION: "
; jstr jls_7478a5f7e9d71dd7 "VBO:?"
; jstr jls_777d45bbbcdf50d4 "1.1"
; jstr jls_77be9435cb4daf36 "OpenGL ES 2.0"
; jstr jls_7d010443693eec25 "||"
; jstr jls_7dfba30ff7a805c1 "initGLCapabilities"
; jstr jls_82f5ff3fde141d54 " VBO Support: "
; jstr jls_8af4fe0ed904f6a9 "999.999"
; jstr jls_8f8df36fb569b098 " GL_RENDERER: "
; jstr jls_a275e48a7230abd7 " 1.0"
; jstr jls_a4d3a43960518e2f " GL_EXTENSIONS: "
; jstr jls_acff46b161a3b7d6 "3.2"
; jstr jls_b96bbf2cede611d4 "VBO implementation was detected, but disabled by default for Android"
; jstr jls_c444375fdb272400 "Unk"
; jstr jls_c872846968d38c6e " GL_VENDOR: "
; jstr jls_d1bd83a33f1a841a "2.0"
; jstr jls_d58a4cfaebf57f80 "OpenGL is on but "
; jstr jls_d6104af2d6a23fc7 " is not on"
; jstr jls_de23ce8e646892d3 "GL_VERSION: "
; jstr jls_e46cdbc6a13ba540 "OpenGL ES-CM 1."
; jstr jls_e4c2e8edac362aca "1.0"
; jstr jls_fb30af6ba7e58ded "OpenGL ES 3.0"
; jstr jls_fd1f8ca572bba2d9 " Max Texture Size: "
; jstr jls_fd52ca6cf759c88c "OpenGL ES-CL 1."

