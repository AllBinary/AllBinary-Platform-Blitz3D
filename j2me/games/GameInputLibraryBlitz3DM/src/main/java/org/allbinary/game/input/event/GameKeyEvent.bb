; jpackage org.allbinary.game.input.event
; jclass GameKeyEvent extends AllBinaryEventObject
; jfield GameKeyEvent sourceId repeated key gameActionKey originalKey
Global GameKeyEvent__sinit% = 0
Global GameKeyEvent__sv_NONE% = 0
Function GameKeyEvent__sget_NONE%()
    GameKeyEvent__clinit()
    Return GameKeyEvent__sv_NONE
    Return 0
End Function
Function GameKeyEvent__sset_NONE%(v%)
    GameKeyEvent__clinit()
    GameKeyEvent__sv_NONE = v
    Return v
    Return 0
End Function
Function GameKeyEvent__clinit%()
    If (GameKeyEvent__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyEvent__sinit = 1
    AllBinaryEventObject__clinit()
    GameKeyEvent__sv_NONE = GameKeyEvent__new_6(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), 0)
    Return 0
    Return 0
End Function
Function GameKeyEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameKeyEvent__s_createEvent_3__pOII%(p_anyType%, p_sourceId%, p_key%)
    Local l_anyType%, l_sourceId%, l_key%
    GameKeyEvent__clinit()
    l_anyType = p_anyType
    l_sourceId = p_sourceId
    l_key = p_key
    Return GameKeyEvent__new_6(l_anyType, l_sourceId, 0, 0, l_key, 0)
    Return 0
    Return 0
End Function
Function GameKeyEvent__init_6%(this%, p_anyType%, p_sourceId%, p_originalKey%, p_gameActionKey%, p_key%, p_repeated%)
    Local l_anyType%, l_sourceId%, l_originalKey%, l_gameActionKey%, l_key%, l_repeated%
    l_anyType = p_anyType
    l_sourceId = p_sourceId
    l_originalKey = p_originalKey
    l_gameActionKey = p_gameActionKey
    l_key = p_key
    l_repeated = p_repeated
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEvent__initFields(this)
    GameKeyEvent__uset_sourceId(this, l_sourceId)
    jm_setOriginalKey_1__hI(this, l_originalKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEvent__uset_key(this, l_key)
    jm_setGameActionKey_1__hI(this, l_gameActionKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRepeatEvents_1__hZ(this, l_repeated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEvent__new_6%(p_anyType%, p_sourceId%, p_originalKey%, p_gameActionKey%, p_key%, p_repeated%)
    Local this%
    GameKeyEvent__clinit()
    this = jnew(jcid_GameKeyEvent, jsize_GameKeyEvent)
    GameKeyEvent__init_6(this, p_anyType, p_sourceId, p_originalKey, p_gameActionKey, p_key, p_repeated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyEvent__m_init_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_setSource_1__hO__xAny(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_setRepeatEvents_1__pZ%(this%, p_repeated%)
    Local l_repeated%
    l_repeated = p_repeated
    GameKeyEvent__uset_repeated(this, l_repeated)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_hasRepeatEvents_0%(this%)
    Return GameKeyEvent__uget_repeated(this)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_getKey_0%(this%)
    Return GameKeyEvent__uget_key(this)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ebb11ab4117029d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getKey_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_getOriginalKey_0%(this%)
    Return GameKeyEvent__uget_originalKey(this)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_setOriginalKey_1__pI%(this%, p_originalKey%)
    Local l_originalKey%
    l_originalKey = p_originalKey
    GameKeyEvent__uset_originalKey(this, l_originalKey)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_getGameActionKey_0%(this%)
    Return GameKeyEvent__uget_gameActionKey(this)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_setGameActionKey_1__pI%(this%, p_gameActionKey%)
    Local l_gameActionKey%
    l_gameActionKey = p_gameActionKey
    GameKeyEvent__uset_gameActionKey(this, l_gameActionKey)
    Return 0
    Return 0
End Function
Function GameKeyEvent__m_getSourceId_0%(this%)
    Return GameKeyEvent__uget_sourceId(this)
    Return 0
    Return 0
End Function
; jstr jls_ebb11ab4117029d8 "~000AKey: "

