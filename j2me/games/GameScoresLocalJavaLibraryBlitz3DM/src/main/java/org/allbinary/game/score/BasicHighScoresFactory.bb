; jpackage org.allbinary.game.score
; jclass BasicHighScoresFactory extends HighScoresBase
; jfield BasicHighScoresFactory logUtil abeClientInformation highScoresArray TOP SCORES PERSONAL_HIGH_SCORES FETCH
Global BasicHighScoresFactory__sinit% = 0
Function BasicHighScoresFactory__clinit%()
    If (BasicHighScoresFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__sinit = 1
    HighScoresBase__clinit()
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__initFields%(this%)
    BasicHighScoresFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__uset_highScoresArray(this, jr_newArray(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__uset_TOP(this, jr_str(jls_a4ffdcf0dc1f31b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__uset_SCORES(this, jr_str(jls_6660e1da424d138f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__uset_PERSONAL_HIGH_SCORES(this, jr_str(jls_0a3ae9defa072608))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__uset_FETCH(this, jr_str(jls_487f989a9c8a942d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__init_2%(this%, p_abeClientInformation%, p_softwareInformation%)
    Local l_abeClientInformation%, l_softwareInformation%
    l_abeClientInformation = p_abeClientInformation
    l_softwareInformation = p_softwareInformation
    HighScoresBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory__initFields(this)
    BasicHighScoresFactory__uset_abeClientInformation(this, l_abeClientInformation)
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__new_2%(p_abeClientInformation%, p_softwareInformation%)
    Local this%
    BasicHighScoresFactory__clinit()
    this = jnew(jcid_BasicHighScoresFactory, jsize_BasicHighScoresFactory)
    BasicHighScoresFactory__init_2(this, p_abeClientInformation, p_softwareInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicHighScoresFactory__m_fetchHighScores_2__pOO%(this%, p_gameInfo%, p_highScoresResultsListener%)
    Local l_gameInfo%, l_highScoresResultsListener%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    jm_putF_3__hSOS(BasicHighScoresFactory__uget_logUtil(this), jr_str(jls_dc045e200ed0f236), this, BasicHighScoresFactory__uget_FETCH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fetchHighScoresPreload_3__hOOZ__xGameInfo_HighScoresResultsListener_boolean(this, l_gameInfo, l_highScoresResultsListener, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__m_fetchHighScoresPreload_3__pOOZ%(this%, p_gameInfo%, p_highScoresResultsListener%, p_preload%)
    Local l_gameInfo%, l_highScoresResultsListener%, l_preload%, jt_0%, l_e%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    l_preload = p_preload
    Repeat
        jr_aset(BasicHighScoresFactory__uget_highScoresArray(this), 0, RecordStoreHighScores__s_getInstance_6__hOOSSSO(BasicHighScoresFactory__uget_abeClientInformation(this), l_gameInfo, BasicHighScoresFactory__uget_TOP(this), BasicHighScoresFactory__uget_PERSONAL_HIGH_SCORES(this), BasicHighScoresFactory__uget_SCORES(this), ScoreComparator__new_1(1)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setHighScoresArray_1__hA(l_highScoresResultsListener, BasicHighScoresFactory__uget_highScoresArray(this))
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
        jm_put_4__hSOSU(BasicHighScoresFactory__uget_logUtil(this), jgetf_EXCEPTION(BasicHighScoresFactory__uget_commonStrings(this)), this, BasicHighScoresFactory__uget_FETCH(this), l_e)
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
Function BasicHighScoresFactory__m_createHighScoresHelper_0%(this%)
    Return HighScoresHelper2__new_0()
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__s_loaded_1__pI%(p_index2%)
    Local l_index2%
    BasicHighScoresFactory__clinit()
    l_index2 = p_index2
    If (l_index2 >= 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_0a3ae9defa072608 "Personal Top Scores"
; jstr jls_487f989a9c8a942d "fetchHighScores"
; jstr jls_6660e1da424d138f "Scores"
; jstr jls_a4ffdcf0dc1f31b9 "Top"
; jstr jls_dc045e200ed0f236 "Getting Local HighScores"

