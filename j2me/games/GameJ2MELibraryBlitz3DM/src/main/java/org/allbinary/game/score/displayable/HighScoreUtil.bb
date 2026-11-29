; jpackage org.allbinary.game.score.displayable
; jclass HighScoreUtil extends Object implements HighScoresResultsListener
; jfield HighScoreUtil logUtil commonStrings highScoresFactoryInterface highScoresArray highScore abeClientInformation gameInfo highScoresHelper firstTime
Global HighScoreUtil__sinit% = 0
Global HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND% = 0
Function HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND%()
    HighScoreUtil__clinit()
    Return HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND
    Return 0
End Function
Function HighScoreUtil__sset_SUBMIT_TEXTBOX_COMMAND%(v%)
    HighScoreUtil__clinit()
    HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND = v
    Return v
    Return 0
End Function
Function HighScoreUtil__clinit%()
    If (HighScoreUtil__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreUtil__sinit = 1
    Object__clinit()
    HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND = Command__new_4(jr_str(jls_a4d3b161ce1309df), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1)
    Return 0
    Return 0
End Function
Function HighScoreUtil__initFields%(this%)
    HighScoreUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreUtil__uset_firstTime(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreUtil__init_7%(this%, p_highScoresFactoryInterface%, p_highScoresHelper%, p_abeClientInformation%, p_gameInfo%, p_cmdListener%, p_name%, p_highScore%)
    Local l_highScoresFactoryInterface%, l_highScoresHelper%, l_abeClientInformation%, l_gameInfo%
    Local l_cmdListener%, l_name%, l_highScore%
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_highScoresHelper = p_highScoresHelper
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_cmdListener = p_cmdListener
    l_name = p_name
    l_highScore = p_highScore
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreUtil__initFields(this)
    HighScoreUtil__uset_highScoresFactoryInterface(this, l_highScoresFactoryInterface)
    HighScoreUtil__uset_highScoresHelper(this, l_highScoresHelper)
    HighScoreUtil__uset_highScoresArray(this, jm_getHighScoresArray_0(HighScoreUtil__uget_highScoresHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreUtil__uset_highScore(this, l_highScore)
    HighScoreUtil__uset_abeClientInformation(this, l_abeClientInformation)
    HighScoreUtil__uset_gameInfo(this, l_gameInfo)
    Return 0
    Return 0
End Function
Function HighScoreUtil__new_7%(p_highScoresFactoryInterface%, p_highScoresHelper%, p_abeClientInformation%, p_gameInfo%, p_cmdListener%, p_name%, p_highScore%)
    Local this%
    HighScoreUtil__clinit()
    this = jnew(jcid_HighScoreUtil, jsize_HighScoreUtil)
    HighScoreUtil__init_7(this, p_highScoresFactoryInterface, p_highScoresHelper, p_abeClientInformation, p_gameInfo, p_cmdListener, p_name, p_highScore)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreUtil__m_setHighScoresArray_1__pA%(this%, p_highScoresArray%)
    Local l_highScoresArray%
    l_highScoresArray = p_highScoresArray
    HighScoreUtil__uset_highScoresArray(this, l_highScoresArray)
    HighScoreUtil__uset_firstTime(this, 0)
    jm_saveHighScore_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreUtil__m_update_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_save_3__hOOS(HighScoreNamePersistanceSingleton__s_getInstance_0(), HighScoreUtil__uget_abeClientInformation(this), HighScoreUtil__uget_gameInfo(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(HighScoreUtil__uget_highScore(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreUtil__m_saveHighScore_0%(this%)
    Local l_size%, l_highScores%, l_highScoresAsString%, l_index%, jfirst_N80081%
    jm_putF_3__hSOS(HighScoreUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START(HighScoreUtil__uget_commonStrings(this))), jm_toString_1__hO(StringUtil__s_getInstance_0(), HighScoreUtil__uget_highScore(this)))), this, jr_str(jls_8190d211cf39cdd4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(HighScoreUtil__uget_highScoresArray(this))
    If ((HighScoreUtil__uget_firstTime(this) <> 0) And (l_size = 0)) Then
        jm_putF_3__hSOS(HighScoreUtil__uget_logUtil(this), jr_str(jls_4b5a832a5d9d1fcd), this, jr_str(jls_8190d211cf39cdd4))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fetchHighScores_2__hOO(HighScoreUtil__uget_highScoresFactoryInterface(this), HighScoreUtil__uget_gameInfo(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    l_highScores = 0
    l_highScoresAsString = 0
    l_index = 0
    jfirst_N80081 = 1
    Repeat
        If (Not jfirst_N80081) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80081 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_highScores = jr_aget(HighScoreUtil__uget_highScoresArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addHighScore_1__hO(l_highScores, HighScoreUtil__uget_highScore(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_highScoresAsString = jm_toString_0(l_highScores)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(HighScoreUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_04c9264ff9f3f821)), l_highScoresAsString)), this, jr_str(jls_8190d211cf39cdd4))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHighScoresArray_1__hA(HighScoreUtil__uget_highScoresHelper(this), HighScoreUtil__uget_highScoresArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreUtil__m_submit_1__pO%(this%, p_myCanvas%)
    Local l_myCanvas%, l_commandListener%
    l_myCanvas = p_myCanvas
    l_commandListener = jm_getCustomCommandListener_0(l_myCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_commandAction_2__hOO(l_commandListener, HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND(), l_myCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_04c9264ff9f3f821 "Added/Adding Score: "
; jstr jls_4b5a832a5d9d1fcd "Games canvas did not give us any HighScores"
; jstr jls_8190d211cf39cdd4 "saveHighScore"
; jstr jls_a4d3b161ce1309df "Submit"

