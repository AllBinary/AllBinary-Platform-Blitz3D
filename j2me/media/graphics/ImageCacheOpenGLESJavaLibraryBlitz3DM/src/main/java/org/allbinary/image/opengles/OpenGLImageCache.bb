; jpackage org.allbinary.image.opengles
; jclass OpenGLImageCache extends ImageCache
; jfield OpenGLImageCache imageCache preResourceImageUtil gl lock list renderer
Global OpenGLImageCache__sinit% = 0
Function OpenGLImageCache__clinit%()
    If (OpenGLImageCache__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__sinit = 1
    ImageCache__clinit()
    Return 0
    Return 0
End Function
Function OpenGLImageCache__initFields%(this%)
    OpenGLImageCache__uset_imageCache(this, ImageCacheFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__uset_preResourceImageUtil(this, PreResourceImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__uset_gl(this, NullGL10__sget_NULL_GL10())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__uset_lock(this, SynchObject__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__uset_renderer(this, AllBinaryRendererBase3__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageCache__init_0%(this%)
    ImageCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLImageCache__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLImageCache__new_0%()
    Local this%
    OpenGLImageCache__clinit()
    this = jnew(jcid_OpenGLImageCache, jsize_OpenGLImageCache)
    OpenGLImageCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageCache__m_addListener_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    OpenGLImageCache__uset_renderer(this, l_renderer)
    Return 0
    Return 0
End Function
Function OpenGLImageCache__m_update_1__pO%(this%, p_gl%)
    Local l_gl%, l_index%, jfirst_N77576%, l_openGLESImage%
    l_gl = p_gl
    OpenGLImageCache__uset_gl(this, l_gl)
    l_index = (jm_size_0(OpenGLImageCache__uget_list(this)) - 1)
    jfirst_N77576 = 1
    Repeat
        If (Not jfirst_N77576) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N77576 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_openGLESImage = (jr_aget(jgetf_objectArray(OpenGLImageCache__uget_list(this)), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_openGLESImage <> OpenGLESImage__sget_NULL_OPENGL_IMAGE()) Then
            jm_set_1__hO__xGL10(l_openGLESImage, l_gl)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageCache__m_createImage_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%, l_textureSize%, l_image2%, l_image%
    l_caller = p_caller
    l_width = p_width
    l_height = p_height
    l_textureSize = l_width
    If (l_height > l_width) Then
        l_textureSize = l_height
    EndIf
    While ((jirem(l_textureSize, 4)) <> 0)
        l_textureSize = (l_textureSize + 1)
    Wend
    l_width = l_textureSize
    l_height = l_textureSize
    l_image2 = jm_get_3__hSII(OpenGLImageCache__uget_imageCache(this), l_caller, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_encapsulate_1__hO__xImage(OpenGLImageCache__uget_preResourceImageUtil(this), l_image2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image <> NullImage__sget_NULL_IMAGE()) Then
        jm_add_1__hO__xImage(OpenGLImageCache__uget_list(this), l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function OpenGLImageCache__m_createImageFromInputStream_2__pOO%(this%, p_key%, p_inputStream%)
    Local l_key%, l_inputStream%, l_cachedImage%, l_image%
    l_key = p_key
    l_inputStream = p_inputStream
    l_cachedImage = jm_getWithKey_1__hO__xAny(OpenGLImageCache__uget_imageCache(this), l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_encapsulate_1__hO__xImage(OpenGLImageCache__uget_preResourceImageUtil(this), l_cachedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image <> NullImage__sget_NULL_IMAGE()) Then
        jm_add_1__hO__xImage(OpenGLImageCache__uget_list(this), l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function OpenGLImageCache__m_getGlP_0%(this%)
    Return OpenGLImageCache__uget_gl(this)
    Return 0
    Return 0
End Function
Function OpenGLImageCache__m_init_1__pO%(this%, p_image%)
    Local l_image%, jt_0%, l_e%
    l_image = p_image
    Repeat
        If (jm_contains_1__hO__xImage(OpenGLImageCache__uget_list(this), l_image) <> 0) Then
            jthrow(RuntimeException__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_add_1__hO__xImage(OpenGLImageCache__uget_list(this), l_image)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xImage(OpenGLImageCache__uget_renderer(this), l_image)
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
        jm_put_4__hSOSU(OpenGLImageCache__uget_logUtil(this), jgetf_EXCEPTION(OpenGLImageCache__uget_commonStrings(this)), this, jgetf_INIT(OpenGLImageCache__uget_commonStrings(this)), l_e)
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

