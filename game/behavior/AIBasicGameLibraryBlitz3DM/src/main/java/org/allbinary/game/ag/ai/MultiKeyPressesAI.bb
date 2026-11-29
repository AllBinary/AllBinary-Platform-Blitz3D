; jpackage org.allbinary.game.ag.ai
; jclass MultiKeyPressesAI extends KeyPressesAI
; jfield MultiKeyPressesAI toggleTimeHelper gameTickTimeDelayHelper
Global MultiKeyPressesAI__sinit% = 0
Function MultiKeyPressesAI__clinit%()
    If (MultiKeyPressesAI__sinit <> 0) Then
        Return 0
    EndIf
    MultiKeyPressesAI__sinit = 1
    KeyPressesAI__clinit()
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__initFields%(this%)
    MultiKeyPressesAI__uset_toggleTimeHelper(this, TimeDelayHelper__new_1(600))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiKeyPressesAI__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    KeyPressesAI__init_3(this, l_hashtable, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiKeyPressesAI__initFields(this)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    MultiKeyPressesAI__clinit()
    this = jnew(jcid_MultiKeyPressesAI, jsize_MultiKeyPressesAI)
    MultiKeyPressesAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiKeyPressesAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__m_update_0%(this%)
    Local l_gameInput%, l_keys%, l_size%, l_index%, jfirst_N71785%, l_key%, jfirst_N71564%
    l_gameInput = jm_getGameInput_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keys = MultiKeyPressesAI__uget_keys(this)
    l_size = jr_alen(l_keys)
    If (jm_isOn_0(this) <> 0) Then
        l_index = 0
        jfirst_N71785 = 1
        Repeat
            If (Not jfirst_N71785) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71785 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jm_intValue_0(jr_aget(l_keys, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_key <> ($FFFFFFFF)) Then
                jm_add_1__hU(l_gameInput, jm_getInstanceForKey_2__hOI(MultiKeyPressesAI__uget_gameKeyEventFactory(this), this, l_key))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_index = 0
        jfirst_N71564 = 1
        Repeat
            If (Not jfirst_N71564) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71564 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jm_intValue_0(jr_aget(l_keys, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_key <> ($FFFFFFFF)) Then
                jm_addForRemoval_1__hU(l_gameInput, jm_getInstanceForKey_2__hOI(MultiKeyPressesAI__uget_gameKeyEventFactory(this), this, l_key))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__m_toggle_0%(this%)
    If (jm_isTime_1__hL(MultiKeyPressesAI__uget_toggleTimeHelper(this), jgetf_startTime(MultiKeyPressesAI__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        KeyPressesAI__m_toggle_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__m_disable_0%(this%)
    If (jm_isTime_1__hL(MultiKeyPressesAI__uget_toggleTimeHelper(this), jgetf_startTime(MultiKeyPressesAI__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        KeyPressesAI__m_disable_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MultiKeyPressesAI__m_enable_0%(this%)
    If (jm_isTime_1__hL(MultiKeyPressesAI__uget_toggleTimeHelper(this), jgetf_startTime(MultiKeyPressesAI__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        KeyPressesAI__m_enable_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

