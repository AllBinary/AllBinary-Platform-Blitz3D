; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass LazyProgressCanvas extends ProgressCanvas
Global LazyProgressCanvas__sinit% = 0
Function LazyProgressCanvas__clinit%()
    If (LazyProgressCanvas__sinit <> 0) Then
        Return 0
    EndIf
    LazyProgressCanvas__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__init_3%(this%, p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ProgressCanvas__init_3(this, l_title, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyProgressCanvas__initFields(this)
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__new_3%(p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    LazyProgressCanvas__clinit()
    this = jnew(jcid_LazyProgressCanvas, jsize_LazyProgressCanvas)
    LazyProgressCanvas__init_3(this, p_title, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LazyProgressCanvas__m_start_0%(this%)
    ProgressCanvas__m_start_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyProgressCanvas__uset_hasPainted(this, 0)
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__m_end_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(LazyProgressCanvas__uget_logUtil(this), jgetf_START(LazyProgressCanvas__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(LazyProgressCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_endActual_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        LazyProgressCanvas__uset_paintable(this, LazyProgressCanvas__uget_GAUGE_PAINTABLE(this))
        jm_runTask_0(ImageCacheFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_progressEnded_0(ImageCacheFactory__s_getInstance_0())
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
        jm_putF_3__hSOS(LazyProgressCanvas__uget_logUtil(this), jgetf_EXCEPTION(LazyProgressCanvas__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(LazyProgressCanvas__uget_commonStrings(this)))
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
Function LazyProgressCanvas__m_inGame_0%(this%)
    LazyProgressCanvas__uset_inGameProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__m_endFromInitialLazyLoadingComplete_0%(this%)
    ProgressCanvas__m_endFromInitialLazyLoadingComplete_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyProgressCanvas__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyProgressCanvas__m_endIfPaintedSinceStart_0%(this%)
    Local jt_0%
    jt_0 = (LazyProgressCanvas__uget_paintable(this) = LazyProgressCanvas__uget_GAUGE_PAINTABLE(this))
    If jt_0 Then
        jt_0 = (LazyProgressCanvas__uget_hasPainted(this) <> 0)
    EndIf
    If jt_0 Then
        jm_endFromInitialLazyLoadingComplete_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

