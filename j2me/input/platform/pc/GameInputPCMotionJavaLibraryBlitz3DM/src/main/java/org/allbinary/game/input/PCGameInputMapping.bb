; jpackage org.allbinary.game.input
; jclass PCGameInputMapping extends PersistentInputMapping
Global PCGameInputMapping__sinit% = 0
Function PCGameInputMapping__clinit%()
    If (PCGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    PCGameInputMapping__sinit = 1
    PersistentInputMapping__clinit()
    Return 0
    Return 0
End Function
Function PCGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCGameInputMapping__init_0%(this%)
    PersistentInputMapping__init_1(this, jgetf_SAVED_INPUT_CONFIGURATION_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCGameInputMapping__initFields(this)
    Return 0
    Return 0
End Function
Function PCGameInputMapping__new_0%()
    Local this%
    PCGameInputMapping__clinit()
    this = jnew(jcid_PCGameInputMapping, jsize_PCGameInputMapping)
    PCGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCGameInputMapping__m_init_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, jt_0%
    l_abeClientInformation = p_abeClientInformation
    jm_putF_3__hSOS(PCGameInputMapping__uget_logUtil(this), jgetf_START(PCGameInputMapping__uget_commonStrings(this)), this, jgetf_INIT(PCGameInputMapping__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__s_getInstance_0()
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
Function PCGameInputMapping__m_isDelete_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = jgetf_DEL(PCKeyFactory__s_getInstance_0())) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCGameInputMapping__m_isSystemInput_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return 0
    Return 0
    Return 0
End Function

