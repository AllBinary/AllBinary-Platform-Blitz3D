; jpackage org.allbinary.thread
; jclass ConcurrentImageLoadingProcessor extends BaseImageLoadingProcessor
; jfield ConcurrentImageLoadingProcessor logUtil runnable
Global ConcurrentImageLoadingProcessor__sinit% = 0
Function ConcurrentImageLoadingProcessor__clinit%()
    If (ConcurrentImageLoadingProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ConcurrentImageLoadingProcessor__sinit = 1
    BaseImageLoadingProcessor__clinit()
    Return 0
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__initFields%(this%)
    ConcurrentImageLoadingProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__init_1%(this%, p_imageCache%)
    Local l_imageCache%
    l_imageCache = p_imageCache
    BaseImageLoadingProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConcurrentImageLoadingProcessor__initFields(this)
    ConcurrentImageLoadingProcessor__uset_runnable(this, ImageCacheRunnable__new_2(this, l_imageCache))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__new_1%(p_imageCache%)
    Local this%
    ConcurrentImageLoadingProcessor__clinit()
    this = jnew(jcid_ConcurrentImageLoadingProcessor, jsize_ConcurrentImageLoadingProcessor)
    ConcurrentImageLoadingProcessor__init_1(this, p_imageCache)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__m_runTask_0%(this%)
    If (jm_isRunning_0(ConcurrentImageLoadingProcessor__uget_runnable(this)) = 0) Then
        jm_runTask_1__hO(ImageThreadPool__s_getInstance_0(), ConcurrentImageLoadingProcessor__uget_runnable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageCacheRunnable extends BaseImageLoadingProcessor
; jfield ImageCacheRunnable jouter imageCache
; jouter ImageCacheRunnable ConcurrentImageLoadingProcessor
Global ImageCacheRunnable__sinit% = 0
Function ImageCacheRunnable__clinit%()
    If (ImageCacheRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ImageCacheRunnable__sinit = 1
    BaseImageLoadingProcessor__clinit()
    Return 0
    Return 0
End Function
Function ImageCacheRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__init_1%(this%, p_imageCache%)
    Local l_imageCache%
    l_imageCache = p_imageCache
    BaseImageLoadingProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConcurrentImageLoadingProcessor__initFields(this)
    ConcurrentImageLoadingProcessor__uset_imageCache(this, l_imageCache)
    Return 0
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__new_1%(p_imageCache%)
    Local this%
    ConcurrentImageLoadingProcessor__clinit()
    this = jnew(jcid_ConcurrentImageLoadingProcessor, jsize_ConcurrentImageLoadingProcessor)
    ConcurrentImageLoadingProcessor__init_1(this, p_imageCache)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConcurrentImageLoadingProcessor__m_run_0%(this%)
    Local l_logUtil%, l_progressCanvas%, jt_0%, l_e%, l_commonStrings%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_waitForLoadNow_0(ConcurrentImageLoadingProcessor__uget_imageCache(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_loadImages_0(ConcurrentImageLoadingProcessor__uget_imageCache(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_loadRemainingAnimations_0(ConcurrentImageLoadingProcessor__uget_imageCache(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jgetf_inProgress(l_progressCanvas) = 0) Then
            jm_endFromInitialLazyLoadingComplete_0(l_progressCanvas)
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
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

