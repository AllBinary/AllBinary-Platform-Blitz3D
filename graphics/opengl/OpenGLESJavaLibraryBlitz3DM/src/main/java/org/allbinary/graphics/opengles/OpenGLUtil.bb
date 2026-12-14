; jpackage org.allbinary.graphics.opengles
; jclass OpenGLUtil extends Object
; jfield OpenGLUtil logUtil commonStrings renderStrings canvasStrings displayInfoSingleton preResourceImageUtil lockObject anyType list runnableList created surfaceCreatedAndInitialized
Global OpenGLUtil__sinit% = 0
Global OpenGLUtil__sv_instance% = 0
Function OpenGLUtil__sget_instance%()
    OpenGLUtil__clinit()
    Return OpenGLUtil__sv_instance
    Return 0
End Function
Function OpenGLUtil__sset_instance%(v%)
    OpenGLUtil__clinit()
    OpenGLUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLUtil__clinit%()
    If (OpenGLUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__sinit = 1
    Object__clinit()
    OpenGLUtil__sv_instance = OpenGLUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLUtil__initFields%(this%)
    OpenGLUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_renderStrings(this, RendererStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_preResourceImageUtil(this, PreResourceImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_lockObject(this, SynchObject__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_anyType(this, SynchObject__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_runnableList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_created(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__uset_surfaceCreatedAndInitialized(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLUtil__initFields(this)
    Return 0
End Function
Function OpenGLUtil__new_0%()
    Local this%
    OpenGLUtil__clinit()
    this = jnew(jcid_OpenGLUtil, jsize_OpenGLUtil)
    OpenGLUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLUtil__s_getInstance_0%()
    OpenGLUtil__clinit()
    Return OpenGLUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_onSurfaceCreated_1__pO%(this%, p_gl%)
    Local l_gl%, jt_0%, l_e%
    l_gl = p_gl
    Repeat
        If (OpenGLUtil__uget_created(this) = 0) Then
            OpenGLUtil__uset_created(this, 1)
            PreLogUtil__s_put_3__hSOS(jr_concat(jgetf_START_LABEL(CommonLabels__s_getInstance_0()), jm_toString_0(OpenGLCapabilities__s_getInstance_0())), this, jgetf_ON_SURFACE_CREATED(OpenGLUtil__uget_renderStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(OpenGLUtil__uget_logUtil(this), jgetf_EXCEPTION(OpenGLUtil__uget_commonStrings(this)), this, jgetf_ON_SURFACE_CREATED(OpenGLUtil__uget_renderStrings(this)), l_e)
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
Function OpenGLUtil__m_onSurfaceCreated_2__pOO%(this%, p_gl%, p_loadTextures%)
    Local l_gl%, l_loadTextures%, jt_0%, l_e%
    l_gl = p_gl
    l_loadTextures = p_loadTextures
    Repeat
        jm_load_1__hO__xGL10(l_loadTextures, l_gl)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_logError_1__hO__xGL10(OpenGLLogUtil__s_getInstance_0(), l_gl)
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
        jm_put_4__hSOSU(OpenGLUtil__uget_logUtil(this), jgetf_EXCEPTION(OpenGLUtil__uget_commonStrings(this)), this, jgetf_ON_SURFACE_CREATED(OpenGLUtil__uget_renderStrings(this)), l_e)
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
Function OpenGLUtil__m_onSurfaceChanged_2__pOO%(this%, p_gl%, p_graphics%)
    Local l_gl%, l_graphics%, l_progressCanvas%
    l_gl = p_gl
    l_graphics = p_graphics
    If (OpenGLUtil__uget_surfaceCreatedAndInitialized(this) = 0) Then
        jm_init_0(l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        OpenGLUtil__uset_surfaceCreatedAndInitialized(this, 1)
    EndIf
    jm_update_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO__xOpenGLESGraphics(l_progressCanvas, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO__xGL10((OpenGLImageCacheFactory__s_getInstance_0()), l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processRunnables_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_1__hO__xGL10(this, l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_addImage_1__pO%(this%, p_image%)
    Local l_image%, l_encapsulateImage%
    l_image = p_image
    l_encapsulateImage = jm_encapsulate_1__hO__xImage(OpenGLUtil__uget_preResourceImageUtil(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_encapsulateImage <> l_image) Then
        jm_add_1__hO__xImage(OpenGLUtil__uget_list(this), l_encapsulateImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_encapsulateImage
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_clear_0%(this%)
    jm_clear_0(OpenGLUtil__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_addRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    If (jm_contains_1__hO__xRunnable(OpenGLUtil__uget_runnableList(this), l_runnable) = 0) Then
        jm_add_1__hO__xRunnable(OpenGLUtil__uget_runnableList(this), l_runnable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(OpenGLUtil__uget_displayInfoSingleton(this), jgetf_SCALED_IMAGES(OpenGLUtil__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_processRunnables_0%(this%)
    Local l_runnable%, l_size%, l_index%, jfirst_N88931%
    l_runnable = 0
    l_size = jm_size_0(OpenGLUtil__uget_runnableList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N88931 = 1
    Repeat
        If (Not jfirst_N88931) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N88931 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_runnable = jm_get_1__hI(OpenGLUtil__uget_runnableList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_run_0(l_runnable)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(OpenGLUtil__uget_runnableList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_size%, l_image%, l_index2%, jfirst_N89230%
    l_gl = p_gl
    l_size = jm_size_0(OpenGLUtil__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = 0
    l_index2 = 0
    jfirst_N89230 = 1
    Repeat
        If (Not jfirst_N89230) Then
            l_index2 = (l_index2 + 1)
        EndIf
        jfirst_N89230 = 0
        If (Not (l_index2 < l_size)) Then
            Exit
        EndIf
        l_image = jm_get_1__hI(OpenGLUtil__uget_list(this), l_index2)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_set_1__hO__xGL10(l_image, l_gl)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

