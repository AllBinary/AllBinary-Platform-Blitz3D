; jpackage org.allbinary.canvas
; jclass BaseGameStatistics extends Object
; jfield BaseGameStatistics timeDelayHelper updateDelayHelper totalRefreshes totalFrames gameTickTimeDelayHelper DEFAULT_SCALE_FACTOR NOT EMPTY_STRING STRING_ARRAY SPACE_CHAR PLUS_CHAR X_CHAR CHAR_ARRAY primitiveLongSingleton
Global BaseGameStatistics__sinit% = 0
Function BaseGameStatistics__clinit%()
    If (BaseGameStatistics__sinit <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseGameStatistics__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%
    BaseGameStatistics__uset_timeDelayHelper(this, TimeDelayHelper__new_1(Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_updateDelayHelper(this, TimeDelayHelper__new_1(2000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_DEFAULT_SCALE_FACTOR(this, jgetf_DEFAULT_SCALE_FACTOR(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_NOT(this, jr_str(jls_d04a381f5fd37b85))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(10)
    jr_aput(jt_0, 0, jr_str(jls_bf4bc650ec30e3b7))
    jr_aput(jt_0, 1, BaseGameStatistics__uget_EMPTY_STRING(this))
    jr_aput(jt_0, 2, jr_str(jls_1fdc6bb12c8e2f0f))
    jr_aput(jt_0, 3, BaseGameStatistics__uget_EMPTY_STRING(this))
    jr_aput(jt_0, 4, jr_str(jls_6daf7fb012cbc29f))
    jr_aput(jt_0, 5, BaseGameStatistics__uget_EMPTY_STRING(this))
    jr_aput(jt_0, 6, jr_str(jls_38bd6f7968ca9072))
    jr_aput(jt_0, 7, BaseGameStatistics__uget_EMPTY_STRING(this))
    jr_aput(jt_0, 8, jr_str(jls_8d6a98316f6a6c12))
    jr_aput(jt_0, 9, BaseGameStatistics__uget_EMPTY_STRING(this))
    BaseGameStatistics__uset_STRING_ARRAY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_SPACE_CHAR(this, 32)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_PLUS_CHAR(this, 43)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_X_CHAR(this, 88)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_7 = this
    jt_6 = jr_newArray(4)
    jt_2 = jr_newArray(14)
    jr_aput(jt_2, 0, 70)
    jr_aput(jt_2, 1, 114)
    jr_aput(jt_2, 2, 97)
    jr_aput(jt_2, 3, 109)
    jr_aput(jt_2, 4, 101)
    jr_aput(jt_2, 5, 115)
    jr_aput(jt_2, 6, 47)
    jr_aput(jt_2, 7, 49)
    jr_aput(jt_2, 8, 48)
    jr_aput(jt_2, 9, 32)
    jr_aput(jt_2, 10, 83)
    jr_aput(jt_2, 11, 101)
    jr_aput(jt_2, 12, 99)
    jr_aput(jt_2, 13, 58)
    jr_aput(jt_6, 0, jt_2)
    jt_3 = jr_newArray(2)
    jr_aput(jt_3, 0, 88)
    jr_aput(jt_3, 1, 88)
    jr_aput(jt_6, 1, jt_3)
    jt_4 = jr_newArray(14)
    jr_aput(jt_4, 0, 80)
    jr_aput(jt_4, 1, 97)
    jr_aput(jt_4, 2, 105)
    jr_aput(jt_4, 3, 110)
    jr_aput(jt_4, 4, 116)
    jr_aput(jt_4, 5, 115)
    jr_aput(jt_4, 6, 47)
    jr_aput(jt_4, 7, 49)
    jr_aput(jt_4, 8, 48)
    jr_aput(jt_4, 9, 32)
    jr_aput(jt_4, 10, 83)
    jr_aput(jt_4, 11, 101)
    jr_aput(jt_4, 12, 99)
    jr_aput(jt_4, 13, 58)
    jr_aput(jt_6, 2, jt_4)
    jt_5 = jr_newArray(2)
    jr_aput(jt_5, 0, 88)
    jr_aput(jt_5, 1, 88)
    jr_aput(jt_6, 3, jt_5)
    BaseGameStatistics__uset_CHAR_ARRAY(jt_7, jt_6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_primitiveLongSingleton(this, PrimitiveLongSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameStatistics__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__initFields(this)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__new_0%()
    Local this%
    BaseGameStatistics__clinit()
    this = jnew(jcid_BaseGameStatistics, jsize_BaseGameStatistics)
    BaseGameStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseGameStatistics__m_init_0%(this%)
    jm_setStartTimeTNT_0(BaseGameStatistics__uget_timeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameStatistics__uset_totalRefreshes(this, 0)
    BaseGameStatistics__uset_totalFrames(this, 0)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_add_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_process_0%(this%)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_nextFrame_0%(this%)
    BaseGameStatistics__uset_totalFrames(this, (BaseGameStatistics__uget_totalFrames(this) + 1))
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_nextRefresh_0%(this%)
    BaseGameStatistics__uset_totalRefreshes(this, (BaseGameStatistics__uget_totalRefreshes(this) + 1))
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_getRefreshRate_0%(this%)
    Local l_elapsed%, l_time%
    l_elapsed = jm_getElapsed_1__hL(BaseGameStatistics__uget_timeDelayHelper(this), jgetf_startTime(BaseGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_elapsed > 1) Then
        l_time = jr_i16((jldiv(BaseGameStatistics__uget_totalRefreshes(this), (jlshr(l_elapsed, BaseGameStatistics__uget_DEFAULT_SCALE_FACTOR(this))))))
        Return l_time
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_getTimeDelayHelper_0%(this%)
    Return BaseGameStatistics__uget_timeDelayHelper(this)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_to2DCharArray_0%(this%)
    Local l_totalTime%, jt_0%, l_framesPerSec%, l_tens%, l_removeTens%, l_refreshesPerSec%
    l_totalTime = jm_getElapsed_1__hL(BaseGameStatistics__uget_timeDelayHelper(this), jgetf_startTime(BaseGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = (jlshr(l_totalTime, BaseGameStatistics__uget_DEFAULT_SCALE_FACTOR(this)))
    jt_0 = (l_totalTime > 0)
    If jt_0 Then
        jt_0 = (jm_isTime_1__hL(BaseGameStatistics__uget_updateDelayHelper(this), jgetf_startTime(BaseGameStatistics__uget_gameTickTimeDelayHelper(this))) <> 0)
    EndIf
    If jt_0 Then
        l_framesPerSec = (jldiv(BaseGameStatistics__uget_totalFrames(this), l_totalTime))
        If (l_framesPerSec < 10) Then
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 0, BaseGameStatistics__uget_SPACE_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 1, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), l_framesPerSec))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_framesPerSec < 100) Then
            l_tens = jidiv(l_framesPerSec, 10)
            l_removeTens = (l_tens * 10)
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 0, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), l_tens))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 1, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), (l_framesPerSec - l_removeTens)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 0, BaseGameStatistics__uget_PLUS_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 1), 1, BaseGameStatistics__uget_PLUS_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_refreshesPerSec = (jldiv(BaseGameStatistics__uget_totalRefreshes(this), l_totalTime))
        If (l_refreshesPerSec < 10) Then
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 0, BaseGameStatistics__uget_X_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 1, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), l_refreshesPerSec))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_refreshesPerSec < 100) Then
            l_tens = jidiv(l_refreshesPerSec, 10)
            l_removeTens = (l_tens * 10)
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 0, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), jidiv(l_refreshesPerSec, 10)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 1, jr_aget(jgetf_NUMBER_CHAR_ARRAY(BaseGameStatistics__uget_primitiveLongSingleton(this)), (l_refreshesPerSec - l_removeTens)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 0, BaseGameStatistics__uget_PLUS_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jr_aset(jr_aget(BaseGameStatistics__uget_CHAR_ARRAY(this), 3), 1, BaseGameStatistics__uget_PLUS_CHAR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return BaseGameStatistics__uget_CHAR_ARRAY(this)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_toStringArray_0%(this%)
    Local l_totalTime%, l_string%
    l_totalTime = jm_getElapsed_1__hL(BaseGameStatistics__uget_timeDelayHelper(this), jgetf_startTime(BaseGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = (jldiv(l_totalTime, 10000))
    If (l_totalTime > 0) Then
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 1, jr_strOfLong(l_totalTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 3, jr_strOfLong(BaseGameStatistics__uget_totalFrames(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 5, jr_strOfLong(jldiv(BaseGameStatistics__uget_totalFrames(this), l_totalTime)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 7, jr_strOfLong(BaseGameStatistics__uget_totalRefreshes(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 9, jr_strOfLong(jldiv(BaseGameStatistics__uget_totalRefreshes(this), l_totalTime)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_string = BaseGameStatistics__uget_EMPTY_STRING(this)
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 1, l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 3, l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 5, l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 7, l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BaseGameStatistics__uget_STRING_ARRAY(this), 9, l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BaseGameStatistics__uget_STRING_ARRAY(this)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_toStringAt_1__pL%(this%, p_totalTime%)
    Local l_totalTime%, l_stringBuffer%
    l_totalTime = p_totalTime
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_aget(BaseGameStatistics__uget_STRING_ARRAY(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, l_totalTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_aget(BaseGameStatistics__uget_STRING_ARRAY(this), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, BaseGameStatistics__uget_totalFrames(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_aget(BaseGameStatistics__uget_STRING_ARRAY(this), 4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, jldiv(BaseGameStatistics__uget_totalFrames(this), l_totalTime))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (BaseGameStatistics__uget_totalRefreshes(this) > 0) Then
        jm_append_1__hS(l_stringBuffer, jr_aget(BaseGameStatistics__uget_STRING_ARRAY(this), 6))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendlong_1__hL(l_stringBuffer, BaseGameStatistics__uget_totalRefreshes(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_aget(BaseGameStatistics__uget_STRING_ARRAY(this), 8))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendlong_1__hL(l_stringBuffer, jldiv(BaseGameStatistics__uget_totalRefreshes(this), l_totalTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function BaseGameStatistics__m_toString_0%(this%)
    Local l_totalTime%
    l_totalTime = jm_getElapsed_1__hL(BaseGameStatistics__uget_timeDelayHelper(this), jgetf_startTime(BaseGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = (jldiv(l_totalTime, 1000))
    If (l_totalTime > 0) Then
        Return jm_toStringAt_1__hL(this, l_totalTime)
    Else
        Return BaseGameStatistics__uget_NOT(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1fdc6bb12c8e2f0f " Total Frames: "
; jstr jls_38bd6f7968ca9072 " Total Paints: "
; jstr jls_6daf7fb012cbc29f " Frames/10 Sec: "
; jstr jls_8d6a98316f6a6c12 " Paints/10 Sec: "
; jstr jls_bf4bc650ec30e3b7 " Total Time: "
; jstr jls_d04a381f5fd37b85 "Not enough Time to Calculate"

