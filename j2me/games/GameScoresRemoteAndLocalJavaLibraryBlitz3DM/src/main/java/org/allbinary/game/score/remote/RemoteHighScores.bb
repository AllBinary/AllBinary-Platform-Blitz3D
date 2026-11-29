; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScores extends HighScores
; jfield RemoteHighScores logUtil enumerationUtil abeClientInformation softwareInformation ascending ASCENDING
Global RemoteHighScores__sinit% = 0
Global RemoteHighScores__sv_hashTable% = 0
Function RemoteHighScores__sget_hashTable%()
    RemoteHighScores__clinit()
    Return RemoteHighScores__sv_hashTable
    Return 0
End Function
Function RemoteHighScores__sset_hashTable%(v%)
    RemoteHighScores__clinit()
    RemoteHighScores__sv_hashTable = v
    Return v
    Return 0
End Function
Function RemoteHighScores__clinit%()
    If (RemoteHighScores__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScores__sinit = 1
    HighScores__clinit()
    RemoteHighScores__sv_hashTable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RemoteHighScores__initFields%(this%)
    RemoteHighScores__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScores__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScores__uset_ASCENDING(this, jr_str(jls_83ec681a20197326))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScores__init_7%(this%, p_abeClientInformation%, p_softwareInformation%, p_gameInfo%, p_heading%, p_columnTwoHeading%, p_ascending%, p_preload%)
    Local l_abeClientInformation%, l_softwareInformation%, l_gameInfo%, l_heading%, l_columnTwoHeading%
    Local l_ascending%, l_preload%
    l_abeClientInformation = p_abeClientInformation
    l_softwareInformation = p_softwareInformation
    l_gameInfo = p_gameInfo
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    l_ascending = p_ascending
    l_preload = p_preload
    HighScores__init_3(this, jm_toString_0(l_gameInfo), l_heading, l_columnTwoHeading)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScores__initFields(this)
    RemoteHighScores__uset_abeClientInformation(this, l_abeClientInformation)
    RemoteHighScores__uset_softwareInformation(this, l_softwareInformation)
    jm_setAscending_1__hO(this, l_ascending)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_preload <> 0) Then
        jm_process_3__hOOO(RemoteHighScoresProcessorFactory__s_getInstance_0(), this, RemoteHighScores__uget_abeClientInformation(this), l_gameInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScores__new_7%(p_abeClientInformation%, p_softwareInformation%, p_gameInfo%, p_heading%, p_columnTwoHeading%, p_ascending%, p_preload%)
    Local this%
    RemoteHighScores__clinit()
    this = jnew(jcid_RemoteHighScores, jsize_RemoteHighScores)
    RemoteHighScores__init_7(this, p_abeClientInformation, p_softwareInformation, p_gameInfo, p_heading, p_columnTwoHeading, p_ascending, p_preload)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScores__s_getInstance_6__pOOOSSO%(p_abeClientInformation%, p_softwareInformation%, p_gameInfo%, p_heading%, p_columnTwoHeading%, p_isAscending%)
    Local l_abeClientInformation%, l_softwareInformation%, l_gameInfo%, l_heading%, l_columnTwoHeading%
    Local l_isAscending%
    RemoteHighScores__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_softwareInformation = p_softwareInformation
    l_gameInfo = p_gameInfo
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    l_isAscending = p_isAscending
    Return RemoteHighScores__s_getInstancePreload_7__hOOOSSOZ(l_abeClientInformation, l_softwareInformation, l_gameInfo, l_heading, l_columnTwoHeading, l_isAscending, 1)
    Return 0
    Return 0
End Function
Function RemoteHighScores__s_getInstancePreload_7__pOOOSSOZ%(p_abeClientInformation%, p_softwareInformation%, p_gameInfo%, p_heading%, p_columnTwoHeading%, p_isAscending%, p_preload%)
    Local l_abeClientInformation%, l_softwareInformation%, l_gameInfo%, l_heading%, l_columnTwoHeading%
    Local l_isAscending%, l_preload%, l_logUtil%, l_highScores%, jt_0%, l_e%, l_commonStrings%
    RemoteHighScores__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_softwareInformation = p_softwareInformation
    l_gameInfo = p_gameInfo
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    l_isAscending = p_isAscending
    l_preload = p_preload
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_highScores = jm_get_1__hO(RemoteHighScores__sget_hashTable(), l_gameInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_highScores = 0) Then
            l_highScores = RemoteHighScores__new_7(l_abeClientInformation, l_softwareInformation, l_gameInfo, l_heading, l_columnTwoHeading, l_isAscending, l_preload)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hOO(RemoteHighScores__sget_hashTable(), l_gameInfo, l_highScores)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_highScores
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
        jm_put_4__hSUSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), RemoteErrorHighScoresSingletonFactory__s_getInstance_0(), jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return RemoteErrorHighScoresSingletonFactory__s_getInstance_0()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScores__m_addHighScore_1__pO%(this%, p_newHighScore%)
    Local l_newHighScore%
    l_newHighScore = p_newHighScore
    jm_process_3__hOOO(RemoteHighScoresSubmissionProcessorFactory__s_getInstance_0(), this, RemoteHighScores__uget_abeClientInformation(this), l_newHighScore)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScores__m_update_1__pO%(this%, p_hashtable%)
    Local l_hashtable%, l_vector%, l_size%, l_index%, jfirst_N72817%, l_highScoreVector%, l_displayName%
    Local l_score%, l_longScore%, l_highScore%, l_NEXT_ELEMENT%, l_commonStrings%, l_enumeration%
    Local l_nextElement%
    l_hashtable = p_hashtable
    jm_clear_0(jm_getList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_get_1__hO(l_hashtable, jgetf_HIGH_SCORES(RemoteHighScoresData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_vector <> 0) Then
        l_size = jm_size_0(l_vector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N72817 = 1
        Repeat
            If (Not jfirst_N72817) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72817 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_highScoreVector = jm_get_1__hI(l_vector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_displayName = jm_get_1__hI(l_highScoreVector, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_score = jm_get_1__hI(l_highScoreVector, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_longScore = Long__s_parseLong_1__hS(l_score)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_highScore = HighScore__new_4(($FFFFFFFF), l_displayName, 0, l_longScore)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(jm_getList_0(this), l_highScore)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_NEXT_ELEMENT = jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NEXT(CommonLabels__s_getInstance_0())), jr_str(jls_99625240054faaed)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_enumeration = jm_elements_0(l_hashtable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_nextElement = 0
        While (jm_hasMoreElements_1__hO(RemoteHighScores__uget_enumerationUtil(this), l_enumeration) <> 0)
            l_nextElement = jm_nextElement_1__hO(RemoteHighScores__uget_enumerationUtil(this), l_enumeration)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(RemoteHighScores__uget_logUtil(this), jr_concat(l_NEXT_ELEMENT, jr_strOf(l_nextElement)), this, jgetf_PROCESS(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScores__m_setAscending_1__pO%(this%, p_ascending%)
    Local l_ascending%
    l_ascending = p_ascending
    RemoteHighScores__uset_ascending(this, l_ascending)
    Return 0
    Return 0
End Function
Function RemoteHighScores__m_getAscending_0%(this%)
    Return RemoteHighScores__uget_ascending(this)
    Return 0
    Return 0
End Function
Function RemoteHighScores__m_getSoftwareInformation_0%(this%)
    Return RemoteHighScores__uget_softwareInformation(this)
    Return 0
    Return 0
End Function
; jstr jls_83ec681a20197326 "ASCENDING"
; jstr jls_99625240054faaed "Element: "

