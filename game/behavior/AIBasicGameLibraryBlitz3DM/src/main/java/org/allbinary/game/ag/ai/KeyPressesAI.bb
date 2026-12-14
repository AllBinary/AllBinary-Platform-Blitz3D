; jpackage org.allbinary.game.ag.ai
; jclass KeyPressesAI extends BasicAI
; jfield KeyPressesAI on keys
Global KeyPressesAI__sinit% = 0
Function KeyPressesAI__clinit%()
    If (KeyPressesAI__sinit <> 0) Then
        Return 0
    EndIf
    KeyPressesAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function KeyPressesAI__initFields%(this%)
    KeyPressesAI__uset_on(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_objectArray%, l_size%, l_index%
    Local jfirst_N71192%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyPressesAI__initFields(this)
    KeyPressesAI__uset_keys(this, jr_newArray(jm_size_0(l_hashtable)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_objectArray)
    l_index = 0
    jfirst_N71192 = 1
    Repeat
        If (Not jfirst_N71192) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71192 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(KeyPressesAI__uget_keys(this), l_index, jm_get_1__hO__xAny(l_hashtable, jr_aget(l_objectArray, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    KeyPressesAI__clinit()
    this = jnew(jcid_KeyPressesAI, jsize_KeyPressesAI)
    KeyPressesAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyPressesAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_index%, jfirst_N71475%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (KeyPressesAI__uget_on(this) <> 0) Then
        l_index = 0
        jfirst_N71475 = 1
        Repeat
            If (Not jfirst_N71475) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71475 = 0
            If (Not (l_index < jr_alen(KeyPressesAI__uget_keys(this)))) Then
                Exit
            EndIf
            BasicAI__m_processKeyAI_1__hI(this, jm_intValue_0(jr_aget(KeyPressesAI__uget_keys(this), l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__m_toggle_0%(this%)
    If (jm_isOn_0(this) <> 0) Then
        jm_setOn_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setOn_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__m_disable_0%(this%)
    jm_setOn_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__m_enable_0%(this%)
    jm_setOn_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyPressesAI__m_setOn_1__pZ%(this%, p_on%)
    Local l_on%
    l_on = p_on
    KeyPressesAI__uset_on(this, l_on)
    Return 0
    Return 0
End Function
Function KeyPressesAI__m_isOn_0%(this%)
    Return KeyPressesAI__uget_on(this)
    Return 0
    Return 0
End Function

