; jpackage org.allbinary.game.score
; jclass BasicHighScoresFactory extends HighScoresBase
; jfield BasicHighScoresFactory logUtil abeClientInformation softwareInformation highScoresArray TOP SCORES PERSONAL_HIGH_SCORES WORLD_TOP_SCORES FETCH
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
    BasicHighScoresFactory__uset_highScoresArray(this, jr_newArray(2))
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
    BasicHighScoresFactory__uset_WORLD_TOP_SCORES(this, jr_str(jls_5a6f00391c60f456))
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
    BasicHighScoresFactory__uset_softwareInformation(this, l_softwareInformation)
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
    jm_putF_3__hSOS(BasicHighScoresFactory__uget_logUtil(this), jr_str(jls_55d699e9f9c41da4), this, BasicHighScoresFactory__uget_FETCH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fetchHighScoresPreload_3__hOOZ(this, l_gameInfo, l_highScoresResultsListener, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory__m_fetchHighScoresPreload_3__pOOZ%(this%, p_gameInfo%, p_highScoresResultsListener%, p_preload%)
    Local l_gameInfo%, l_highScoresResultsListener%, l_preload%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    l_preload = p_preload
    jm_runTask_1__hO(SecondaryThreadPool__s_getInstance_0(), BasicHighScoresFactory_1__new_4(this, l_gameInfo, l_preload, l_highScoresResultsListener))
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
; jclass BasicHighScoresFactory_1 extends ARunnable
; jfield BasicHighScoresFactory_1 jouter c_gameInfo c_preload c_highScoresResultsListener
; jouter BasicHighScoresFactory_1 BasicHighScoresFactory
Function BasicHighScoresFactory_1__clinit%()
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicHighScoresFactory_1__new_4%(p_jouter%, p_c_gameInfo%, p_c_preload%, p_c_highScoresResultsListener%)
    Local this%
    this = jnew(jcid_BasicHighScoresFactory_1, jsize_BasicHighScoresFactory_1)
    BasicHighScoresFactory_1__uset_jouter(this, p_jouter)
    BasicHighScoresFactory_1__uset_c_gameInfo(this, p_c_gameInfo)
    BasicHighScoresFactory_1__uset_c_preload(this, p_c_preload)
    BasicHighScoresFactory_1__uset_c_highScoresResultsListener(this, p_c_highScoresResultsListener)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresFactory_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicHighScoresFactory_1__m_run_0%(this%)
    Local l_logUtil%, l_gameType%, l_gameTypeFactory%, l_gameInfo2%, jt_0%, jt_1%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_putF_3__hSOS(l_logUtil, jgetf_START(BasicHighScoresFactory_1__uget_commonStrings(this)), this, BasicHighScoresFactory_1__uget_FETCH(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(BasicHighScoresFactory_1__uget_highScoresArray(this), 0, RecordStoreHighScores__s_getInstance_6__hOOSSSO(BasicHighScoresFactory_1__uget_abeClientInformation(this), BasicHighScoresFactory_1__uget_c_gameInfo(this), BasicHighScoresFactory_1__uget_TOP(this), BasicHighScoresFactory_1__uget_PERSONAL_HIGH_SCORES(this), BasicHighScoresFactory_1__uget_SCORES(this), ScoreComparator__new_1(1)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameType = jm_getGameType_0(BasicHighScoresFactory_1__uget_c_gameInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameTypeFactory = GameTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameInfo2 = BasicHighScoresFactory_1__uget_c_gameInfo(this)
        jt_0 = (l_gameType = jgetf_SINGLE_PLAYER(l_gameTypeFactory))
        If Not jt_0 Then
            jt_0 = (l_gameType = jgetf_BOT(l_gameTypeFactory))
        EndIf
        If jt_0 Then
            l_gameInfo2 = jgetf_SINGLE_PLAYER_SERVER(BasicHighScoresGameInfoFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_gameType = jgetf_MULTI_PLAYER(l_gameTypeFactory)) Then
            l_gameInfo2 = jgetf_MULTI_PLAYER_SERVER(BasicHighScoresGameInfoFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jr_aset(BasicHighScoresFactory_1__uget_highScoresArray(this), 1, RemoteHighScores__s_getInstancePreload_7__hOOOSSUZ(BasicHighScoresFactory_1__uget_abeClientInformation(this), BasicHighScoresFactory_1__uget_softwareInformation(this), l_gameInfo2, BasicHighScoresFactory_1__uget_WORLD_TOP_SCORES(this), BasicHighScoresFactory_1__uget_SCORES(this), jgetf_FALSE(BooleanFactory__s_getInstance_0()), BasicHighScoresFactory_1__uget_c_preload(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(l_logUtil, jgetf_END(BasicHighScoresFactory_1__uget_commonStrings(this)), this, BasicHighScoresFactory_1__uget_FETCH(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jsetf_highScoresArray(LastFetchHighScoresFactory__s_getInstance_0(), BasicHighScoresFactory_1__uget_highScoresArray(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setHighScoresArray_1__hA(BasicHighScoresFactory_1__uget_c_highScoresResultsListener(this), BasicHighScoresFactory_1__uget_highScoresArray(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(BasicHighScoresFactory_1__uget_commonStrings(this)), this, BasicHighScoresFactory_1__uget_FETCH(this), l_e)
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
; jstr jls_0a3ae9defa072608 "Personal Top Scores"
; jstr jls_487f989a9c8a942d "fetchHighScores"
; jstr jls_55d699e9f9c41da4 "Getting Remote/Local HighScores"
; jstr jls_5a6f00391c60f456 "World Top Scores"
; jstr jls_6660e1da424d138f "Scores"
; jstr jls_a4ffdcf0dc1f31b9 "Top"

