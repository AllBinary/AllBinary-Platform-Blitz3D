; jpackage org.allbinary.canvas
; jclass FullScreenUtil extends Object
Global FullScreenUtil__sinit% = 0
Global FullScreenUtil__sv_instance% = 0
Function FullScreenUtil__sget_instance%()
    FullScreenUtil__clinit()
    Return FullScreenUtil__sv_instance
    Return 0
End Function
Function FullScreenUtil__sset_instance%(v%)
    FullScreenUtil__clinit()
    FullScreenUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FullScreenUtil__clinit%()
    If (FullScreenUtil__sinit <> 0) Then
        Return 0
    EndIf
    FullScreenUtil__sinit = 1
    Object__clinit()
    FullScreenUtil__sv_instance = FullScreenUtil__new_0()
    Return 0
    Return 0
End Function
Function FullScreenUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function FullScreenUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FullScreenUtil__initFields(this)
    Return 0
End Function
Function FullScreenUtil__new_0%()
    Local this%
    FullScreenUtil__clinit()
    this = jnew(jcid_FullScreenUtil, jsize_FullScreenUtil)
    FullScreenUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FullScreenUtil__s_getInstance_0%()
    FullScreenUtil__clinit()
    Return FullScreenUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FullScreenUtil__m_initOnRun_2__pOO%(this%, p_fullScreenInterface%, p_commandListener%)
    Local l_fullScreenInterface%, l_commandListener%
    l_fullScreenInterface = p_fullScreenInterface
    l_commandListener = p_commandListener
    jm_waitOnNotify_1__hI((l_fullScreenInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_commandListener <> 0) Then
        jm_init_1__hO__xCanvas(this, l_fullScreenInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FullScreenUtil__m_init_1__pO%(this%, p_fullScreenInterface%)
    Local l_fullScreenInterface%, l_mainFeatureFactory%, l_features%
    l_fullScreenInterface = p_fullScreenInterface
    l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_FULL_SCREEN(l_mainFeatureFactory)) <> 0) Then
        jm_setFullScreenMode_1__hZ(l_fullScreenInterface, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setFullScreenMode_1__hZ(l_fullScreenInterface, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FullScreenUtil__m_isScreenChange_1__pZ%(this%, p_isFullScreen%)
    Local l_isFullScreen%, l_mainFeatureFactory%, l_features%
    l_isFullScreen = p_isFullScreen
    l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_FULL_SCREEN(l_mainFeatureFactory)) <> l_isFullScreen) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FullScreenUtil__m_isScreenChangeCanvas_1__pO%(this%, p_fullScreenInterface%)
    Local l_fullScreenInterface%
    l_fullScreenInterface = p_fullScreenInterface
    Return jm_isScreenChange_1__hZ(this, jm_isFullScreenMode_0(l_fullScreenInterface))
    Return 0
    Return 0
End Function

