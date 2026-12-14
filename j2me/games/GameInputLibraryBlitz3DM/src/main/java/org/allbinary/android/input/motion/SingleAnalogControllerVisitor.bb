; jpackage org.allbinary.android.input.motion
; jclass SingleAnalogControllerVisitor extends AnalogControllerVisitor
; jfield SingleAnalogControllerVisitor playerInputId
Global SingleAnalogControllerVisitor__sinit% = 0
Function SingleAnalogControllerVisitor__clinit%()
    If (SingleAnalogControllerVisitor__sinit <> 0) Then
        Return 0
    EndIf
    SingleAnalogControllerVisitor__sinit = 1
    AnalogControllerVisitor__clinit()
    Return 0
    Return 0
End Function
Function SingleAnalogControllerVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SingleAnalogControllerVisitor__init_1%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    AnalogControllerVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SingleAnalogControllerVisitor__initFields(this)
    SingleAnalogControllerVisitor__uset_playerInputId(this, l_playerInputId)
    Return 0
    Return 0
End Function
Function SingleAnalogControllerVisitor__new_1%(p_playerInputId%)
    Local this%
    SingleAnalogControllerVisitor__clinit()
    this = jnew(jcid_SingleAnalogControllerVisitor, jsize_SingleAnalogControllerVisitor)
    SingleAnalogControllerVisitor__init_1(this, p_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SingleAnalogControllerVisitor__m_process_2__pOO%(this%, p_allbinaryLayerManager%, p_analogLocationInputProcessor%)
    Local l_allbinaryLayerManager%, l_analogLocationInputProcessor%, l_analogLocationInput%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_analogLocationInputProcessor = p_analogLocationInputProcessor
    l_analogLocationInput = jm_getInstanceForPlayer_1__hI(AnalogLocationInputFactory__s_getInstance_0(), SingleAnalogControllerVisitor__uget_playerInputId(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_2__hOO__xAllBinaryLayerManager_AnalogLocationInput(l_analogLocationInputProcessor, l_allbinaryLayerManager, l_analogLocationInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

