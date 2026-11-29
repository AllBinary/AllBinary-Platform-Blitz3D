; jpackage org.allbinary.android.activity
; jclass MidletActivityBase extends Activity implements GameFeatureListenerInterface GameInitializedListenerInterface SimpleProgressActivityInterface KeyInputViewCompositeInterface GenericMotionEventVerifyInterface
Global MidletActivityBase__sinit% = 0
Function MidletActivityBase__clinit%()
    If (MidletActivityBase__sinit <> 0) Then
        Return 0
    EndIf
    MidletActivityBase__sinit = 1
    Activity__clinit()
    Return 0
    Return 0
End Function
Function MidletActivityBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function MidletActivityBase__init_0%(this%)
    Activity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MidletActivityBase__initFields(this)
    Return 0
End Function
Function MidletActivityBase__new_0%()
    Local this%
    MidletActivityBase__clinit()
    this = jnew(jcid_MidletActivityBase, jsize_MidletActivityBase)
    MidletActivityBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MidletActivityBase__m_onGameFeatureChange_1__pO%(this%, p_gameFeatureEvent%)
    Local l_gameFeatureEvent%
    l_gameFeatureEvent = p_gameFeatureEvent
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onGameInitialized_1__pO%(this%, p_gameInitializedEvent%)
    Local l_gameInitializedEvent%
    l_gameInitializedEvent = p_gameInitializedEvent
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onSetProgress_2__pIS%(this%, p_value%, p_text%)
    Local l_value%, l_text%
    l_value = p_value
    l_text = p_text
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onDismissProgress_1__pA%(this%, p_animationSequence%)
    Local l_animationSequence%
    l_animationSequence = p_animationSequence
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onShowProgress_2__pZA%(this%, p_indeterminate%, p_animationSequence%)
    Local l_indeterminate%, l_animationSequence%
    l_indeterminate = p_indeterminate
    l_animationSequence = p_animationSequence
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_getRootView_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_getView_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_setKeyInputView_1__pO%(this%, p_keyInputView%)
    Local l_keyInputView%
    l_keyInputView = p_keyInputView
    Return 0
    Return 0
End Function
Function MidletActivityBase__m_onGenericMotionEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

