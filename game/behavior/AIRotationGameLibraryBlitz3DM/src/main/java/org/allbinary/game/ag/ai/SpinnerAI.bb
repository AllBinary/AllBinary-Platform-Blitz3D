; jpackage org.allbinary.game.ag.ai
; jclass SpinnerAI extends BasicAI
; jfield SpinnerAI isEven direction
Global SpinnerAI__sinit% = 0
Function SpinnerAI__clinit%()
    If (SpinnerAI__sinit <> 0) Then
        Return 0
    EndIf
    SpinnerAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function SpinnerAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpinnerAI__init_3%(this%, p_direction%, p_ownerLayerInterface%, p_gameInput%)
    Local l_direction%, l_ownerLayerInterface%, l_gameInput%
    l_direction = p_direction
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpinnerAI__initFields(this)
    SpinnerAI__uset_direction(this, l_direction)
    Return 0
    Return 0
End Function
Function SpinnerAI__new_3%(p_direction%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    SpinnerAI__clinit()
    this = jnew(jcid_SpinnerAI, jsize_SpinnerAI)
    SpinnerAI__init_3(this, p_direction, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpinnerAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (SpinnerAI__uget_isEven(this) <> 0) Then
        BasicAI__m_processKeyAI_1__hI(this, jr_aget(SpinnerAI__uget_direction(this), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
        SpinnerAI__uset_isEven(this, 0)
    Else
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
        If (jexc <> 0) Then
            Return 0
        EndIf
        SpinnerAI__uset_isEven(this, 1)
    EndIf
    Return 0
    Return 0
End Function

