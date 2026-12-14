; jpackage org.allbinary.image.opengles
; jclass OpenGLESGL11ExtImage extends OpenGLESImage
; jfield OpenGLESGL11ExtImage logUtil a rectangle
Global OpenGLESGL11ExtImage__sinit% = 0
Function OpenGLESGL11ExtImage__clinit%()
    If (OpenGLESGL11ExtImage__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGL11ExtImage__sinit = 1
    OpenGLESImage__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImage__initFields%(this%)
    OpenGLESGL11ExtImage__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImage__init_3%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%, jt_0%, jt_1%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    OpenGLESImage__init_3(this, l_image, l_bitmapFactory, l_textureFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGL11ExtImage__initFields(this)
    jm_onDisplayChangeEvent_1__hU(this, jgetf_displayChangeEvent(DisplayInfoSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, jm_getHeight_0(this))
    jr_aput(jt_0, 2, jm_getWidth_0(this))
    jr_aput(jt_0, 3, (0 - jm_getHeight_0(this)))
    OpenGLESGL11ExtImage__uset_rectangle(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImage__new_3%(p_image%, p_bitmapFactory%, p_textureFactory%)
    Local this%
    OpenGLESGL11ExtImage__clinit()
    this = jnew(jcid_OpenGLESGL11ExtImage, jsize_OpenGLESGL11ExtImage)
    OpenGLESGL11ExtImage__init_3(this, p_image, p_bitmapFactory, p_textureFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL11ExtImage__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        jm_putF_3__hSOS(OpenGLESGL11ExtImage__uget_logUtil(this), jgetf_START(OpenGLESGL11ExtImage__uget_commonStrings(this)), this, jr_str(jls_4b619facd5beae3a))
        If (jexc <> 0) Then
            Exit
        EndIf
        OpenGLESGL11ExtImage__uset_a(this, (jm_getLastHeight_0(DisplayInfoSingleton__s_getInstance_0()) - jm_getHeight_0(this)))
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
        jm_put_4__hSOSU(OpenGLESGL11ExtImage__uget_logUtil(this), jgetf_EXCEPTION(OpenGLESGL11ExtImage__uget_commonStrings(this)), this, jr_str(jls_4b619facd5beae3a), l_e)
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
Function OpenGLESGL11ExtImage__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_gl11%
    l_gl = p_gl
    jm_onDisplayChangeEvent_1__hU(this, jgetf_displayChangeEvent(DisplayInfoSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gl11 = l_gl
    If (OpenGLESImage__m_initTexture_1__hO__xGL11(this, l_gl11) <> 0) Then
        jm_load_6__hOIIOIZ(OpenGLESGL11ExtImage__uget_textureFactory(this), l_gl11, GL10__sget_GL_TEXTURE_2D(), 0, this, 0, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_glTexParameteriv_4__hIIAI(l_gl11, GL10__sget_GL_TEXTURE_2D(), GL11Ext__sget_GL_TEXTURE_CROP_RECT_OES(), OpenGLESGL11ExtImage__uget_rectangle(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_glDisable_1__hI(l_gl11, GL10__sget_GL_TEXTURE_2D())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_logError_2__hOO(OpenGLLogUtil__s_getInstance_0(), l_gl11, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImage__m_draw_4__pOIII%(this%, p_gl%, p_x%, p_y%, p_z%)
    Local l_gl%, l_x%, l_y%, l_z%, l_gl11Ext%
    l_gl = p_gl
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_glEnable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glBindTexture_2__hII(l_gl, GL10__sget_GL_TEXTURE_2D(), jgetf_textureID(OpenGLESGL11ExtImage__uget_openGLESImageProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gl11Ext = l_gl
    jm_glDrawTexfOES_5__hDDDDD(l_gl11Ext, jl2d(l_x), jl2d(((OpenGLESGL11ExtImage__uget_a(this) - l_y))), jl2d(l_z), jl2d(jm_getWidth_0(this)), jl2d(jm_getHeight_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_glDisable_1__hI(l_gl, GL10__sget_GL_TEXTURE_2D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4b619facd5beae3a "onResize"

