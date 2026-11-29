; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScoresSubmissionProcessor extends Object implements RemoteHighScoresSubmissionProcessorInterface
; jfield RemoteHighScoresSubmissionProcessor logUtil commonStrings noCrypt
Global RemoteHighScoresSubmissionProcessor__sinit% = 0
Function RemoteHighScoresSubmissionProcessor__clinit%()
    If (RemoteHighScoresSubmissionProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresSubmissionProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessor__initFields%(this%)
    RemoteHighScoresSubmissionProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresSubmissionProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresSubmissionProcessor__uset_noCrypt(this, NoCrypt__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresSubmissionProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessor__new_0%()
    Local this%
    RemoteHighScoresSubmissionProcessor__clinit()
    this = jnew(jcid_RemoteHighScoresSubmissionProcessor, jsize_RemoteHighScoresSubmissionProcessor)
    RemoteHighScoresSubmissionProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessor__m_process_3__pOOO%(this%, p_remoteHighScores%, p_abeClientInformation%, p_highScore%)
    Local l_remoteHighScores%, l_abeClientInformation%, l_highScore%, l_gameInfoData%, l_hashtable%
    Local l_displayInfoSingleton%, l_resultHashtable%, jt_0%, l_e%
    l_remoteHighScores = p_remoteHighScores
    l_abeClientInformation = p_abeClientInformation
    l_highScore = p_highScore
    Repeat
        jm_putF_3__hSOS(RemoteHighScoresSubmissionProcessor__uget_logUtil(this), jr_str(jls_164beabd92d4832b), this, jgetf_PROCESS(RemoteHighScoresSubmissionProcessor__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameInfoData = GameInfoData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashtable = jm_toHashtable_0(l_abeClientInformation)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putAll_2__hUO(HashtableUtil__s_getInstance_0(), jm_toHashtable_0(jm_getGameInfo_0(l_highScore)), l_hashtable)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_CUSTOMER_USER_NAME(RemoteHighScoresData__s_getInstance_0()), jr_str(jls_6adf97f83acf6453))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_DISPLAY_NAME(RemoteHighScoresData__s_getInstance_0()), jm_getName_0(l_highScore))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_SOFTWARE_INFORMATION(l_gameInfoData), jm_toString_0(jm_getSoftwareInformation_0(l_remoteHighScores)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_ASCENDING(l_remoteHighScores), jm_toString_0(jm_getAscending_0(l_remoteHighScores)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUS(l_hashtable, jgetf_ORIENTATION(l_displayInfoSingleton), jm_toStringb_1__hZ(BooleanFactory__s_getInstance_0(), jm_isPortrait_0(l_displayInfoSingleton)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_GAME_CONFIGURATION(RemoteHighScoresData__s_getInstance_0()), jm_toString_0(GameConfigurationCentral__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_SCORE(RemoteHighScoresData__s_getInstance_0()), jr_strOfLong(jm_getScore_0(l_highScore)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (XmlRpcAbeClient__sget_isOnline() <> 0) Then
            l_resultHashtable = jm_get_2__hOO(XmlRpcRemoteHighScoresClient__new_3(l_abeClientInformation, jr_str(jls_e13e4b423721ff46), jr_str(jls_6a8e77b917b917a3)), l_hashtable, RemoteHighScoresSubmissionProcessor__uget_noCrypt(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_update_1__hO(l_remoteHighScores, l_resultHashtable)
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
        jm_put_4__hSOSU(RemoteHighScoresSubmissionProcessor__uget_logUtil(this), jgetf_EXCEPTION(RemoteHighScoresSubmissionProcessor__uget_commonStrings(this)), this, jgetf_PROCESS(RemoteHighScoresSubmissionProcessor__uget_commonStrings(this)), l_e)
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
; jstr jls_164beabd92d4832b "Begin Remote HighScores Submission"
; jstr jls_6a8e77b917b917a3 "HighScoreSubmissionService.process"
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_e13e4b423721ff46 "highscoresubmissionservicessl.php"

