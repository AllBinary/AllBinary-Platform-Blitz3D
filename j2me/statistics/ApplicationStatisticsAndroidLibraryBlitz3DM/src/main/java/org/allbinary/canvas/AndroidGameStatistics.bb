; jpackage org.allbinary.canvas
; jclass AndroidGameStatistics extends BaseGameStatistics
; jfield AndroidGameStatistics view totalOnDraws ANDROID_STRING_ARRAY TOTAL_ONDRAWS ONDRAWS_RATE
Global AndroidGameStatistics__sinit% = 0
Function AndroidGameStatistics__clinit%()
    If (AndroidGameStatistics__sinit <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__sinit = 1
    BaseGameStatistics__clinit()
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__initFields%(this%)
    AndroidGameStatistics__uset_view(this, BaseViewWrapper__sget_NULL_VIEW_WRAPPER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__uset_ANDROID_STRING_ARRAY(this, jr_newArray(14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__uset_TOTAL_ONDRAWS(this, jr_str(jls_90a139a61ec96d1b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__uset_ONDRAWS_RATE(this, jr_str(jls_00d87efc0e8ce0e4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__init_0%(this%)
    Local l_stringUtil%, l_index%, jfirst_N66951%
    BaseGameStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66951 = 1
    Repeat
        If (Not jfirst_N66951) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66951 = 0
        If (Not (l_index < jr_alen(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this)))) Then
            Exit
        EndIf
        jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), l_index, jgetf_EMPTY_STRING(l_stringUtil))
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
Function AndroidGameStatistics__new_0%()
    Local this%
    AndroidGameStatistics__clinit()
    this = jnew(jcid_AndroidGameStatistics, jsize_AndroidGameStatistics)
    AndroidGameStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidGameStatistics__m_initView_1__pO%(this%, p_view%)
    Local l_view%
    l_view = p_view
    BaseGameStatistics__m_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__uset_view(this, ViewWrapper__new_1(l_view))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameStatistics__uset_totalOnDraws(this, 0)
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__m_process_0%(this%)
    jm_postInvalidate_0(AndroidGameStatistics__uget_view(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__m_nextOnDraw_0%(this%)
    AndroidGameStatistics__uset_totalOnDraws(this, (AndroidGameStatistics__uget_totalOnDraws(this) + 1))
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__m_toStringArray_0%(this%)
    Local l_stringArray%, l_index%, jfirst_N67467%, l_totalTime%
    l_stringArray = BaseGameStatistics__m_toStringArray_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67467 = 1
    Repeat
        If (Not jfirst_N67467) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67467 = 0
        If (Not (l_index < jr_alen(l_stringArray))) Then
            Exit
        EndIf
        jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), l_index, jr_aget(l_stringArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = jm_getElapsed_1__hL(jm_getTimeDelayHelper_0(this), jgetf_startTime(AndroidGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = (jldiv(l_totalTime, 10000))
    jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), 10, AndroidGameStatistics__uget_TOTAL_ONDRAWS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), 11, jr_strOfLong(AndroidGameStatistics__uget_totalOnDraws(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), 12, AndroidGameStatistics__uget_ONDRAWS_RATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this), 13, jr_strOfLong(jldiv(AndroidGameStatistics__uget_totalOnDraws(this), l_totalTime)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidGameStatistics__uget_ANDROID_STRING_ARRAY(this)
    Return 0
    Return 0
End Function
Function AndroidGameStatistics__m_toString_0%(this%)
    Local l_totalTime%, l_stringBuffer%, l_drawsOverTime%
    l_totalTime = jm_getElapsed_1__hL(jm_getTimeDelayHelper_0(this), jgetf_startTime(AndroidGameStatistics__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = (jldiv(l_totalTime, 1000))
    If (l_totalTime > 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, BaseGameStatistics__m_toStringAt_1__hL(this, l_totalTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (AndroidGameStatistics__uget_totalOnDraws(this) > 0) Then
            jm_append_1__hS(l_stringBuffer, AndroidGameStatistics__uget_TOTAL_ONDRAWS(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_strOfLong(AndroidGameStatistics__uget_totalOnDraws(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, AndroidGameStatistics__uget_ONDRAWS_RATE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_drawsOverTime = jr_strOfLong(jldiv(AndroidGameStatistics__uget_totalOnDraws(this), l_totalTime))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_drawsOverTime)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return AndroidGameStatistics__uget_NOT(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_00d87efc0e8ce0e4 " onDraws(/10) Sec: "
; jstr jls_90a139a61ec96d1b " Total onDraws: "

