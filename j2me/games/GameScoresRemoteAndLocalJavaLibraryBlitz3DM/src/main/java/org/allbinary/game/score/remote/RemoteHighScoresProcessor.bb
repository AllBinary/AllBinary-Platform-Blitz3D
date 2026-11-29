; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScoresProcessor extends Object implements RemoteHighScoresProcessorInterface
; jfield RemoteHighScoresProcessor logUtil commonStrings noCrypt
Global RemoteHighScoresProcessor__sinit% = 0
Function RemoteHighScoresProcessor__clinit%()
    If (RemoteHighScoresProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RemoteHighScoresProcessor__initFields%(this%)
    RemoteHighScoresProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresProcessor__uset_noCrypt(this, NoCrypt__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScoresProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function RemoteHighScoresProcessor__new_0%()
    Local this%
    RemoteHighScoresProcessor__clinit()
    this = jnew(jcid_RemoteHighScoresProcessor, jsize_RemoteHighScoresProcessor)
    RemoteHighScoresProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScoresProcessor__m_process_3__pOOO%(this%, p_remoteHighScores%, p_abeClientInformation%, p_gameInfo%)
    Local l_remoteHighScores%, l_abeClientInformation%, l_gameInfo%, l_gameInfoData%, l_hashtable%
    Local l_displayInfoSingleton%, l_resultHashtable%
    l_remoteHighScores = p_remoteHighScores
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    jm_putF_3__hSOS(RemoteHighScoresProcessor__uget_logUtil(this), jr_str(jls_3ac59d6ae8d97acb), this, jgetf_PROCESS(RemoteHighScoresProcessor__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameInfoData = GameInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_toHashtable_0(l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putAll_2__hUO(HashtableUtil__s_getInstance_0(), jm_toHashtable_0(l_gameInfo), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_SOFTWARE_INFORMATION(l_gameInfoData), jm_toString_0(jm_getSoftwareInformation_0(l_remoteHighScores)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_ASCENDING(l_remoteHighScores), jm_toString_0(jm_getAscending_0(l_remoteHighScores)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUS(l_hashtable, jgetf_ORIENTATION(l_displayInfoSingleton), jm_toStringb_1__hZ(BooleanFactory__s_getInstance_0(), jm_isPortrait_0(l_displayInfoSingleton)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jgetf_GAME_CONFIGURATION(RemoteHighScoresData__s_getInstance_0()), jm_toString_0(GameConfigurationCentral__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (XmlRpcAbeClient__sget_isOnline() <> 0) Then
        l_resultHashtable = jm_get_2__hOO(XmlRpcRemoteHighScoresClient__new_3(l_abeClientInformation, jr_str(jls_e38a747133e3af1f), jr_str(jls_56f22b730e21e31a)), l_hashtable, RemoteHighScoresProcessor__uget_noCrypt(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_1__hO(l_remoteHighScores, l_resultHashtable)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3ac59d6ae8d97acb "Begin Remote HighScores Retrieval"
; jstr jls_56f22b730e21e31a "HighScoresService.process"
; jstr jls_e38a747133e3af1f "highscoresservicessl.php"

