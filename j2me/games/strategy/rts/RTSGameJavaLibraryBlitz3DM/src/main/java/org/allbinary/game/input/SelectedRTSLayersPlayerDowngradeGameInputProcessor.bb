; jpackage org.allbinary.game.input
; jclass SelectedRTSLayersPlayerDowngradeGameInputProcessor extends SelectedRTSLayersPlayerGameInputProcessor
Global SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit% = 0
Function SelectedRTSLayersPlayerDowngradeGameInputProcessor__clinit%()
    If (SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit = 1
    SelectedRTSLayersPlayerGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerDowngradeGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerDowngradeGameInputProcessor__init_1%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    SelectedRTSLayersPlayerGameInputProcessor__init_1(this, l_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerDowngradeGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerDowngradeGameInputProcessor__new_1%(p_selectedRTSLayersPlayerGameInput%)
    Local this%
    SelectedRTSLayersPlayerDowngradeGameInputProcessor__clinit()
    this = jnew(jcid_SelectedRTSLayersPlayerDowngradeGameInputProcessor, jsize_SelectedRTSLayersPlayerDowngradeGameInputProcessor)
    SelectedRTSLayersPlayerDowngradeGameInputProcessor__init_1(this, p_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectedRTSLayersPlayerDowngradeGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_downgrade_0(SelectedRTSLayersPlayerDowngradeGameInputProcessor__uget_selectedRTSLayersPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

