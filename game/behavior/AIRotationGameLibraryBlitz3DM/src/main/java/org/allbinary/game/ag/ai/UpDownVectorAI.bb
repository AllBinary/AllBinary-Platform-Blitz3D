; jpackage org.allbinary.game.ag.ai
; jclass UpDownVectorAI extends BasicAI
; jfield UpDownVectorAI velocityInterface index
Global UpDownVectorAI__sinit% = 0
Function UpDownVectorAI__clinit%()
    If (UpDownVectorAI__sinit <> 0) Then
        Return 0
    EndIf
    UpDownVectorAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function UpDownVectorAI__initFields%(this%)
    UpDownVectorAI__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpDownVectorAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%, l_velocityInterfaceCompositeInterface%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpDownVectorAI__initFields(this)
    l_velocityInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpDownVectorAI__uset_velocityInterface(this, jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(jm_getVelocityYBasicDecimalP_0(UpDownVectorAI__uget_velocityInterface(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpDownVectorAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    UpDownVectorAI__clinit()
    this = jnew(jcid_UpDownVectorAI, jsize_UpDownVectorAI)
    UpDownVectorAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpDownVectorAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_y%, l_basicDecimal%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_y = (jm_getHeight_0(jm_getOwnerLayerInterface_0(this)) * 270)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UpDownVectorAI__uget_index(this) < 5) Then
        l_basicDecimal = jm_getVelocityYBasicDecimalP_0(UpDownVectorAI__uget_velocityInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setint_1__hI(l_basicDecimal, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addint_1__hI(l_basicDecimal, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        UpDownVectorAI__uset_index(this, (UpDownVectorAI__uget_index(this) + 1))
    ElseIf (UpDownVectorAI__uget_index(this) < 10) Then
        l_basicDecimal = jm_getVelocityYBasicDecimalP_0(UpDownVectorAI__uget_velocityInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setint_1__hI(l_basicDecimal, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_subtractint_1__hI(l_basicDecimal, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        UpDownVectorAI__uset_index(this, (UpDownVectorAI__uget_index(this) + 1))
    Else
        UpDownVectorAI__uset_index(this, 0)
        jm_processAI_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

