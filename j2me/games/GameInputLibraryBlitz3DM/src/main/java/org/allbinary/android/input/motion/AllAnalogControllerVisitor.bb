; jpackage org.allbinary.android.input.motion
; jclass AllAnalogControllerVisitor extends AnalogControllerVisitor
Global AllAnalogControllerVisitor__sinit% = 0
Function AllAnalogControllerVisitor__clinit%()
    If (AllAnalogControllerVisitor__sinit <> 0) Then
        Return 0
    EndIf
    AllAnalogControllerVisitor__sinit = 1
    AnalogControllerVisitor__clinit()
    Return 0
    Return 0
End Function
Function AllAnalogControllerVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllAnalogControllerVisitor__init_0%(this%)
    AnalogControllerVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllAnalogControllerVisitor__initFields(this)
    Return 0
End Function
Function AllAnalogControllerVisitor__new_0%()
    Local this%
    AllAnalogControllerVisitor__clinit()
    this = jnew(jcid_AllAnalogControllerVisitor, jsize_AllAnalogControllerVisitor)
    AllAnalogControllerVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllAnalogControllerVisitor__m_process_2__pOO%(this%, p_allbinaryLayerManager%, p_analogLocationInputProcessor%)
    Local l_allbinaryLayerManager%, l_analogLocationInputProcessor%, l_analogLocationInputList%
    Local l_analogLocationInput%, l_index%, jfirst_N68345%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_analogLocationInputProcessor = p_analogLocationInputProcessor
    l_analogLocationInputList = jm_getList_0(AnalogLocationInputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_analogLocationInput = 0
    l_index = (jm_size_0(l_analogLocationInputList) - 1)
    jfirst_N68345 = 1
    Repeat
        If (Not jfirst_N68345) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68345 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_analogLocationInput = jm_get_1__hI(l_analogLocationInputList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_2__hOO__xAllBinaryLayerManager_AnalogLocationInput(l_analogLocationInputProcessor, l_allbinaryLayerManager, l_analogLocationInput)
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

