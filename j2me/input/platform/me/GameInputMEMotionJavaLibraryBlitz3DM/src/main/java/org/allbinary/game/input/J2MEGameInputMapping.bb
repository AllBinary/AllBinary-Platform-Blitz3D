; jpackage org.allbinary.game.input
; jclass J2MEGameInputMapping extends PersistentInputMapping
Global J2MEGameInputMapping__sinit% = 0
Function J2MEGameInputMapping__clinit%()
    If (J2MEGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    J2MEGameInputMapping__sinit = 1
    PersistentInputMapping__clinit()
    Return 0
    Return 0
End Function
Function J2MEGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function J2MEGameInputMapping__init_0%(this%)
    PersistentInputMapping__init_1(this, jgetf_SAVED_INPUT_CONFIGURATION_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    J2MEGameInputMapping__initFields(this)
    Return 0
    Return 0
End Function
Function J2MEGameInputMapping__new_0%()
    Local this%
    J2MEGameInputMapping__clinit()
    this = jnew(jcid_J2MEGameInputMapping, jsize_J2MEGameInputMapping)
    J2MEGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function J2MEGameInputMapping__m_init_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, jt_0%
    l_abeClientInformation = p_abeClientInformation
    jm_putF_3__hSOS(J2MEGameInputMapping__uget_logUtil(this), jgetf_START(J2MEGameInputMapping__uget_commonStrings(this)), this, jgetf_INIT(J2MEGameInputMapping__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(J2MEKeyFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistentInputMapping__m_init_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getTotalMapped_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_isDefaultNew_0(this) <> 0)
    EndIf
    If jt_0 Then
        jm_addMapping_1__hU(jm_getInputMapping_0(this), jm_getDefault_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function J2MEGameInputMapping__m_isDelete_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = jgetf_GAME_D(GameKeyFactory__s_getInstance_0())) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function J2MEGameInputMapping__m_isSystemInput_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return 0
    Return 0
    Return 0
End Function

