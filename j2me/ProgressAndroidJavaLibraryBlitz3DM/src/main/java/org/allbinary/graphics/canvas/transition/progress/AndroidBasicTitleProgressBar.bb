; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass AndroidBasicTitleProgressBar extends ProgressCanvas implements DisplayChangeEventListener
; jfield AndroidBasicTitleProgressBar showTitleProgressBarRunnable dismissTitleProgressBarRunnable titleProgressDialogPortionSetProgressRunnable titleProgressDialogSetProgressRunnable midletActivity portion IMAGE image animation
Global AndroidBasicTitleProgressBar__sinit% = 0
Global AndroidBasicTitleProgressBar__sv_RESOURCE% = 0
Function AndroidBasicTitleProgressBar__sget_RESOURCE%()
    AndroidBasicTitleProgressBar__clinit()
    Return AndroidBasicTitleProgressBar__sv_RESOURCE
    Return 0
End Function
Function AndroidBasicTitleProgressBar__sset_RESOURCE%(v%)
    AndroidBasicTitleProgressBar__clinit()
    AndroidBasicTitleProgressBar__sv_RESOURCE = v
    Return v
    Return 0
End Function
Global AndroidBasicTitleProgressBar__sv_background% = 0
Function AndroidBasicTitleProgressBar__sget_background%()
    AndroidBasicTitleProgressBar__clinit()
    Return AndroidBasicTitleProgressBar__sv_background
    Return 0
End Function
Function AndroidBasicTitleProgressBar__sset_background%(v%)
    AndroidBasicTitleProgressBar__clinit()
    AndroidBasicTitleProgressBar__sv_background = v
    Return v
    Return 0
