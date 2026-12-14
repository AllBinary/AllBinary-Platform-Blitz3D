; jpackage org.allbinary.configuration
; jclass ApplicationConfiguration extends Object
; jfield ApplicationConfiguration logUtil fullscreen showTitleBar progressBarView
Global ApplicationConfiguration__sinit% = 0
Global ApplicationConfiguration__sv_instance% = 0
Function ApplicationConfiguration__sget_instance%()
    ApplicationConfiguration__clinit()
    Return ApplicationConfiguration__sv_instance
    Return 0
End Function
Function ApplicationConfiguration__sset_instance%(v%)
    ApplicationConfiguration__clinit()
    ApplicationConfiguration__sv_instance = v
    Return v
    Return 0
End Function
Function ApplicationConfiguration__clinit%()
    If (ApplicationConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__sinit = 1
    Object__clinit()
    ApplicationConfiguration__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__initFields%(this%)
    ApplicationConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_fullscreen(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_showTitleBar(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_progressBarView(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__s_getInstance_0%()
    ApplicationConfiguration__clinit()
    If (ApplicationConfiguration__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ApplicationConfiguration__sset_instance(ApplicationConfiguration__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ApplicationConfiguration__sget_instance()
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__initFields(this)
    Repeat
        jm_read_0(this)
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
        jm_put_4__hSOSU(ApplicationConfiguration__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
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
Function ApplicationConfiguration__new_0%()
    Local this%
    ApplicationConfiguration__clinit()
    this = jnew(jcid_ApplicationConfiguration, jsize_ApplicationConfiguration)
    ApplicationConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ApplicationConfiguration__m_read_0%(this%)
    jm_setFullscreen_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProgressBarView_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setShowTitleBar_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ApplicationConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_85611aa86b725401), jm_toString_0(this)), this, jr_str(jls_ecae13117d6f0584))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_write_0%(this%)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_update_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%, l_features%
    l_gameFeature = p_gameFeature
    If (l_gameFeature = jgetf_FULL_SCREEN(MainFeatureFactory__s_getInstance_0())) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            If (jm_isFullscreen_0(this) = 0) Then
                jm_setFullscreen_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            If (jm_isFullscreen_0(this) <> 0) Then
                jm_setFullscreen_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setFullscreen_1__pZ%(this%, p_fullscreen%)
    Local l_fullscreen%
    l_fullscreen = p_fullscreen
    ApplicationConfiguration__uset_fullscreen(this, l_fullscreen)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isFullscreen_0%(this%)
    Return ApplicationConfiguration__uget_fullscreen(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setShowTitleBar_1__pZ%(this%, p_showTitleBar%)
    Local l_showTitleBar%
    l_showTitleBar = p_showTitleBar
    ApplicationConfiguration__uset_showTitleBar(this, l_showTitleBar)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isShowTitleBar_0%(this%)
    Return ApplicationConfiguration__uget_showTitleBar(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setProgressBarView_1__pZ%(this%, p_progressBarView%)
    Local l_progressBarView%
    l_progressBarView = p_progressBarView
    ApplicationConfiguration__uset_progressBarView(this, l_progressBarView)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isProgressBarView_0%(this%)
    Return ApplicationConfiguration__uget_progressBarView(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ae926fa4ed4d57c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFullscreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_20e68cd19a96c39c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isProgressBarView_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_05438d17909040c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isShowTitleBar_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_05438d17909040c8 " isShowTitleBar: "
; jstr jls_20e68cd19a96c39c " isProgressBarView: "
; jstr jls_85611aa86b725401 "Read Configuration: "
; jstr jls_ae926fa4ed4d57c8 "isFullscreen: "
; jstr jls_ecae13117d6f0584 "read"

