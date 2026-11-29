; jpackage org.allbinary.game.score
; jclass HighScore extends Object
; jfield HighScore id name gameInfo score scoreString
Global HighScore__sinit% = 0
Function HighScore__clinit%()
    If (HighScore__sinit <> 0) Then
        Return 0
    EndIf
    HighScore__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScore__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScore__init_4%(this%, p_id%, p_name%, p_gameInfo%, p_score%)
    Local l_id%, l_name%, l_gameInfo%, l_score%
    l_id = p_id
    l_name = p_name
    l_gameInfo = p_gameInfo
    l_score = p_score
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScore__initFields(this)
    HighScore__uset_id(this, l_id)
    HighScore__uset_name(this, l_name)
    HighScore__uset_gameInfo(this, l_gameInfo)
    HighScore__uset_score(this, l_score)
    HighScore__uset_scoreString(this, jr_strOfLong(HighScore__uget_score(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScore__new_4%(p_id%, p_name%, p_gameInfo%, p_score%)
    Local this%
    HighScore__clinit()
    this = jnew(jcid_HighScore, jsize_HighScore)
    HighScore__init_4(this, p_id, p_name, p_gameInfo, p_score)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScore__m_getId_0%(this%)
    Return HighScore__uget_id(this)
    Return 0
    Return 0
End Function
Function HighScore__m_getName_0%(this%)
    Return HighScore__uget_name(this)
    Return 0
    Return 0
End Function
Function HighScore__m_getScore_0%(this%)
    Return HighScore__uget_score(this)
    Return 0
    Return 0
End Function
Function HighScore__m_getAsBytes_0%(this%)
    Local l_byteArrayOutputStream%, l_outputStream%
    l_byteArrayOutputStream = ByteArrayOutputStream__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_outputStream = DataOutputStream__new_1(l_byteArrayOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_writeUTF_1__hS(l_outputStream, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_writeLong_1__hL(l_outputStream, jm_getScore_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toByteArray_0(l_byteArrayOutputStream)
    Return 0
    Return 0
End Function
Function HighScore__m_getGameInfo_0%(this%)
    Return HighScore__uget_gameInfo(this)
    Return 0
    Return 0
End Function
Function HighScore__m_getScoreString_0%(this%)
    Return HighScore__uget_scoreString(this)
    Return 0
    Return 0
End Function
Function HighScore__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    HighScore__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function HighScore__m_toString_0%(this%)
    Local l_commonSeps%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), HighScore__uget_name(this)), jgetf_COLON(l_commonSeps)), HighScore__uget_score(this)), jgetf_FORWARD_SLASH(l_commonSeps)), HighScore__uget_scoreString(this)))
    Return 0
    Return 0
End Function