End Function
Function AndroidBasicTitleProgressBar__clinit%()
    If (AndroidBasicTitleProgressBar__sinit <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__sinit = 1
    ProgressCanvas__clinit()
    AndroidBasicTitleProgressBar__sv_RESOURCE = jr_str(jls_7ccff502c22b8950)
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__initFields%(this%)
    AndroidBasicTitleProgressBar__uset_showTitleProgressBarRunnable(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_dismissTitleProgressBarRunnable(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_titleProgressDialogPortionSetProgressRunnable(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_titleProgressDialogSetProgressRunnable(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_midletActivity(this, AndroidUtil__sget_NULL_ACTIVITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_portion(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_IMAGE(this, jr_newArray(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_image(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__init_3%(this%, p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_backgroundBasicColor%, l_foregroundBasicColor%, l_size%, l_index%, jfirst_N86435%
    l_title = p_title
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ProgressCanvas__init_3(this, l_title, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(DisplayChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AndroidBasicTitleProgressBar__uget_IMAGE(this))
    l_index = 0
    jfirst_N86435 = 1
    Repeat
        If (Not jfirst_N86435) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N86435 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index, NullImage__sget_NULL_IMAGE())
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
Function AndroidBasicTitleProgressBar__new_3%(p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    AndroidBasicTitleProgressBar__clinit()
    this = jnew(jcid_AndroidBasicTitleProgressBar, jsize_AndroidBasicTitleProgressBar)
    AndroidBasicTitleProgressBar__init_3(this, p_title, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_init_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (AndroidBasicTitleProgressBar__sget_background() <> 0) Then
            jm_addResource_2__hSO(ResourceUtil__s_getInstance_0(), AndroidBasicTitleProgressBar__sget_RESOURCE(), Integer__new_1(AndroidBasicTitleProgressBar__sget_background()))
            If (jexc <> 0) Then
                Exit
            EndIf
            GameFeatureImageCacheFactory__s_init_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            AndroidBasicTitleProgressBar__uset_image(this, jm_getWithKey_1__hS(ImageCacheFactory__s_getInstance_0(), AndroidBasicTitleProgressBar__sget_RESOURCE()))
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_INIT(AndroidBasicTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__m_initActivity_1__pO%(this%, p_activity%)
    Local l_activity%, jt_0%, l_e%
    l_activity = p_activity
    Repeat
        If (AndroidBasicTitleProgressBar__uget_midletActivity(this) <> l_activity) Then
            AndroidBasicTitleProgressBar__uset_midletActivity(this, l_activity)
            AndroidBasicTitleProgressBar__uset_showTitleProgressBarRunnable(this, ShowTitleProgressBarRunnable__new_2(AndroidBasicTitleProgressBar__uget_midletActivity(this), this))
            If (jexc <> 0) Then
                Exit
            EndIf
            AndroidBasicTitleProgressBar__uset_dismissTitleProgressBarRunnable(this, DismissTitleProgressBarRunnable__new_2(AndroidBasicTitleProgressBar__uget_midletActivity(this), this))
            If (jexc <> 0) Then
                Exit
            EndIf
            AndroidBasicTitleProgressBar__uset_titleProgressDialogSetProgressRunnable(this, TitleProgressBarSetProgressRunnable__new_2(AndroidBasicTitleProgressBar__uget_midletActivity(this), this))
            If (jexc <> 0) Then
                Exit
            EndIf
            AndroidBasicTitleProgressBar__uset_titleProgressDialogPortionSetProgressRunnable(this, TitleProgressBarPortionSetProgressRunnable__new_2(AndroidBasicTitleProgressBar__uget_midletActivity(this), this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_loadProgressImages_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_updateCurrent_0(this)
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_INIT(AndroidBasicTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__m_updateCurrent_0%(this%)
    Local l_displayInfo%, l_currentImage%, jt_0%, l_e%
    Repeat
        If (jm_isBackground_0(this) = 0) Then
            AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (AndroidBasicTitleProgressBar__sget_background() <> 0) Then
            l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_currentImage = 0
            If (jm_isPortrait_0(l_displayInfo) <> 0) Then
                l_currentImage = jm_getImage_1__hI(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_currentImage = jm_getImage_1__hI(this, 2)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_currentImage = 0) Then
                AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                AndroidBasicTitleProgressBar__uset_animation(this, ImageAnimation__new_2(l_currentImage, AnimationBehavior__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_UPDATE(AndroidBasicTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        jm_loadProgressImages_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateCurrent_0(this)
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
        jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jr_concat(jgetf_EXCEPTION_LABEL(AndroidBasicTitleProgressBar__uget_commonStrings(this)), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e)), this, jgetf_ON_DISPLAY_CHANGE_EVENT(AndroidBasicTitleProgressBar__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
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
Function AndroidBasicTitleProgressBar__m_loadProgressImages_0%(this%)
    Local l_displayInfo%, l_lastWidth%, l_lastHeight%, jt_0%, l_e%, jt_1%
    Repeat
        l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lastWidth = jm_getLastWidth_0(l_displayInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lastHeight = jm_getLastHeight_0(l_displayInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isPortraitWH_2__hII(l_displayInfo, l_lastWidth, l_lastHeight) <> 0) Then
            jm_setImages_3__hIII(this, 0, l_lastWidth, l_lastHeight)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_setImages_3__hIII(this, 2, l_lastWidth, l_lastHeight)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_IllegalArgumentException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jr_concat(jr_str(jls_62dc947ce80c2e26), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e)), this, jr_str(jls_95a1b81f4610bd17))
        If (jexc <> 0) Then
            Return 0
        EndIf
        AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jr_concat(jgetf_EXCEPTION_LABEL(AndroidBasicTitleProgressBar__uget_commonStrings(this)), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e)), this, jr_str(jls_95a1b81f4610bd17))
            If (jexc <> 0) Then
                Return 0
            EndIf
            AndroidBasicTitleProgressBar__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_isInitialized_0%(this%)
    If (AndroidBasicTitleProgressBar__uget_midletActivity(this) <> AndroidUtil__sget_NULL_ACTIVITY()) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_start_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(AndroidBasicTitleProgressBar__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        ProgressCanvas__m_start_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_showTitleProgressBarRunnable(this))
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(AndroidBasicTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__m_end_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(AndroidBasicTitleProgressBar__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_dismissTitleProgressBarRunnable(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ProgressCanvas__m_end_0(this)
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(AndroidBasicTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__m_addEarlyPortion_3__pISI%(this%, p_value%, p_text%, p_index%)
    Local l_value%, l_text%, l_index%, jt_0%, l_e%
    l_value = p_value
    l_text = p_text
    l_index = p_index
    Repeat
        AndroidBasicTitleProgressBar__uset_portion(this, l_value)
        ProgressCanvas__m_addEarlyPortion_3__hISI(this, l_value, l_text, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AndroidBasicTitleProgressBar__uget_midletActivity(this) <> AndroidUtil__sget_NULL_ACTIVITY()) Then
            jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable(this))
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
        jm_put_4__hSOUU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, AndroidBasicTitleProgressBar__uget_ADD_PORTION(this), l_e)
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
Function AndroidBasicTitleProgressBar__m_addPortion_3__pISI%(this%, p_value%, p_text%, p_index%)
    Local l_value%, l_text%, l_index%, jt_0%, l_e%
    l_value = p_value
    l_text = p_text
    l_index = p_index
    Repeat
        AndroidBasicTitleProgressBar__uset_portion(this, l_value)
        ProgressCanvas__m_addPortion_3__hISI(this, l_value, l_text, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable(this))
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
        jm_put_4__hSOUU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, AndroidBasicTitleProgressBar__uget_ADD_PORTION(this), l_e)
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
Function AndroidBasicTitleProgressBar__m_addNormalPortion_2__pIS%(this%, p_value%, p_text%)
    Local l_value%, l_text%, jt_0%, l_e%
    l_value = p_value
    l_text = p_text
    Repeat
        AndroidBasicTitleProgressBar__uset_portion(this, l_value)
        ProgressCanvas__m_addNormalPortion_2__hIS(this, l_value, l_text)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable(this))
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
        jm_put_4__hSOUU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, AndroidBasicTitleProgressBar__uget_ADD_PORTION(this), l_e)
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
Function AndroidBasicTitleProgressBar__m_setValue_1__pI%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        ProgressCanvas__m_setValue_1__hI(this, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidBasicTitleProgressBar__uget_midletActivity(this), AndroidBasicTitleProgressBar__uget_titleProgressDialogSetProgressRunnable(this))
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jr_str(jls_d8d86578aa4d5aff), l_e)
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
Function AndroidBasicTitleProgressBar__m_waitUntilDisplayed_0%(this%)
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_setImages_3__pIII%(this%, p_index%, p_lastWidth%, p_lastHeight%)
    Local l_index%, l_lastWidth%, l_lastHeight%, l_image%, l_nextIndex%
    l_index = p_index
    l_lastWidth = p_lastWidth
    l_lastHeight = p_lastHeight
    l_image = AndroidBasicTitleProgressBar__uget_image(this)
    If (l_image <> NullImage__sget_NULL_IMAGE()) Then
        If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_FULL_SCREEN(MainFeatureFactory__s_getInstance_0())) <> 0) Then
            If (jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index) = NullImage__sget_NULL_IMAGE()) Then
                jr_aset(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index, jm_createImage2_7__hUODDDDZ(ImageScaleUtil__s_getInstance_0(), ImageCacheFactory__s_getInstance_0(), l_image, jl2d(l_lastWidth), jl2d(jm_getWidth_0(l_image)), jd((jf(jl2d(l_lastHeight)) - jf(1101004800))), jl2d(jm_getHeight_0(l_image)), 0))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_nextIndex = (l_index + 1)
            If (jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_nextIndex) = NullImage__sget_NULL_IMAGE()) Then
                jr_aset(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_nextIndex, jm_createImage2_7__hUODDDDZ(ImageScaleUtil__s_getInstance_0(), ImageCacheFactory__s_getInstance_0(), l_image, jl2d(l_lastWidth), jl2d(jm_getWidth_0(l_image)), jd((jf(jl2d(l_lastHeight)) - jf(1105199104))), jl2d(jm_getHeight_0(l_image)), 0))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_initOpenGL_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_preResourceImageUtil%, l_size%, l_index%, jfirst_N91761%
    l_graphics = p_graphics
    jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_INIT(AndroidBasicTitleProgressBar__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_image(this, jm_getWithKey_1__hS(GameFeatureImageCacheFactory__s_getInstance_0(), AndroidBasicTitleProgressBar__sget_RESOURCE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_preResourceImageUtil = PreResourceImageUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AndroidBasicTitleProgressBar__uget_IMAGE(this))
    l_index = 0
    jfirst_N91761 = 1
    Repeat
        If (Not jfirst_N91761) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N91761 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index) <> NullImage__sget_NULL_IMAGE()) Then
            jr_aset(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index, jm_encapsulate_1__hO(l_preResourceImageUtil, jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateCurrent_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_update_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_preResourceImageUtil%, l_size%, l_index%, jfirst_N92276%
    l_graphics = p_graphics
    jm_putF_3__hSOS(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_UPDATE(AndroidBasicTitleProgressBar__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initOpenGL_1__hO(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidBasicTitleProgressBar__uset_image(this, jm_getWithKey_1__hS(GameFeatureImageCacheFactory__s_getInstance_0(), AndroidBasicTitleProgressBar__sget_RESOURCE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_preResourceImageUtil = PreResourceImageUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AndroidBasicTitleProgressBar__uget_IMAGE(this))
    l_index = 0
    jfirst_N92276 = 1
    Repeat
        If (Not jfirst_N92276) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N92276 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index) <> NullImage__sget_NULL_IMAGE()) Then
            jm_update_2__hOO(l_preResourceImageUtil, l_graphics, jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index))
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
Function AndroidBasicTitleProgressBar__m_getImage_1__pI%(this%, p_index%)
    Local l_index%, l_image%
    l_index = p_index
    l_image = NullImage__sget_NULL_IMAGE()
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_FULL_SCREEN(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        l_image = jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_image = jr_aget(AndroidBasicTitleProgressBar__uget_IMAGE(this), (l_index + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_paint2_1__pO%(this%, p_graphics%)
    Local l_graphics%, jt_0%, l_e%
    l_graphics = p_graphics
    Repeat
        jm_paintXY_3__hOII(AndroidBasicTitleProgressBar__uget_animation(this), l_graphics, 0, 20)
        If (jexc <> 0) Then
            Exit
        EndIf
        ProgressCanvas__m_paint2_1__hO(this, l_graphics)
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
        jm_put_4__hSOSU(AndroidBasicTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidBasicTitleProgressBar__uget_commonStrings(this)), this, jgetf_PAINT(AndroidBasicTitleProgressBar__uget_canvasStrings(this)), l_e)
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
Function AndroidBasicTitleProgressBar__s_setBackgroundResource_1__pI%(p_background%)
    Local l_background%
    AndroidBasicTitleProgressBar__clinit()
    l_background = p_background
    AndroidBasicTitleProgressBar__sset_background(l_background)
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_setBackground_1__pZ%(this%, p_background%)
    Local l_background%
    l_background = p_background
    ProgressCanvas__m_setBackground_1__hZ(this, l_background)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateCurrent_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_setPortion_1__pI%(this%, p_portion%)
    Local l_portion%
    l_portion = p_portion
    AndroidBasicTitleProgressBar__uset_portion(this, l_portion)
    Return 0
    Return 0
End Function
Function AndroidBasicTitleProgressBar__m_getPortion_0%(this%)
    Return AndroidBasicTitleProgressBar__uget_portion(this)
    Return 0
    Return 0
End Function
; jstr jls_62dc947ce80c2e26 "IllegalArgumentException "
; jstr jls_7ccff502c22b8950 "ProgressImage"
; jstr jls_95a1b81f4610bd17 "loadProgressImages"
; jstr jls_d8d86578aa4d5aff "setValue"

