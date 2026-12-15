; jpackage org.allbinary.graphics.displayable
; jclass DisplayInfoSingleton extends Object
; jfield DisplayInfoSingleton logUtil commonLabels commonSeps commonStrings ORIENTATION ADJUSTING_FOR_SCALING_IN_PORTRAIT ADJUSTING_FOR_SCALING_IN_LANDSCAPE last lastHalf full top left xOffset yOffset scaleLargestTo WIDTH HEIGHT CUSTOM_WIDTH CUSTOM_HEIGHT scalableListener displayRatio ratio SET_LAST_SIZE_METHOD_NAME FULL_WIDTH FULL_HEIGHT LAST_WIDTH LAST_HEIGHT PORTRAIT LANDSCAPE displayChangeEvent FIRE_METHOD_NAME REASON UPDATE_FROM_ORIENTATION_CHANGE list DISPLAY_INFO FULL LAST LAST_HALF
Global DisplayInfoSingleton__sinit% = 0
Global DisplayInfoSingleton__sv_SINGLETON% = 0
Function DisplayInfoSingleton__sget_SINGLETON%()
    DisplayInfoSingleton__clinit()
    Return DisplayInfoSingleton__sv_SINGLETON
    Return 0
End Function
Function DisplayInfoSingleton__sset_SINGLETON%(v%)
    DisplayInfoSingleton__clinit()
    DisplayInfoSingleton__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function DisplayInfoSingleton__clinit%()
    If (DisplayInfoSingleton__sinit <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__sinit = 1
    Object__clinit()
    DisplayInfoSingleton__sv_SINGLETON = DisplayInfoSingleton__new_0()
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__initFields%(this%)
    DisplayInfoSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_commonLabels(this, CommonLabels__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_ORIENTATION(this, jr_str(jls_76b8a0c10dc65011))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_ADJUSTING_FOR_SCALING_IN_PORTRAIT(this, jr_str(jls_052b4f0ffe6ac769))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_ADJUSTING_FOR_SCALING_IN_LANDSCAPE(this, jr_str(jls_44b9e9956fdb0b8b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_last(this, jr_newArray(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_lastHalf(this, jr_newArray(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_full(this, jr_newArray(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_WIDTH(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_HEIGHT(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_CUSTOM_WIDTH(this, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_CUSTOM_HEIGHT(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_scalableListener(this, BaseScalable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_ratio(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_SET_LAST_SIZE_METHOD_NAME(this, jr_str(jls_14d17268ae1475d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_FULL_WIDTH(this, jr_str(jls_b5d9576cc8769f2c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_FULL_HEIGHT(this, jr_str(jls_d53eb21f8fa24f64))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_LAST_WIDTH(this, jr_str(jls_3a41b18400da66fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_LAST_HEIGHT(this, jr_str(jls_9d2eca7edd38558b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_PORTRAIT(this, jr_str(jls_1c7444be9626d149))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_LANDSCAPE(this, jr_str(jls_815dff01257e5ef1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_displayChangeEvent(this, DisplayChangeEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_FIRE_METHOD_NAME(this, jr_str(jls_015f28b9df1bdd36))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_REASON(this, jr_str(jls_bc150b0ab4d6ff6f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_UPDATE_FROM_ORIENTATION_CHANGE(this, jr_str(jls_cb84a149c5cc9b47))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_DISPLAY_INFO(this, jr_str(jls_daaf78b65b24212c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_FULL(this, jr_str(jls_e9dc924f238fa6cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_LAST(this, jr_str(jls_98bd1c45684cf587))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_LAST_HALF(this, jr_str(jls_a0afe2080dbf9b36))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__s_getInstance_0%()
    DisplayInfoSingleton__clinit()
    Return DisplayInfoSingleton__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__init_0%(this%)
    Local l_size%, l_index%, jfirst_N69628%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__initFields(this)
    l_size = jr_alen(DisplayInfoSingleton__uget_last(this))
    l_index = 0
    jfirst_N69628 = 1
    Repeat
        If (Not jfirst_N69628) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69628 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(DisplayInfoSingleton__uget_last(this), l_index, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(DisplayInfoSingleton__uget_lastHalf(this), l_index, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(DisplayInfoSingleton__uget_full(this), l_index, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AndroidUtil__s_isAndroid_0() <> 0) Then
        DisplayInfoSingleton__uset_scaleLargestTo(this, 1142947840)
    Else
        DisplayInfoSingleton__uset_scaleLargestTo(this, 1149698048)
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__new_0%()
    Local this%
    DisplayInfoSingleton__clinit()
    this = jnew(jcid_DisplayInfoSingleton, jsize_DisplayInfoSingleton)
    DisplayInfoSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisplayInfoSingleton__m_getLastHalf_0%(this%)
    Return DisplayInfoSingleton__uget_lastHalf(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLast_0%(this%)
    Return DisplayInfoSingleton__uget_last(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getFull_0%(this%)
    Return DisplayInfoSingleton__uget_full(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getScaleLargestTo_0%(this%)
    Return DisplayInfoSingleton__uget_scaleLargestTo(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setScaleLargestTo_1__pI%(this%, p_scaleLargestTo%)
    Local l_scaleLargestTo%
    l_scaleLargestTo = p_scaleLargestTo
    DisplayInfoSingleton__uset_scaleLargestTo(this, jl2d(l_scaleLargestTo))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setLastSize_3__pIIS%(this%, p_aLastWidth%, p_aLastHeight%, p_reason%)
    Local l_aLastWidth%, l_aLastHeight%, l_reason%, jt_0%
    l_aLastWidth = p_aLastWidth
    l_aLastHeight = p_aLastHeight
    l_reason = p_reason
    jt_0 = (jr_aget(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_WIDTH(this)) <> l_aLastWidth)
    If Not jt_0 Then
        jt_0 = (jr_aget(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_HEIGHT(this)) <> l_aLastHeight)
    EndIf
    If jt_0 Then
        jm_setLastSizeForce_3__hIIS(this, l_aLastWidth, l_aLastHeight, l_reason)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setLastSizeForce_3__pIIS%(this%, p_aLastWidth%, p_aLastHeight%, p_reason%)
    Local l_aLastWidth%, l_aLastHeight%, l_reason%, l_stringMaker%, l_aFullWidth%, l_aFullHeight%
    Local l_operatingSystemInterface%
    l_aLastWidth = p_aLastWidth
    l_aLastHeight = p_aLastHeight
    l_reason = p_reason
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jgetf_START_LABEL(CommonLabels__s_getInstance_0())), l_reason)), this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aFullWidth = l_aLastWidth
    l_aFullHeight = l_aLastHeight
    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_FULL_WIDTH(this)), l_aFullWidth), DisplayInfoSingleton__uget_FULL_HEIGHT(this)), l_aFullHeight), jm_toString_0(this))), this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(l_operatingSystemInterface) <> 0) Then
        l_aLastWidth = jidiv((l_aLastWidth * jm_getOverScanXPercent_0(l_operatingSystemInterface)), 100)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_aLastHeight = jidiv((l_aLastHeight * jm_getOverScanYPercent_0(l_operatingSystemInterface)), 100)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isScalable_0(l_operatingSystemInterface) <> 0) Then
        If (jm_isPortraitWH_2__hII(this, l_aLastWidth, l_aLastHeight) <> 0) Then
            If (jf(jl2d(l_aLastHeight)) > jf(DisplayInfoSingleton__uget_scaleLargestTo(this))) Then
                DisplayInfoSingleton__uset_displayRatio(this, jd((jf(DisplayInfoSingleton__uget_scaleLargestTo(this)) / jf(jl2d(l_aLastHeight)))))
                DisplayInfoSingleton__uset_ratio(this, jd((jf(jl2d(l_aLastHeight)) / jf(DisplayInfoSingleton__uget_scaleLargestTo(this)))))
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_PORTRAIT(this)), DisplayInfoSingleton__uget_displayRatio(this))), this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_aLastWidth = jr_d2i((jd((jf(jl2d(l_aLastWidth)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                l_aLastHeight = jr_d2i((jd((jf(jl2d(l_aLastHeight)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                DisplayInfoSingleton__uset_ratio(this, 1065353216)
                jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            If (jf(jl2d(l_aLastWidth)) > jf(DisplayInfoSingleton__uget_scaleLargestTo(this))) Then
                DisplayInfoSingleton__uset_displayRatio(this, jd((jf(DisplayInfoSingleton__uget_scaleLargestTo(this)) / jf(jl2d(l_aLastWidth)))))
                DisplayInfoSingleton__uset_ratio(this, jd((jf(jl2d(l_aLastWidth)) / jf(DisplayInfoSingleton__uget_scaleLargestTo(this)))))
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_LANDSCAPE(this)), DisplayInfoSingleton__uget_displayRatio(this))), this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_aLastWidth = jr_d2i((jd((jf(jl2d(l_aLastWidth)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                l_aLastHeight = jr_d2i((jd((jf(jl2d(l_aLastHeight)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                DisplayInfoSingleton__uset_ratio(this, 1065353216)
                jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_LAST_WIDTH(this)), l_aLastWidth), DisplayInfoSingleton__uget_LAST_HEIGHT(this)), l_aLastHeight)), this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_xOffset(this, (l_aFullWidth - l_aLastWidth))
    DisplayInfoSingleton__uset_yOffset(this, (l_aFullHeight - l_aLastHeight))
    DisplayInfoSingleton__uset_left(this, jm_getLeft_1__hI(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_xOffset(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInfoSingleton__uset_top(this, jm_getTop_1__hI(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_yOffset(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_WIDTH(this), l_aFullWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_HEIGHT(this), l_aFullHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this), l_aLastWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_WIDTH(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this), l_aLastHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_HEIGHT(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCustom_3__hIID(SWTJOGLProcessor__s_getInstance_0(), l_aLastWidth, l_aLastHeight, DisplayInfoSingleton__uget_ratio(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(this, DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_isPortraitWH_2__pII%(this%, p_lastWidth%, p_lastHeight%)
    Local l_lastWidth%, l_lastHeight%
    l_lastWidth = p_lastWidth
    l_lastHeight = p_lastHeight
    If (l_lastHeight > l_lastWidth) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_isPortrait_0%(this%)
    Return jm_isPortraitWH_2__hII(this, jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this)), jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this)))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_add_1__pS%(this%, p_reason%)
    Local l_reason%, l_stringMaker%
    l_reason = p_reason
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_REASON(this)), l_reason)), this, DisplayInfoSingleton__uget_FIRE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hOOS(DisplayInfoSingleton__uget_logUtil(this), jm_toStringAppend_1__hO__xStringMaker(this, l_stringMaker), this, DisplayInfoSingleton__uget_FIRE_METHOD_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(DisplayInfoSingleton__uget_list(this), l_reason)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_process_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_size_0(DisplayInfoSingleton__uget_list(this)) > 0) Then
            jm_processForced_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_clear_0(DisplayInfoSingleton__uget_list(this))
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(DisplayInfoSingleton__uget_commonStrings(this)), this, DisplayInfoSingleton__uget_FIRE_METHOD_NAME(this), l_e)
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
Function DisplayInfoSingleton__m_processForced_0%(this%)
    Local l_swtJOGLProcessor%, jt_0%, l_e%
    Repeat
        l_swtJOGLProcessor = SWTJOGLProcessor__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_swtJOGLProcessor)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(DisplayChangeEventHandler__s_getInstance_0(), DisplayInfoSingleton__uget_displayChangeEvent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(LastDisplayChangeEventHandler__s_getInstance_0(), DisplayInfoSingleton__uget_displayChangeEvent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onSurfaceChanged_0(l_swtJOGLProcessor)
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(DisplayInfoSingleton__uget_commonStrings(this)), this, DisplayInfoSingleton__uget_FIRE_METHOD_NAME(this), l_e)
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
Function DisplayInfoSingleton__m_update_2__pOS__xDisplayable_String%(this%, p_displayable%, p_reason%)
    Local l_displayable%, l_reason%, l_aLastWidth%, l_aLastHeight%, l_aFullWidth%, l_aFullHeight%
    Local l_stringMaker%, l_features%, l_openGLFeatureFactory%, jt_0%, jt_1%, l_operatingSystemInterface%
    l_displayable = p_displayable
    l_reason = p_reason
    l_aLastWidth = jm_getWidth_0(l_displayable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aLastHeight = jm_getHeight_0(l_displayable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aFullWidth = l_aLastWidth
    l_aFullHeight = l_aLastHeight
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jgetf_START_LABEL(CommonLabels__s_getInstance_0())), l_reason), DisplayInfoSingleton__uget_LAST_WIDTH(this)), l_aLastWidth), DisplayInfoSingleton__uget_LAST_HEIGHT(this)), l_aLastHeight), jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this))), jm_toString_0(this))), this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_aLastWidth > 0) And (l_aLastHeight > 0)) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(l_openGLFeatureFactory)) = 0)
        If Not jt_0 Then
            jt_0 = (jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this)) <> l_aLastWidth)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this)) <> l_aLastHeight)
        EndIf
        If jt_1 Then
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_UPDATE_FROM_ORIENTATION_CHANGE(this))), this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isOverScan_0(l_operatingSystemInterface) <> 0) Then
                l_aLastWidth = jidiv((l_aLastWidth * jm_getOverScanXPercent_0(l_operatingSystemInterface)), 100)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_aLastHeight = jidiv((l_aLastHeight * jm_getOverScanYPercent_0(l_operatingSystemInterface)), 100)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jm_isScalable_0(l_operatingSystemInterface) <> 0) Then
                If (jm_isPortraitWH_2__hII(this, l_aLastWidth, l_aLastHeight) <> 0) Then
                    If (jf(jl2d(l_aLastHeight)) > jf(DisplayInfoSingleton__uget_scaleLargestTo(this))) Then
                        DisplayInfoSingleton__uset_displayRatio(this, jd((jf(DisplayInfoSingleton__uget_scaleLargestTo(this)) / jf(jl2d(l_aLastHeight)))))
                        DisplayInfoSingleton__uset_ratio(this, jd((jf(jl2d(l_aLastHeight)) / jf(DisplayInfoSingleton__uget_scaleLargestTo(this)))))
                        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_PORTRAIT(this)), DisplayInfoSingleton__uget_displayRatio(this))), this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        l_aLastWidth = jr_d2i((jd((jf(jl2d(l_aLastWidth)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                        l_aLastHeight = jr_d2i((jd((jf(jl2d(l_aLastHeight)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                        jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    Else
                        DisplayInfoSingleton__uset_ratio(this, 1065353216)
                        jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    EndIf
                Else
                    If (jf(jl2d(l_aLastWidth)) > jf(DisplayInfoSingleton__uget_scaleLargestTo(this))) Then
                        DisplayInfoSingleton__uset_displayRatio(this, jd((jf(DisplayInfoSingleton__uget_scaleLargestTo(this)) / jf(jl2d(l_aLastWidth)))))
                        DisplayInfoSingleton__uset_ratio(this, jd((jf(jl2d(l_aLastWidth)) / jf(DisplayInfoSingleton__uget_scaleLargestTo(this)))))
                        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_LANDSCAPE(this)), DisplayInfoSingleton__uget_displayRatio(this))), this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        l_aLastWidth = jr_d2i((jd((jf(jl2d(l_aLastWidth)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                        l_aLastHeight = jr_d2i((jd((jf(jl2d(l_aLastHeight)) * jf(DisplayInfoSingleton__uget_displayRatio(this))))))
                        jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    Else
                        DisplayInfoSingleton__uset_ratio(this, 1065353216)
                        jm_scale_1__hD(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_ratio(this))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    EndIf
                EndIf
            EndIf
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(DisplayInfoSingleton__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(l_stringMaker, DisplayInfoSingleton__uget_UPDATE_FROM_ORIENTATION_CHANGE(this)), DisplayInfoSingleton__uget_LAST_WIDTH(this)), l_aLastWidth), DisplayInfoSingleton__uget_LAST_HEIGHT(this)), l_aLastHeight)), this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            DisplayInfoSingleton__uset_xOffset(this, (l_aFullWidth - l_aLastWidth))
            DisplayInfoSingleton__uset_yOffset(this, (l_aFullHeight - l_aLastHeight))
            DisplayInfoSingleton__uset_left(this, jm_getLeft_1__hI(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_xOffset(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            DisplayInfoSingleton__uset_top(this, jm_getTop_1__hI(DisplayInfoSingleton__uget_scalableListener(this), DisplayInfoSingleton__uget_yOffset(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_WIDTH(this), l_aFullWidth)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_HEIGHT(this), l_aFullHeight)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this), l_aLastWidth)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_WIDTH(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this)), 1)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this), l_aLastHeight)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_HEIGHT(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this)), 1)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setCustom_3__hIID(SWTJOGLProcessor__s_getInstance_0(), l_aLastWidth, l_aLastHeight, DisplayInfoSingleton__uget_ratio(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hS(this, jgetf_UPDATE(DisplayInfoSingleton__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toStringAppend_1__hO__xStringMaker(this, l_stringBuffer)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_toStringAppend_1__pO__xStringMaker%(this%, p_stringBuffer%)
    Local l_stringBuffer%, jt_0%, jt_1%
    l_stringBuffer = p_stringBuffer
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_DISPLAY_INFO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_FULL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_WIDTH(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_FULL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_full(this), DisplayInfoSingleton__uget_HEIGHT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_LAST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_LAST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_LAST_HALF(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_WIDTH(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DisplayInfoSingleton__uget_LAST_HALF(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(DisplayInfoSingleton__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_aget(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_HEIGHT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(DisplayInfoSingleton__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_stringBuffer
    If (jm_isPortrait_0(this) <> 0) Then
        jt_0 = DisplayInfoSingleton__uget_PORTRAIT(this)
    Else
        jt_0 = DisplayInfoSingleton__uget_LANDSCAPE(this)
    EndIf
    jm_append_1__hO(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getTop_0%(this%)
    Return DisplayInfoSingleton__uget_top(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLeft_0%(this%)
    Return DisplayInfoSingleton__uget_left(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLastWidth_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLastHeight_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLastHalfWidth_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_WIDTH(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getLastHalfHeight_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_HEIGHT(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getCustomLastWidth_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_WIDTH(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getCustomLastHeight_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_HEIGHT(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getRawLastWidth_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_WIDTH(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getRawLastHeight_0%(this%)
    Return jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_HEIGHT(this))
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setCustom_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_WIDTH(this), l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_CUSTOM_WIDTH(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_WIDTH(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_HEIGHT(this), l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DisplayInfoSingleton__uget_lastHalf(this), DisplayInfoSingleton__uget_CUSTOM_HEIGHT(this), (jishr(jr_aget(DisplayInfoSingleton__uget_last(this), DisplayInfoSingleton__uget_CUSTOM_HEIGHT(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setScalableListener_1__pO__xBaseScalable%(this%, p_scalableListener%)
    Local l_scalableListener%
    l_scalableListener = p_scalableListener
    DisplayInfoSingleton__uset_scalableListener(this, l_scalableListener)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getScalableListener_0%(this%)
    Return DisplayInfoSingleton__uget_scalableListener(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getRatio_0%(this%)
    Return DisplayInfoSingleton__uget_ratio(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getDisplayRatio_0%(this%)
    Return DisplayInfoSingleton__uget_displayRatio(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_setOffset_2__pII%(this%, p_left%, p_top%)
    Local l_left%, l_top%
    l_left = p_left
    l_top = p_top
    DisplayInfoSingleton__uset_left(this, l_left)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getxOffset_0%(this%)
    Return DisplayInfoSingleton__uget_xOffset(this)
    Return 0
    Return 0
End Function
Function DisplayInfoSingleton__m_getyOffset_0%(this%)
    Return DisplayInfoSingleton__uget_yOffset(this)
    Return 0
    Return 0
End Function
; jstr jls_015f28b9df1bdd36 "fire"
; jstr jls_052b4f0ffe6ac769 "Adjusting for Scaling in portrait display ratio: "
; jstr jls_14d17268ae1475d7 "setLastSize"
; jstr jls_1c7444be9626d149 "Portrait"
; jstr jls_3a41b18400da66fa "LastWidth: "
; jstr jls_44b9e9956fdb0b8b "Adjusting for Scaling in landscape display ratio: "
; jstr jls_76b8a0c10dc65011 "ORIENTATION"
; jstr jls_815dff01257e5ef1 "Landscape"
; jstr jls_98bd1c45684cf587 "last"
; jstr jls_9d2eca7edd38558b " LastHeight: "
; jstr jls_a0afe2080dbf9b36 "lastHalf"
; jstr jls_b5d9576cc8769f2c " FullWidth: "
; jstr jls_bc150b0ab4d6ff6f "reason: "
; jstr jls_cb84a149c5cc9b47 "Updating from Orientation Change "
; jstr jls_d53eb21f8fa24f64 " FullHeight: "
; jstr jls_daaf78b65b24212c "Display Info: "
; jstr jls_e9dc924f238fa6cc "full"

