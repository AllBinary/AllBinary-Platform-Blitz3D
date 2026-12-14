; jpackage org.allbinary.game.input
; jclass GameInput extends Object
; jfield GameInput logUtil commonStrings gameKeyEventList removalGameKeyEventList isRemoveDuplicateKeyPresses
Global GameInput__sinit% = 0
Function GameInput__clinit%()
    If (GameInput__sinit <> 0) Then
        Return 0
    EndIf
    GameInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInput__initFields%(this%)
    GameInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInput__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__init_2%(this%, p_gameKeyEventList%, p_removalGameKeyEventList%)
    Local l_gameKeyEventList%, l_removalGameKeyEventList%
    l_gameKeyEventList = p_gameKeyEventList
    l_removalGameKeyEventList = p_removalGameKeyEventList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInput__initFields(this)
    GameInput__uset_gameKeyEventList(this, l_gameKeyEventList)
    GameInput__uset_removalGameKeyEventList(this, l_removalGameKeyEventList)
    GameInput__uset_isRemoveDuplicateKeyPresses(this, jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_REMOVE_DUPLICATE_KEY_PRESSES(InputFeatureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__new_2%(p_gameKeyEventList%, p_removalGameKeyEventList%)
    Local this%
    GameInput__clinit()
    this = jnew(jcid_GameInput, jsize_GameInput)
    GameInput__init_2(this, p_gameKeyEventList, p_removalGameKeyEventList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInput__m_add_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%, jt_0%
    l_gameKeyEvent = p_gameKeyEvent
    jt_0 = (GameInput__uget_isRemoveDuplicateKeyPresses(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_contains_1__hO__xGameKeyEvent(GameInput__uget_gameKeyEventList(this), l_gameKeyEvent) <> 0)
    EndIf
    If jt_0 Then
        Return 0
    EndIf
    If (l_gameKeyEvent <> 0) Then
        jm_add_1__hO__xGameKeyEvent(GameInput__uget_gameKeyEventList(this), l_gameKeyEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameInput__uget_logUtil(this), jr_str(jls_12690b6014b2fdb6), this, jgetf_ADD(GameInput__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__m_addForRemoval_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    jm_add_1__hO__xGameKeyEvent(GameInput__uget_removalGameKeyEventList(this), l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__m_isForRemoval_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return jm_contains_1__hO__xGameKeyEvent(GameInput__uget_removalGameKeyEventList(this), l_gameKeyEvent)
    Return 0
    Return 0
End Function
Function GameInput__m_clear_0%(this%)
    jm_clear_0(GameInput__uget_gameKeyEventList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__m_removeNonAIInputGameKeyEvents_0%(this%)
    Local l_list%, l_gameKeyEvent%, l_index%, jfirst_N69046%
    l_list = GameInput__uget_gameKeyEventList(this)
    l_gameKeyEvent = 0
    l_index = jm_size_0(l_list)
    jfirst_N69046 = 1
    Repeat
        jfirst_N69046 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_gameKeyEvent = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getSourceId_0(l_gameKeyEvent) <> 1) Then
            jm_removeAt_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__m_update_0%(this%)
    Local l_removeList%, l_list%, l_size%, l_index%, jfirst_N69389%, l_anyType%, l_index2%, jfirst_N69452%
    l_removeList = GameInput__uget_removalGameKeyEventList(this)
    l_list = GameInput__uget_gameKeyEventList(this)
    l_size = jm_size_0(l_removeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69389 = 1
    Repeat
        If (Not jfirst_N69389) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69389 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(jgetf_objectArray(l_removeList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = jm_size_0(l_list)
        jfirst_N69452 = 1
        Repeat
            jfirst_N69452 = 0
            l_index2 = l_index2 - 1
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            If (jr_aget(jgetf_objectArray(l_list), l_index2) = l_anyType) Then
                jm_removeAt_1__hI(l_list, l_index2)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_removeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInput__m_getRemovalGameKeyEventList_0%(this%)
    Return GameInput__uget_removalGameKeyEventList(this)
    Return 0
    Return 0
End Function
Function GameInput__m_getGameKeyEventList_0%(this%)
    Return GameInput__uget_gameKeyEventList(this)
    Return 0
    Return 0
End Function
; jstr jls_12690b6014b2fdb6 "Danger Passed Null GameKeyEvent"

